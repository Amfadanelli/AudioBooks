package mx.com.amarf.audiobooks.actions

import android.content.Context
import android.widget.Toast
import mx.com.amarf.audiobooks.R
import mx.com.amarf.audiobooks.tools.Settings

/**
 * Objeto que contiene las acciones principales de la aplicación.
 */
object MainAction {
    // Mostrar el mensaje de acerca de la aplicación
    var showAboutMessage: (() -> Unit)? = null

    // Mostrar las preferencias de la aplicacion
    fun launchSettings(context: Context) =
        Toast.makeText(context, "Preferencias", Toast.LENGTH_SHORT).show()

    // Mostrar el detalle de un libro
    var showBookDetail: ((Int) -> Unit)? = null

    // Ir al último libro visitado
    fun goLastVisitedBook(context: Context) {
        val settings = Settings.getInstance(context)
        val id = settings.lastVisited ?: -1

        if (id >= 0)
            showBookDetail?.invoke(id)
        else
            Toast.makeText(context, R.string.error_not_last_visited, Toast.LENGTH_SHORT).show()
    }

    // Save the last visited book
    fun saveLastVisitedBook(context: Context, id: Int) {
        val settings = Settings.getInstance(context)

        settings.lastVisited = id
    }
}