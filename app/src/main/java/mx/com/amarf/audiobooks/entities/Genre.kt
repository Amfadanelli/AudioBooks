package mx.com.amarf.audiobooks.entities

import android.content.Context
import mx.com.amarf.audiobooks.R

/**
 * Enumeración que representa los géneros de los libros.
 * @param titleResource [Int] El recurso de cadena que contiene el título del género.
 */
enum class Genre(private val titleResource: Int) {
    ALL(R.string.genre_all),
    EPIC(R.string.genre_epic),
    S_XIX(R.string.genre_s_xix),
    SUSPENSE(R.string.genre_suspense);

    fun toString(context: Context): String = context.getString(titleResource)
}