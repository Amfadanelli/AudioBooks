package mx.com.amarf.audiobooks.tools

import android.content.Context
import androidx.core.content.edit
import mx.com.amarf.audiobooks.R

// Key Settings
const val KEY_LAST_VISITED = "last_visited"   // Último libro visitado

/**
 * Clase que contiene las preferencias de la aplicación
 * Es una clase singleton
 * @param context [Context] Contexto de la aplicación
 */
class Settings private constructor(context: Context) {
    private val preferences = context.getSharedPreferences(
        context.getString(R.string.file_preferences), Context.MODE_PRIVATE
    )

    companion object {
        private var instance: Settings? = null  // Singleton setting instance

        /**
         * Get the singleton setting instance
         * @param context [Context] Application context
         * @return [Settings] Singleton setting instance
         */
        fun getInstance(context: Context): Settings =
            synchronized(this) {
                instance ?: Settings(context).apply { instance = this }
            }
    }

    //
    var lastVisited: Int?
        get() = getInt(KEY_LAST_VISITED, null)
        set(value) {
            if (value == null)
                preferences.edit { remove(KEY_LAST_VISITED) }
            else
                preferences.edit { putString(KEY_LAST_VISITED, value.toString()) }
        }


    /**
     * Convert the String setting value to Int value
     * @param value [String] String setting value
     * @param default [String] Default value
     * @return [Int] Int value
     */
    private fun getInt(value: String, default: String?) =
        (try {
            preferences.getString(value, null)
        } catch (_: NumberFormatException) {
            default
        } ?: default)?.toInt()
}