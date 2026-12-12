package dev.personalassistant

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.arm.aichat.gguf.GgufMetadataReader
import java.io.File
import java.io.IOException
import java.util.UUID
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LocalModelStore(context: Context) {
    private val appContext = context.applicationContext

    suspend fun importModel(uri: Uri): File = withContext(Dispatchers.IO) {
        if (!GgufMetadataReader.create().ensureSourceFileFormat(appContext, uri)) {
            throw IOException("The selected file is not a valid GGUF model.")
        }

        val directory = File(appContext.filesDir, MODELS_DIRECTORY)
        if (!directory.isDirectory && !directory.mkdirs()) {
            throw IOException("Could not create private model storage.")
        }

        val modelId = UUID.randomUUID().toString()
        val displayName = displayName(uri)
        val temporaryFile = File(directory, "$modelId.partial")
        val modelFile = File(directory, "$modelId-$displayName")
        try {
            val input = appContext.contentResolver.openInputStream(uri)
                ?: throw IOException("Could not open the selected model file.")
            input.use { source ->
                temporaryFile.outputStream().buffered().use { destination ->
                    source.copyTo(destination)
                }
            }
            if (!temporaryFile.renameTo(modelFile)) {
                throw IOException("Could not finish copying the model into app storage.")
            }
            modelFile
        } catch (exception: Exception) {
            temporaryFile.delete()
            modelFile.delete()
            throw exception
        }
    }

    private fun displayName(uri: Uri): String {
        val rawName = appContext.contentResolver.query(
            uri,
            arrayOf(OpenableColumns.DISPLAY_NAME),
            null,
            null,
            null,
        )?.use { cursor ->
            val nameColumn = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (nameColumn >= 0 && cursor.moveToFirst()) {
                cursor.getString(nameColumn)
            } else {
                null
            }
        }
        val safeName = rawName
            ?.substringAfterLast('/')
            ?.filter { it.isLetterOrDigit() || it in "._-" }
            ?.take(100)
            ?.takeIf { it.isNotBlank() }
            ?: "local-model.gguf"
        return if (safeName.endsWith(".gguf", ignoreCase = true)) safeName else "$safeName.gguf"
    }

    companion object {
        private const val MODELS_DIRECTORY = "models"
    }
}
