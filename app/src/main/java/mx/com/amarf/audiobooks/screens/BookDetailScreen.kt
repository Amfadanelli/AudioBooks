package mx.com.amarf.audiobooks.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.com.amarf.audiobooks.entities.Book

/**
 * Muestra los detalles de un libro en una pantalla de detalle.
 * @param book [Book] El libro a mostrar.
 * @param modifier [Modifier] El modificador para personalizar la apariencia de la pantalla.
 * @param onTouchShowController [() -> Unit] La función para mostrar el controlador de audio al tocar la pantalla.
 */
@Composable
fun BookDetailScreen(
    book: Book,
    modifier: Modifier = Modifier,
    onTouchShowController: () -> Unit
) {
    Box(
        modifier = modifier
            .pointerInput(Unit) {
                detectTapGestures(onTap = { onTouchShowController() })
            }
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Show the book details
        BookCard(book = book)
    }
}

/**
 * Muestra una tarjeta de un libro.
 * @param book [Book] El libro a mostrar.
 * @param modifier [Modifier] El modificador para personalizar la apariencia de la tarjeta.
 */
@Composable
private fun BookCard(
    book: Book,
    modifier: Modifier = Modifier
) = Card(
    modifier = modifier
        .padding(8.dp)
        .border(16.dp, Color.White, shape = MaterialTheme.shapes.medium)
        .padding(16.dp)
        .width(IntrinsicSize.Min)
        .height(IntrinsicSize.Min),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.onPrimary),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        BookTitle(title = book.title)
        BookAuthor(author = book.author)
        BookTitlePageImage(imageResource = book.imageResource)
    }
}

/**
 * Muestra el título de un libro.
 * @param title [String] El título del libro.
 * @param modifier [Modifier] El modificador para personalizar la apariencia del texto.
 */
@Composable
private fun BookTitle(
    title: String,
    modifier: Modifier = Modifier
) = Text(
    text = title,
    modifier = modifier.fillMaxWidth(),
    color = Color.Black,
    maxLines = 2,
    textAlign = TextAlign.Center,
    fontSize = 18.sp,
    style = MaterialTheme.typography.titleLarge
)

/**
 * Muestra el autor de un libro.
 * @param author [String] El autor del libro.
 * @param modifier [Modifier] El modificador para personalizar la apariencia del texto.
 */
@Composable
private fun BookAuthor(
    author: String,
    modifier: Modifier = Modifier
) = Text(
    text = author,
    modifier = modifier.fillMaxWidth(),
    color = Color.DarkGray,
    maxLines = 2,
    textAlign = TextAlign.Center,
    fontSize = 18.sp,
    style = MaterialTheme.typography.titleMedium
)

/**
 * Muestra la imagen de portada de un libro.
 * @param imageResource [Int] El recurso de la imagen de portada.
 * @param modifier [Modifier] El modificador para personalizar la apariencia de la imagen.
 */
@Composable
private fun BookTitlePageImage(
    imageResource: Int,
    modifier: Modifier = Modifier
) = Image(
    painter = painterResource(id = imageResource),
    contentDescription = null,
    modifier = modifier
        .width(220.dp)
        .height(220.dp)
        .padding(16.dp),
    alignment = Alignment.Center,
    contentScale = ContentScale.Fit
)