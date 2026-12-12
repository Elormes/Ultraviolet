package dev.personalassistant

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException

class ChatRepository(context: Context) {
    private val preferences: SharedPreferences =
        context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun loadMessages(): List<ChatMessage> {
        val savedMessages = preferences.getString(MESSAGES_KEY, null) ?: return emptyList()
        return try {
            val array = JSONArray(savedMessages)
            List(array.length()) { index ->
                val item = array.getJSONObject(index)
                ChatMessage(
                    id = item.getString("id"),
                    text = item.getString("text"),
                    isUser = item.getBoolean("isUser"),
                    timestamp = item.getLong("timestamp"),
                )
            }
        } catch (exception: JSONException) {
            throw IllegalStateException("Saved conversation could not be read.", exception)
        }
    }

    fun saveMessages(messages: List<ChatMessage>) {
        val array = JSONArray()
        try {
            messages.forEach { message ->
                array.put(
                    JSONObject()
                        .put("id", message.id)
                        .put("text", message.text)
                        .put("isUser", message.isUser)
                        .put("timestamp", message.timestamp),
                )
            }
        } catch (exception: JSONException) {
            throw IllegalStateException("Conversation could not be encoded.", exception)
        }

        if (!preferences.edit().putString(MESSAGES_KEY, array.toString()).commit()) {
            throw IOException("Conversation could not be saved to this device.")
        }
    }

    fun loadModelPath(): String? = preferences.getString(MODEL_PATH_KEY, null)

    fun saveModelPath(path: String) {
        if (!preferences.edit().putString(MODEL_PATH_KEY, path).commit()) {
            throw IOException("Selected model could not be saved.")
        }
    }

    fun clearModelPath() {
        if (!preferences.edit().remove(MODEL_PATH_KEY).commit()) {
            throw IOException("Saved model selection could not be cleared.")
        }
    }

    private companion object {
        const val PREFERENCES_NAME = "assistant_chat"
        const val MESSAGES_KEY = "messages"
        const val MODEL_PATH_KEY = "model_path"
    }
}
