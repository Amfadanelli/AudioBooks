package mx.com.amarf.audiobooks.screens

import android.os.Parcelable
import android.view.View
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import kotlinx.coroutines.launch
import kotlinx.parcelize.Parcelize
import mx.com.amarf.audiobooks.actions.MainAction
import mx.com.amarf.audiobooks.entities.Book

// Clase para identificar el índice de cada libro en la lista
@Parcelize
class BookItem(val id: Int) : Parcelable

/**
 * Muestra una lista de libros en una pantalla de lista y
 * al seleccionar uno de ellos muestra su detalle.
 * @param books [List<Book>] La lista de libros a mostrar.
 * @param modifier [Modifier] El modificador para personalizar la apariencia de la pantalla.
 * @param playMusic [(String, View) -> Unit] La función para reproducir el audio del libro.
 * @param onTouch [() -> Unit] La función para mostrar el controlador de audio al tocar la pantalla.
 */
@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun BooksListDetailScreen(
    books: List<Book>,
    modifier: Modifier = Modifier,
    playMusic: (String, View) -> Unit,
    onTouch: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val scaffoldNavigator = rememberListDetailPaneScaffoldNavigator<BookItem>()

    // Mostrar el detalle del libro
    MainAction.showBookDetail = { id: Int ->
        scope.launch {
            scaffoldNavigator.navigateTo(
                pane = ListDetailPaneScaffoldRole.Detail,
                contentKey = BookItem(id)
            )
        }
    }

    // Mostrar la pantalla de lista y detalle
    NavigableListDetailPaneScaffold(
        navigator = scaffoldNavigator,
        listPane = { AnimatedPane { BooksListScreen(books, modifier) } }, // Lista de los libros
        detailPane = {  // Detalle del libro
            AnimatedPane {
                scaffoldNavigator.currentDestination?.contentKey?.let {
                    val book = books[it.id]

                    // Play music
                    playMusic(book.urlAudi, LocalView.current)

                    // Show Book Detail
                    BookDetailScreen(book, modifier) { onTouch() }

                    // Save last visited book
                    MainAction.saveLastVisitedBook(LocalContext.current, it.id)
                }
            }
        }
    )
}