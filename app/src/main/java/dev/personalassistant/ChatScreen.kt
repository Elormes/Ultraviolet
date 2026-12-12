package dev.personalassistant

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

@Composable
fun ChatScreen(viewModel: ChatViewModel) {
    val messages by viewModel.messages.collectAsState()
    val error by viewModel.error.collectAsState()
    val modelState by viewModel.modelState.collectAsState()
    val isGenerating by viewModel.isGenerating.collectAsState()
    var draft by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val modelPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
        onResult = { uri -> uri?.let(viewModel::importModel) },
    )
    val modelReady = modelState is LocalModelState.Ready
    val modelBusy = modelState is LocalModelState.Initializing ||
        modelState is LocalModelState.Loading

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.lastIndex)
    }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
            ) {
                Text("Personal Assistant", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Private, on-device chat. Your conversation is saved on this device.",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 4.dp, bottom = 8.dp),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (val state = modelState) {
                                LocalModelState.Initializing -> "Starting local inference..."
                                LocalModelState.NotLoaded -> "No model loaded"
                                is LocalModelState.Loading -> state.detail
                                is LocalModelState.Ready -> "Ready: ${state.name}"
                                is LocalModelState.Failed -> "Model unavailable: ${state.message}"
                            },
                            style = MaterialTheme.typography.bodySmall,
                        )
                        Text(
                            "For 8 GB RAM, choose a Q4_K_M GGUF; model files stay on-device.",
                            style = MaterialTheme.typography.labelSmall,
                        )
                    }
                    Button(
                        onClick = { modelPicker.launch(arrayOf("*/*")) },
                        enabled = !modelBusy && !isGenerating,
                    ) {
                        Text(if (modelReady) "Change model" else "Load GGUF")
                    }
                }
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    state = listState,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (messages.isEmpty()) {
                        item {
                            Text(
                                "Start by sending a message.",
                                style = MaterialTheme.typography.bodyMedium,
                            )
                        }
                    }
                    items(messages, key = ChatMessage::id) { message ->
                        Text(
                            text = "${if (message.isUser) "You" else "Assistant"}: " +
                                (if (message.text.isEmpty() && isGenerating) "..." else message.text),
                            modifier = Modifier.fillMaxWidth(),
                            style = MaterialTheme.typography.bodyLarge,
                        )
                    }
                }
                error?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(vertical = 8.dp),
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    BasicTextField(
                        value = draft,
                        onValueChange = { draft = it },
                        modifier = Modifier.weight(1f).padding(12.dp),
                        enabled = modelReady && !isGenerating,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        decorationBox = { innerTextField ->
                            Box {
                                if (draft.isEmpty()) {
                                    Text(
                                        if (modelReady) "Message" else "Load a model to chat",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                innerTextField()
                            }
                        },
                    )
                    Button(
                        onClick = {
                            viewModel.sendMessage(draft)
                            draft = ""
                        },
                        enabled = modelReady && !isGenerating && draft.isNotBlank(),
                    ) {
                        if (isGenerating) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                            )
                        } else {
                            Text("Send")
                        }
                    }
                }
            }
        }
    }
}
