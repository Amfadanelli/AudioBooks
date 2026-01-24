package mx.com.amarf.audiobooks.entities

import mx.com.amarf.audiobooks.R

/**
 * Clase que representa un libro.
 * @param title [String] El título del libro.
 * @param author [String] El autor del libro.
 * @param imageResource [Int] El recurso de la imagen de portada del libro.
 * @param urlAudi [String] La URL del audio del libro.
 * @param genre [Genre] El género del libro.
 * @param newness [Boolean] Indica si el libro es nuevo.
 * @param read [Boolean] Indica si el libro ha sido leído.
 */
data class Book(
    var title: String,
    var author: String,
    var imageResource: Int,
    var urlAudi: String,
    var genre: Genre,
    var newness: Boolean,
    var read: Boolean
) {
    companion object {
        // Localización del servidor de audio e imagen del libro
        private const val SERVER = "http://www.dcomg.upv.es/~jtomas/android/audiolibros/"

        // Ejemplos de libros
        val booksExamples: Array<Book> = arrayOf(
            Book(
                title = "Kappa", author = "Akutagawa",
                imageResource = R.drawable.kappa, urlAudi = SERVER + "kappa.mp3",
                genre = Genre.S_XIX, newness = false, read = false
            ),
            Book(
                title = "Avecilla", author = "Alas Clarin, Leopoldo",
                imageResource = R.drawable.avecilla, urlAudi = SERVER + "avecilla.mp3",
                genre = Genre.S_XIX, newness = true, read = false
            ),
            Book(
                title = "Divina Comedia", author = "Dante",
                imageResource = R.drawable.divinacomedia, urlAudi = SERVER + "divina_comedia.mp3",
                genre = Genre.EPIC, newness = true, read = false
            ),
            Book(
                title = "Viejo Pancho, El", author = "Alonso y Trelles, José",
                imageResource = R.drawable.viejo_pancho, urlAudi = SERVER + "viejo_pancho.mp3",
                genre = Genre.S_XIX, newness = true, read = true
            ),
            Book(
                title = "Canción de Rolando", author = "Anónimo",
                imageResource = R.drawable.cancion_rolando,
                urlAudi = SERVER + "cancion_rolando.mp3",
                genre = Genre.EPIC, newness = false, read = true
            ),
            Book(
                title = "Matrimonio de sabuesos", author = "Agata Christie",
                imageResource = R.drawable.matrimonio_sabuesos,
                urlAudi = SERVER + "matrim_sabuesos.mp3",
                genre = Genre.SUSPENSE, newness = false, read = true
            ),
            Book(
                title = "La iliada", author = "Homero",
                imageResource = R.drawable.iliada, urlAudi = SERVER + "la_iliada.mp3",
                genre = Genre.EPIC, newness = true, read = false
            )
        )
    }
}
