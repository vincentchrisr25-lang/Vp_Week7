package com.example.vp_week7.Soal1.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vp_week7.Soal1.ui.screen.DashboardScreen
import com.example.vp_week7.Soal1.ui.screen.DetailScreen
import com.example.vp_week7.Soal1.viewmodel.PokemonViewModel

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    pokemonViewModel: PokemonViewModel = viewModel()
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.DASHBOARD,
        modifier = modifier
    ) {
        composable(Routes.DASHBOARD) {
            DashboardScreen(pokemonViewModel = pokemonViewModel)
        }
        composable(Routes.DETAIL) {
            val chosenCard = pokemonViewModel.selectedCard
            if (chosenCard != null) {
                DetailScreen(
                    cardItem = chosenCard,
                    onDismiss = {
                        pokemonViewModel.onCloseDetail()
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
