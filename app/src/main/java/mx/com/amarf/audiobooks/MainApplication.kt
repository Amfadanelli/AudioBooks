package mx.com.amarf.audiobooks

import android.app.Application
import mx.com.amarf.audiobooks.entities.Book
import mx.com.amarf.audiobooks.tools.Settings

/**
 * Clase de aplicación que contiene la lista de libros
 * @property books [MutableList<Book>] Lista de libros
 */
class MainApplication : Application() {
    val books: MutableList<Book> = Book.booksExamples.toMutableList()
    lateinit var settings: Settings
        private set

    override fun onCreate() {
        super.onCreate()

        settings = Settings.getInstance(this)
    }
}