package ucne.edu.registroocupacionesv2.presentation.horasExtra.adaptative

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.navigation.Navigator
import kotlinx.coroutines.launch
import ucne.edu.registroocupacionesv2.presentation.horasExtra.HorasExtraScreen
import ucne.edu.registroocupacionesv2.presentation.horasExtra.list.HorasExtraListScreen

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun HorasExtraAdaptiveScreen(){
    val navigator = rememberListDetailPaneScaffoldNavigator<Any>()
    val scope = rememberCoroutineScope()
    var selectedHoraExtraId by remember { mutableStateOf(0)}

    ListDetailPaneScaffold(
        directive = navigator.scaffoldDirective,
        value = navigator.scaffoldValue,
        listPane = {
            HorasExtraListScreen(
                onAddHorasExtra = {
                    selectedHoraExtraId = 0
                    scope.launch {
                        navigator.navigateTo(ListDetailPaneScaffoldRole.Detail)
                    }
                },
                onEditHorasExtra = { id ->
                    selectedHoraExtraId = id
                    scope.launch {
                        navigator.navigateTo(ListDetailPaneScaffoldRole.Detail)
                    }
                }
            )
        },
        detailPane = {
            HorasExtraScreen(
                horasExtraId = selectedHoraExtraId,
                onNavigateBack = {
                    scope.launch {
                        navigator.navigateBack()
                    }
                }
            )
        }
    )
}