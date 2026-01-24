package mx.com.amarf.audiobooks.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.ThreePaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import mx.com.amarf.audiobooks.R
import mx.com.amarf.audiobooks.actions.MainAction
import mx.com.amarf.audiobooks.actions.MenuContextActions
import mx.com.amarf.audiobooks.entities.Book

/**
 * Muestra una lista de libros en una pantalla de lista.
 * @param books [List<Book>] La lista de libros a mostrar.
 * @param modifier [Modifier] El modificador para personalizar la apariencia de la lista.
 */
@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun BooksListScreen(
    books: List<Book>,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize()) {
        ListScreen(
            books = books,
            modifier = Modifier,
            onClick = { it -> MainAction.showBookDetail?.invoke(it)  }
        )
    }
}

/**
 * Muestra una lista de libros en una pantalla de lista.
 * Por cada linea muestra dos tarjetas de libros.
 * @param books [List<Book>] La lista de libros a mostrar.
 * @param modifier [Modifier] El modificador para personalizar la apariencia de la lista.
 * @param onClick [(Int) -> Unit] La función a ejecutar al hacer clic en un libro.
 */
@Composable
private fun ListScreen(
    books: List<Book>,
    modifier: Modifier = Modifier,
    onClick: (Int) -> Unit
) {
    var size by remember { mutableIntStateOf(books.size) }
    val onSizeChanged = { it: Int -> size += it }

    LazyColumn(
        modifier = modifier
            .background(MaterialTheme.colorScheme.background)
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        items((size + 1) / 2) { index ->
            val index1 = index * 2
            val index2 = index * 2 + 1

            Row(modifier = Modifier.fillMaxWidth()) {
                BookCard(
                    id = index1,
                    book = books[index1],
                    modifier = Modifier.weight(1f),
                    onClick = onClick,
                    onSizeChanged = onSizeChanged
                )
                if (index2 < books.size)
                    BookCard(
                        id = index2,
                        book = books[index2],
                        modifier = Modifier.weight(1f),
                        onClick = onClick,
                        onSizeChanged = onSizeChanged
                    )
            }
        }
    }
}

/**
 * Muestra una tarjeta de un libro.
 * Al dar click sobre la tarjeta se muestra el detalle del libro.
 * AL dar un click largo sobre la tarjeta muestra el menu contextual para compartir,
 * borrar o insertar un libro.
 * @param id [Int] El índice del libro en la lista.
 * @param book [Book] El libro a mostrar.
 * @param modifier [Modifier] El modificador para personalizar la apariencia de la tarjeta.
 * @param onClick [(Int) -> Unit] La función a ejecutar al hacer clic en la tarjeta
 * @param onSizeChanged [(Int) -> Unit] La función a ejecutar al cambiar el tamaño de la lista
 */
@Composable
private fun BookCard(
    id: Int,
    book: Book,
    modifier: Modifier = Modifier,
    onClick: (Int) -> Unit,
    onSizeChanged: (Int) -> Unit
) {
    var enableMenuContext by remember { mutableStateOf(false) }
    val onLongClick = { enableMenuContext = true }

    // Muestra el libro
    Card(
        modifier = modifier
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = { onClick(id) },
                    onLongPress = { onLongClick() }
                )
            }
            .fillMaxWidth()
            .padding(3.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.onPrimary),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BookTitlePageImage(imageResource = book.imageResource)
            BookTitle(title = book.title)
        }
    }

    // Muestra el menu contextual para compartir, borrar o insertar un libro
    if (enableMenuContext)
        ShowMenuContext(
            book = book,
            onDismissRequest = { enableMenuContext = false },
            onSizeChanged = onSizeChanged
        )
}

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
        .padding(16.dp)
        .width(120.dp)
        .height(180.dp),
    alignment = Alignment.Center,
    contentScale = ContentScale.Fit
)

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
    modifier = modifier,
    color = Color.Black,
    maxLines = 2,
    textAlign = TextAlign.Center,
    fontSize = 18.sp,
    style = MaterialTheme.typography.titleMedium
)

/**
 * Muestra el menu contextual para compartir, borrar o insertar un libro.
 * Si se borra o inserta, disminulle o aumenta en uno el tamano de la lista respectivamente.
 * @param book [Book] El libro a mostrar.
 * @param modifier [Modifier] El modificador para personalizar la apariencia del menu contextual.
 * @param onDismissRequest [() -> Unit] La función a ejecutar al cerrar el menu contextual.
 * @param onSizeChanged [(Int) -> Unit] La función a ejecutar al cambiar el tamaño de la lista
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShowMenuContext(
    book: Book,
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    onSizeChanged: (Int) -> Unit
) {
    val context = LocalContext.current
    val options: Array<String> = arrayOf(
        stringResource(R.string.mc_share_txt),  // Compartir un libro
        stringResource(R.string.mc_delete_txt), // Borrar la primera ocurrencia de un libro
        stringResource(R.string.mc_insert_txt)  // Agregar un libro al final de la lista
    )
    val onClick = { it: Int ->  // Acciones asociadas a las opciones del menu contextual
        when (it) {
            0 -> {  // Compartir
                MenuContextActions.shareBook(context, book)
            }

            1 -> {  // Borrar
                MenuContextActions.deleteBook(context, book)
                onSizeChanged(-1)
            }

            else -> {   // Insertar un libro
                MenuContextActions.insertBook(context, book)
                onSizeChanged(1)
            }
        }
    }

    // Mostrar el dialogo para compartir, borrar, insertar un libro
    BasicAlertDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .height(IntrinsicSize.Min)
    ) {
        Column {
            options.forEachIndexed { index, text ->
                Text(
                    text = text,
                    modifier = Modifier.clickable(true) {
                        onClick(index)
                        onDismissRequest()
                    }
                )
                HorizontalDivider(thickness = 2.dp)
            }
        }
    }
}
