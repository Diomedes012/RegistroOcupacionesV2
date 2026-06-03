package ucne.edu.registroocupacionesv2.presentation.empleados.adaptative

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
import ucne.edu.registroocupacionesv2.presentation.empleados.form.EmpleadoFormScreen
import ucne.edu.registroocupacionesv2.presentation.empleados.list.EmpleadoListScreen

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun EmpleadosAdaptiveScreen(){
    val navigator = rememberListDetailPaneScaffoldNavigator<Any>()
    val scope = rememberCoroutineScope()
    var selectedEmpleadoId by remember { mutableStateOf(0)}

    ListDetailPaneScaffold(
        directive = navigator.scaffoldDirective,
        value = navigator.scaffoldValue,
        listPane = {
            EmpleadoListScreen(
                onAddEmpleado = {
                    selectedEmpleadoId = 0
                    scope.launch {
                        navigator.navigateTo(ListDetailPaneScaffoldRole.Detail)
                    }
                },
                onEditEmpleado = { id ->
                    selectedEmpleadoId = id
                    scope.launch {
                        navigator.navigateTo(ListDetailPaneScaffoldRole.Detail)
                    }
                }
            )
        },
        detailPane = {
            EmpleadoFormScreen(
                empleadoId = selectedEmpleadoId,
                onNavigateBack = {
                    scope.launch {
                        navigator.navigateBack()
                    }
                }
            )
        }
    )

}