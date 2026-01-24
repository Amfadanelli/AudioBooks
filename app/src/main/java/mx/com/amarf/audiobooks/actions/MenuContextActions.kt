package mx.com.amarf.audiobooks.actions

import android.content.Context
import android.content.Intent
import mx.com.amarf.audiobooks.MainApplication
import mx.com.amarf.audiobooks.R
import mx.com.amarf.audiobooks.entities.Book

/**
 * Objeto que contiene las acciones del menu contextual.
 * Compartir, borrar y insertar un libro.
 */
object MenuContextActions {
    /**
     * Compartir por correo un libro.
     * @param context [Context] El contexto de la aplicación.
     * @param book [Book] El libro a compartir.
     */
    fun shareBook(context: Context, book: Book) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, book.title)
            putExtra(Intent.EXTRA_TEXT, book.urlAudi)
        }
        val share = context.getString(R.string.mc_share_txt)
        context.startActivity(Intent.createChooser(intent, share))
    }

    /**
     * Borrar un libro.
     * Nota: Borra la primera occurrencia del libro en la lista.
     * @param context [Context] El contexto de la aplicación.
     *
     */
    fun deleteBook(context: Context, book: Book) {
        val books = (context.applicationContext as MainApplication).books
        books.remove(book)
    }

    /**
     * Insertar un libro.
     * El libro se inserta al final del libro
     * @param context [Context] El contexto de la aplicación.
     * @param book [Book] El libro a insertar.
     */
    fun insertBook(context: Context, book: Book) {
        val books = (context.applicationContext as MainApplication).books
        books.add(book)
    }
}