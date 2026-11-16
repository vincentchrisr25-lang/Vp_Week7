package com.example.vp_week7.Soal2.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vp_week7.Soal2.ui.screen.DashboardScreen
import com.example.vp_week7.Soal2.ui.screen.DetailScreen
import com.example.vp_week7.Soal2.viewmodel.MusicViewModel

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    musicViewModel: MusicViewModel = viewModel()
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.DASHBOARD,
        modifier = modifier
    ) {
        composable(Routes.DASHBOARD) {
            DashboardScreen(
                musicViewModel = musicViewModel,
                onNavigateToDetail = { clickedAlbum ->
                    musicViewModel.openAlbumDetailPage(clickedAlbum)
                    navController.navigate(Routes.DETAIL)
                }
            )
        }
        composable(Routes.DETAIL) {
            DetailScreen(
                musicViewModel = musicViewModel,
                onBackClick = {
                    musicViewModel.closeAlbumDetailPage()
                    navController.popBackStack()
                }
            )
        }
    }
}
