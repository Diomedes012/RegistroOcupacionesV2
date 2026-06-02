package ucne.edu.registroocupacionesv2.presentation.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ucne.edu.registroocupacionesv2.presentation.empleados.adaptative.EmpleadosAdaptiveScreen
import ucne.edu.registroocupacionesv2.presentation.empleados.form.EmpleadoFormScreen
import ucne.edu.registroocupacionesv2.presentation.empleados.list.EmpleadoListScreen
import ucne.edu.registroocupacionesv2.presentation.horasExtra.HorasExtraScreen
import ucne.edu.registroocupacionesv2.presentation.horasExtra.adaptative.HorasExtraAdaptiveScreen
import ucne.edu.registroocupacionesv2.presentation.horasExtra.list.HorasExtraListScreen
import ucne.edu.registroocupacionesv2.presentation.ocupaciones.adaptative.OcupacionesAdaptiveScreen
import ucne.edu.registroocupacionesv2.presentation.ocupaciones.form.OcupacionFormScreen
import ucne.edu.registroocupacionesv2.presentation.ocupaciones.list.OcupacionlistScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    innerPading: PaddingValues = PaddingValues()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.EmpleadoList,
        modifier = modifier,

        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(400)
            )
        },
        exitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(400)
            )
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(400)
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(400)
            )
        }
    )
    {
        composable<Screen.EmpleadoList>
        {
            EmpleadosAdaptiveScreen()
        }

        composable<Screen.OcupacionList>
        {
            OcupacionesAdaptiveScreen()
        }

        composable<Screen.HorasExtraList>
        {
            HorasExtraAdaptiveScreen()
        }
    }
}