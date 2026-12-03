package com.example.tugas9.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tugas9.uicontroller.route.DestinasiDetail
import com.example.tugas9.uicontroller.route.DestinasiEdit
import com.example.tugas9.uicontroller.route.DestinasiEntry
import com.example.tugas9.uicontroller.route.DestinasiHome
import com.example.tugas9.view.DetailSiswaScreen
import com.example.tugas9.view.EditSiswaScreen
import com.example.tugas9.view.EntrySiswaScreen
import com.example.tugas9.view.HomeScreen

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(
        navController = navController,
        modifier = modifier
    )
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val kembaliKeHome: () -> Unit = {
        navController.navigate(DestinasiHome.route) {
            popUpTo(DestinasiHome.route) {
                inclusive = true
            }
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = {
                    navController.navigate(DestinasiEntry.route)
                },
                navigateToItemUpdate = { id ->
                    navController.navigate("${DestinasiDetail.route}/$id")
                }
            )
        }

        composable(DestinasiEntry.route) {
            EntrySiswaScreen(
                navigateBack = kembaliKeHome
            )
        }

        composable(
            route = "${DestinasiDetail.route}/{${DestinasiDetail.itemIdArg}}",
            arguments = listOf(
                navArgument(DestinasiDetail.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            DetailSiswaScreen(
                navigateToEditItem = { id ->
                    navController.navigate("${DestinasiEdit.route}/$id")
                },
                navigateBack = kembaliKeHome
            )
        }

        composable(
            route = "${DestinasiEdit.route}/{${DestinasiEdit.itemIdArg}}",
            arguments = listOf(
                navArgument(DestinasiEdit.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            EditSiswaScreen(
                navigateBack = kembaliKeHome,
                onNavigateUp = {
                    navController.navigateUp()
                }
            )
        }
    }
}
