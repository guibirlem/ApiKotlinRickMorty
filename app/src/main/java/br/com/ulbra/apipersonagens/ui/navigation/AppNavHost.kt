package br.com.ulbra.apipersonagens.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import br.com.ulbra.apipersonagens.ui.DetalhePersonagem
import br.com.ulbra.apipersonagens.ui.DetalhePersonagemScreen
import br.com.ulbra.apipersonagens.ui.ListaPersonagens
import br.com.ulbra.apipersonagens.ui.ListaPersonagensScreen
import br.com.ulbra.apipersonagens.ui.PersonagemViewModel

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val viewModel: PersonagemViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    NavHost(navController = navController, startDestination = ListaPersonagens) {
        composable<ListaPersonagens> {
            LaunchedEffect(Unit) {
                viewModel.carregarPersonagens()
            }
            ListaPersonagensScreen(
                uiState = uiState,
                onPersonagemClick = { id -> navController.navigate(DetalhePersonagem(id)) }
            )
        }
        composable<DetalhePersonagem> { backStackEntry ->
            val rota = backStackEntry.toRoute<DetalhePersonagem>()
            DetalhePersonagemScreen(
                id = rota.id,
                uiState = uiState,
                onCarregarDetalhe = { viewModel.carregarDetalhe(it) },
                onVoltar = { navController.popBackStack() }
            )
        }
    }
}
