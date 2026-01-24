package mx.com.amarf.audiobooks.screens

import android.view.View
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import mx.com.amarf.audiobooks.R
import mx.com.amarf.audiobooks.actions.MainAction
import mx.com.amarf.audiobooks.entities.Book

/**
 * Muestra la pantalla principal de la aplicación.
 * Muestra el mensaje de acerca de la aplicación.
 * @param books [List<Book>] La lista de libros a mostrar.
 * @param modifier [Modifier] El modificador para personalizar la apariencia de la pantalla.
 * @param playMusic [(String, View) -> Unit] La función para reproducir el audio del libro.
 * @param onTouch [() -> Unit] La función para mostrar el controlador de audio al tocar la pantalla.
 */
@Composable
fun MainScreen(
    books: List<Book>,
    modifier: Modifier = Modifier,
    playMusic: (String, View) -> Unit,
    onTouch: () -> Unit
) {
    var showAboutMessage by remember { mutableStateOf(false) }

    // Acción asociada al mensaje de acerca de
    MainAction.showAboutMessage = { showAboutMessage = true }

    // Mostrar la lista de libros
    BooksListDetailScreen(
        books = books,
        modifier = modifier,
        playMusic = playMusic,
        onTouch = onTouch
    )

    // Mostrar el mensaje de acerca de
    if (showAboutMessage)
        ShowAboutMessage { showAboutMessage = false }
}

/**
 * Muestra el mensaje de acerca de la aplicación.
 * @param modifier [Modifier] El modificador para personalizar la apariencia del mensaje.
 * @param onDismissRequest [() -> Unit] La función para cerrar el mensaje.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShowAboutMessage(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit
) = BasicAlertDialog(
    onDismissRequest = onDismissRequest,
    modifier = modifier
        .background(MaterialTheme.colorScheme.background)
        .padding(16.dp)
        .height(IntrinsicSize.Min)
) {
    Text(
        text = stringResource(R.string.msg_about_txt),
        modifier = Modifier.clickable(true) { onDismissRequest() }
    )
}