package org.delcom.pam_p4_ifs23041.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_p4_ifs23041.helper.ConstHelper
import org.delcom.pam_p4_ifs23041.ui.components.CustomSnackbar
import org.delcom.pam_p4_ifs23041.ui.screens.HomeScreen
import org.delcom.pam_p4_ifs23041.ui.screens.FruitsAddScreen
import org.delcom.pam_p4_ifs23041.ui.screens.FruitsDetailScreen
import org.delcom.pam_p4_ifs23041.ui.screens.FruitsEditScreen
import org.delcom.pam_p4_ifs23041.ui.screens.FruitsScreen
import org.delcom.pam_p4_ifs23041.ui.screens.ProfileScreen
import org.delcom.pam_p4_ifs23041.ui.viewmodels.FruitViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
    fruitViewModel: FruitViewModel
) {
    // Inisialisasi SnackbarHostState
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState){ snackbarData ->
            CustomSnackbar(snackbarData, onDismiss = { snackbarHostState.currentSnackbarData?.dismiss() })
        } },
    ) { _ ->
        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))

        ) {
            // Home
            composable(
                route = ConstHelper.RouteNames.Home.path,
            ) { _ ->
                HomeScreen(
                    navController = navController,
                )
            }

            // Profile
            composable(
                route = ConstHelper.RouteNames.Profile.path,
            ) { _ ->
                ProfileScreen(
                    navController = navController,
                    fruitViewModel = fruitViewModel
                )
            }

            // Fruits
            composable(
                route = ConstHelper.RouteNames.Fruits.path,
            ) { _ ->
                FruitsScreen(
                    navController = navController,
                    fruitViewModel = fruitViewModel
                )
            }

            // Fruits Add
            composable(
                route = ConstHelper.RouteNames.FruitsAdd.path,
            ) { _ ->
                FruitsAddScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    fruitViewModel = fruitViewModel
                )
            }

            // Fruits Detail
            composable(
                route = ConstHelper.RouteNames.FruitsDetail.path,
                arguments = listOf(
                    navArgument("fruitId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val fruitId = backStackEntry.arguments?.getString("fruitId") ?: ""

                FruitsDetailScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    fruitViewModel = fruitViewModel,
                    fruitId = fruitId
                )
            }

            // Fruits Edit
            composable(
                route = ConstHelper.RouteNames.FruitsEdit.path,
                arguments = listOf(
                    navArgument("fruitId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val fruitId = backStackEntry.arguments?.getString("fruitId") ?: ""

                FruitsEditScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    fruitViewModel = fruitViewModel,
                    fruitId = fruitId
                )
            }
        }
    }

}