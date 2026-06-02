package ucne.edu.registroocupacionesv2.presentation.ocupaciones.adaptative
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
import kotlinx.coroutines.launch
import ucne.edu.registroocupacionesv2.presentation.ocupaciones.form.OcupacionFormScreen
import ucne.edu.registroocupacionesv2.presentation.ocupaciones.list.OcupacionlistScreen

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun OcupacionesAdaptiveScreen(){
    val navigator = rememberListDetailPaneScaffoldNavigator<Any>()
    val scope = rememberCoroutineScope()
    var selectedOcupacionId by remember { mutableStateOf(0)}

    ListDetailPaneScaffold(
        directive = navigator.scaffoldDirective,
        value = navigator.scaffoldValue,
        listPane = {
            OcupacionlistScreen(
                onAddOcupacion = {
                    selectedOcupacionId = 0
                    scope.launch {
                        navigator.navigateTo(ListDetailPaneScaffoldRole.Detail)
                    }
                },
                onEditOcupacion = { id ->
                    selectedOcupacionId = id
                    scope.launch {
                        navigator.navigateTo(ListDetailPaneScaffoldRole.Detail)
                    }
                }
            )
        },
        detailPane = {
            OcupacionFormScreen(
                ocupacionId = selectedOcupacionId,
                onNavigateBack = {
                    scope.launch {
                        navigator.navigateBack()
                    }
                }
            )
        }
    )

}