package dev.personalassistant

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.arm.aichat.AiChat
import com.arm.aichat.InferenceEngine
import com.arm.aichat.isModelLoaded
import java.io.File
import java.io.IOException
import java.util.UUID
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ChatViewModel(
    context: Context,
    private val repository: ChatRepository,
    private val modelStore: LocalModelStore,
) : ViewModel() {
    private val appContext = context.applicationContext

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _modelState = MutableStateFlow<LocalModelState>(LocalModelState.Initializing)
    val modelState: StateFlow<LocalModelState> = _modelState.asStateFlow()

    private val _isGenerating = MutableStateFlow(false)
    val isGenerating: StateFlow<Boolean> = _isGenerating.asStateFlow()

    private var engine: InferenceEngine? = null

    init {
        viewModelScope.launch {
            try {
                _messages.value = withContext(Dispatchers.IO) { repository.loadMessages() }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _error.value = exception.message ?: "Saved conversation could not be loaded."
            }
            initializeEngine()
        }
    }

    private suspend fun initializeEngine() {
        try {
            val localEngine = withContext(Dispatchers.Default) {
                AiChat.getInferenceEngine(appContext)
            }
            val initialState = localEngine.state.first { state ->
                state is InferenceEngine.State.Initialized || state is InferenceEngine.State.Error
            }
            if (initialState is InferenceEngine.State.Error) {
                throw initialState.exception
            }
            engine = localEngine

            val savedPath = withContext(Dispatchers.IO) { repository.loadModelPath() }
            val savedModel = savedPath?.let(::File)
            if (savedModel?.isFile == true) {
                activateModel(localEngine, savedModel, saveSelection = false)
            } else {
                if (savedPath != null) {
                    withContext(Dispatchers.IO) { repository.clearModelPath() }
                    _error.value = "The saved model file is missing. Import the GGUF model again."
                }
                _modelState.value = LocalModelState.NotLoaded
            }
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            failModel(exception)
        } catch (error: LinkageError) {
            failModel(error)
        }
    }

    fun importModel(uri: Uri) {
        if (_isGenerating.value || _modelState.value is LocalModelState.Loading) return

        viewModelScope.launch {
            _error.value = null
            _modelState.value = LocalModelState.Loading("Validating and copying GGUF model...")
            var importedModel: File? = null
            try {
                val localEngine = engine ?: throw IllegalStateException("Local inference engine is not ready.")
                val modelFile = modelStore.importModel(uri)
                importedModel = modelFile
                activateModel(localEngine, modelFile, saveSelection = true)
            } catch (exception: CancellationException) {
                importedModel?.delete()
                throw exception
            } catch (exception: Exception) {
                importedModel?.delete()
                failModel(exception)
            } catch (error: LinkageError) {
                importedModel?.delete()
                failModel(error)
            }
        }
    }

    private suspend fun activateModel(
        localEngine: InferenceEngine,
        modelFile: File,
        saveSelection: Boolean,
    ) {
        _modelState.value = LocalModelState.Loading("Loading ${modelFile.name}...")
        if (localEngine.state.value is InferenceEngine.State.Error ||
            localEngine.state.value.isModelLoaded
        ) {
            localEngine.cleanUp()
        }

        localEngine.loadModel(modelFile.absolutePath)
        val history = withContext(Dispatchers.IO) { repository.loadMessages() }
        localEngine.setSystemPrompt(buildSystemPrompt(history))
        if (saveSelection) {
            withContext(Dispatchers.IO) { repository.saveModelPath(modelFile.absolutePath) }
        }
        _error.value = null
        _modelState.value = LocalModelState.Ready(modelFile.name)
    }

    private fun buildSystemPrompt(messages: List<ChatMessage>): String {
        val savedHistory = messages
            .takeLast(HISTORY_MESSAGE_LIMIT)
            .joinToString(separator = "\n") { message ->
                "${if (message.isUser) "User" else "Assistant"}: ${message.text}"
            }
            .takeLast(HISTORY_CHARACTER_LIMIT)

        return if (savedHistory.isEmpty()) {
            BASE_SYSTEM_PROMPT
        } else {
            "$BASE_SYSTEM_PROMPT\n\nSaved conversation context:\n$savedHistory"
        }
    }

    fun sendMessage(text: String) {
        val cleanText = text.trim()
        if (cleanText.isEmpty()) return
        val localEngine = engine
        if (_modelState.value !is LocalModelState.Ready || localEngine == null) {
            _error.value = "Load a compatible GGUF model before sending a message."
            return
        }
        if (_isGenerating.value) return

        _isGenerating.value = true
        viewModelScope.launch {
            val userMessage = ChatMessage(
                id = UUID.randomUUID().toString(),
                text = cleanText,
                isUser = true,
                timestamp = System.currentTimeMillis(),
            )
            val assistantMessage = ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "",
                isUser = false,
                timestamp = System.currentTimeMillis(),
            )
            val updatedMessages = _messages.value + listOf(userMessage, assistantMessage)
            val response = StringBuilder()
            try {
                withContext(Dispatchers.IO) { repository.saveMessages(updatedMessages) }
                _messages.value = updatedMessages
                withContext(Dispatchers.Default) {
                    localEngine.sendUserPrompt(cleanText, predictLength = MAX_RESPONSE_TOKENS)
                        .collect { token ->
                            response.append(token)
                            val generatedText = response.toString()
                            _messages.value = _messages.value.map { message ->
                                if (message.id == assistantMessage.id) {
                                    message.copy(text = generatedText)
                                } else {
                                    message
                                }
                            }
                        }
                }
                withContext(Dispatchers.IO) { repository.saveMessages(_messages.value) }
                _error.value = null
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                failGeneration(exception, assistantMessage.id)
                if (localEngine.state.value is InferenceEngine.State.Error) {
                    _modelState.value = LocalModelState.Failed(
                        exception.message ?: "The model stopped unexpectedly.",
                    )
                }
            } finally {
                _isGenerating.value = false
            }
        }
    }

    private suspend fun failGeneration(exception: Exception, assistantMessageId: String) {
        val message = exception.message ?: "Response generation failed."
        _error.value = message
        if (_messages.value.any { it.id == assistantMessageId }) {
            try {
                withContext(Dispatchers.IO) { repository.saveMessages(_messages.value) }
            } catch (saveException: IOException) {
                _error.value = "$message Conversation could not be saved: ${saveException.message}"
            } catch (saveException: IllegalStateException) {
                _error.value = "$message Conversation could not be saved: ${saveException.message}"
            }
        }
    }

    private fun failModel(error: Throwable) {
        val message = error.message ?: "Local model could not be loaded."
        _error.value = message
        _modelState.value = LocalModelState.Failed(message)
    }

    override fun onCleared() {
        val localEngine = engine
        if (localEngine != null &&
            (localEngine.state.value.isModelLoaded ||
                localEngine.state.value is InferenceEngine.State.Error)
        ) {
            localEngine.cleanUp()
        }
        super.onCleared()
    }

    class Factory(
        context: Context,
    ) : ViewModelProvider.Factory {
        private val appContext = context.applicationContext

        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            require(modelClass.isAssignableFrom(ChatViewModel::class.java))
            return modelClass.cast(
                ChatViewModel(
                    appContext,
                    ChatRepository(appContext),
                    LocalModelStore(appContext),
                ),
            )
        }
    }

    companion object {
        private const val MAX_RESPONSE_TOKENS = 512
        private const val HISTORY_MESSAGE_LIMIT = 8
        private const val HISTORY_CHARACTER_LIMIT = 4_000
        private const val BASE_SYSTEM_PROMPT =
            "You are a helpful offline personal assistant. Continue the conversation naturally."
    }
}

sealed interface LocalModelState {
    data object Initializing : LocalModelState
    data object NotLoaded : LocalModelState
    data class Loading(val detail: String) : LocalModelState
    data class Ready(val name: String) : LocalModelState
    data class Failed(val message: String) : LocalModelState
}
