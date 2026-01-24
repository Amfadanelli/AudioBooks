package mx.com.amarf.audiobooks.screens

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import mx.com.amarf.audiobooks.R
import mx.com.amarf.audiobooks.actions.MainAction
import mx.com.amarf.audiobooks.tools.isTablet

// **********************************************************************
// * Clase local usada para definir el contenido de la barra de acciones
// **********************************************************************
private data class Action(
    val text: Int?,
    val image: Int?,
    val onClick: () -> Unit
)

// **********************************************
// ********** Acciones de la barra de navegación
// **********************************************
private fun listBarActions(context: Context, isTablet: Boolean) = arrayOf(
    Action(
        text = if (isTablet) R.string.mn_settings_ttl else null,
        image = android.R.drawable.ic_menu_preferences
    ) { MainAction.launchSettings(context) },
    Action(
        text = if (isTablet) R.string.mn_last_read_ttl else null,
        image = android.R.drawable.ic_menu_set_as
    ) { MainAction.goLastVisitedBook(context) },
)

private val listDropDrownActions = arrayOf(
    Action(
        text = R.string.mn_search_ttl,
        image = android.R.drawable.ic_menu_search
    ) { },
    Action(
        text = R.string.mn_about_ttl,
        image = android.R.drawable.ic_menu_info_details
    ) { MainAction.showAboutMessage?.invoke() }
)

// *****************************************
// ********** Barra de navegación principal
// ******************************************
@Composable
fun TopBarSettingsScreen(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    TopBarScreen(
        barActions = listBarActions(context, isTablet()),
        detailActions = listDropDrownActions,
        modifier = modifier
    )
}

// *******************************
// ********** Barra de navegación
// *******************************
/**
 * Barra de navegación
 * @param modifier [Modifier] Modificador de la barra de navegación
 * @param barActions [Array<Action>] Acciones principales de la barra de navegación
 * @param detailActions [Array<Action>] Acciones secundarias de la barra de navegación
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBarScreen(
    modifier: Modifier = Modifier,
    barActions: Array<Action>? = null,
    detailActions: Array<Action>? = null,
) {
    var isDropDownExpanded by remember { mutableStateOf(false) }

    TopAppBar(
        title = { ApplicationTitle() },
        actions = {
            if (!barActions.isNullOrEmpty())
                BarActions(barActions)

            if (!detailActions.isNullOrEmpty()) {
                MoreVertAction { isDropDownExpanded = true }
                DrowDownMain(isDropDownExpanded, detailActions) {
                    isDropDownExpanded = false
                }
            }
        },
        colors = backGroundTopBarColors(),
        modifier = modifier
    )
}

/**
 * T´tulo de la barra de navegación
 * @param modifier [Modifier] Modificación del título de la barra de navegación
 */
@Composable
private fun ApplicationTitle(modifier: Modifier = Modifier) =
    Text(
        text = stringResource(R.string.app_name, modifier)
    )

/**
 * Barra de acciones principaler
 * @param actions [Array<Action>] Arreglo de la barra de acciones
 * @param modifier [Modifier] Modifier to apply
 */
@Composable
private fun BarActions(
    actions: Array<Action>,
    modifier: Modifier = Modifier
) = Row(
    modifier = modifier.width(IntrinsicSize.Min),
    verticalAlignment = Alignment.CenterVertically
) {
    actions.filter { it.text != null || it.image != null }.forEach { action ->
        Row(
            Modifier.clickable(true) { action.onClick() },
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (action.image != null)
                Icon(painterResource(action.image), contentDescription = null)
            if (action.text != null)
                Text(stringResource(action.text), style = MaterialTheme.typography.titleSmall)
            Spacer(modifier.width(4.dp))
        }
    }
}

/**
 * More Vert Action
 * @param onClick [() -> Unit] Function to call when the action is clicked
 */
@Composable
private fun MoreVertAction(
    onClick: () -> Unit
) = IconButton(onClick = onClick) {
    Icon(painterResource(android.R.drawable.ic_menu_more), contentDescription = null)
}

/**
 * Dropdown Menu
 * @param isExpanded [Boolean] Flag to show the menu
 * @param actions [Array<Action>] Array of actions to show
 * @param onDismissRequest [() -> Unit] Function to call when the menu is dismissed
 */
@Composable
private fun DrowDownMain(
    isExpanded: Boolean,
    actions: Array<Action>,
    onDismissRequest: () -> Unit
) = DropdownMenu(
    expanded = isExpanded,
    onDismissRequest = onDismissRequest
) {
    actions.filter { it.text != null || it.image != null }.forEach { action ->
        DropdownMenuItem(
            text = {
                if (action.text != null)
                    Text(stringResource(action.text), style = MaterialTheme.typography.titleSmall)
            },
            trailingIcon = {
                if (action.image != null)
                    Icon(painterResource(action.image), null)
            },
            onClick = {
                action.onClick()
                onDismissRequest()
            }
        )
    }
}

/**
 * BackGround Top Bar Colors
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun backGroundTopBarColors() =
    TopAppBarDefaults.topAppBarColors(
        containerColor = MaterialTheme.colorScheme.primaryContainer
    )