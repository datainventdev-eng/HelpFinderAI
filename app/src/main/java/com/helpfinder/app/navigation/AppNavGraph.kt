package com.helpfinder.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.helpfinder.app.ui.screens.DetailScreen
import com.helpfinder.app.ui.screens.HomeScreen
import com.helpfinder.app.ui.screens.OnboardingScreen
import com.helpfinder.app.ui.screens.PostRequestScreen
import com.helpfinder.app.ui.screens.ResultsScreen
import com.helpfinder.app.ui.screens.SettingsScreen
import com.helpfinder.app.ui.screens.SignInScreen
import com.helpfinder.app.ui.screens.SignUpScreen
import com.helpfinder.app.ui.screens.VerificationScreen
import com.helpfinder.app.ui.screens.SplashScreen
import com.helpfinder.app.ui.viewmodel.AppViewModel

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val viewModel: AppViewModel = viewModel()
    val state by viewModel.state.collectAsState()

    NavHost(navController = navController, startDestination = NavRoutes.Splash) {
        composable(NavRoutes.Splash) {
            SplashScreen {
                navController.navigate(NavRoutes.SignIn) {
                    popUpTo(NavRoutes.Splash) { inclusive = true }
                }
            }
        }
        composable(NavRoutes.SignIn) {
            SignInScreen(
                onSignIn = {
                    navController.navigate(NavRoutes.Onboarding) {
                        popUpTo(NavRoutes.SignIn) { inclusive = true }
                    }
                },
                onSignUp = { navController.navigate(NavRoutes.SignUp) }
            )
        }
        composable(NavRoutes.SignUp) {
            SignUpScreen(
                onBack = { navController.popBackStack() },
                onCreateAccount = { navController.navigate(NavRoutes.Verify) }
            )
        }
        composable(NavRoutes.Verify) {
            VerificationScreen(
                onBack = { navController.popBackStack() },
                onVerified = {
                    navController.navigate(NavRoutes.Onboarding) {
                        popUpTo(NavRoutes.SignIn) { inclusive = true }
                    }
                }
            )
        }
        composable(NavRoutes.Onboarding) {
            androidx.compose.runtime.LaunchedEffect(state.hasLocationPermission) {
                if (state.hasLocationPermission) {
                    navController.navigate(NavRoutes.Home) {
                        popUpTo(NavRoutes.Onboarding) { inclusive = true }
                    }
                }
            }
            OnboardingScreen(
                state = state,
                onPermissionResult = { granted ->
                    viewModel.setLocationPermission(granted)
                    if (granted) {
                        navController.navigate(NavRoutes.Home) {
                            popUpTo(NavRoutes.Onboarding) { inclusive = true }
                        }
                    }
                },
                onSkip = {
                    navController.navigate(NavRoutes.Home) {
                        popUpTo(NavRoutes.Onboarding) { inclusive = true }
                    }
                }
            )
        }
        composable(NavRoutes.Home) {
            HomeScreen(
                state = state,
                onQueryChange = viewModel::updateQuery,
                onCategorySelected = viewModel::updateCategory,
                onFindNearby = { navController.navigate(NavRoutes.Results) },
                onPostRequest = { navController.navigate(NavRoutes.PostRequest) },
                onOpenSettings = { navController.navigate(NavRoutes.Settings) }
            )
        }
        composable(NavRoutes.Results) {
            ResultsScreen(
                state = state,
                onBack = { navController.popBackStack() },
                onQueryChange = viewModel::updateQuery,
                onCategorySelected = viewModel::updateCategory,
                onViewModeChange = viewModel::updateViewMode,
                onOpenDetails = { helperId -> navController.navigate(NavRoutes.detailRoute(helperId)) },
                onRefreshLocation = viewModel::refreshLocation,
                onPermissionResult = viewModel::setLocationPermission,
                onOpenSettings = { navController.navigate(NavRoutes.Settings) }
            )
        }
        composable(
            route = "${NavRoutes.Detail}/{helperId}",
            arguments = listOf(navArgument("helperId") { type = NavType.StringType })
        ) { backStackEntry ->
            val helperId = backStackEntry.arguments?.getString("helperId") ?: return@composable
            DetailScreen(
                helper = viewModel.getHelperById(helperId),
                reviews = viewModel.getReviewsForHelper(helperId),
                onBack = { navController.popBackStack() }
            )
        }
        composable(NavRoutes.PostRequest) {
            PostRequestScreen(
                onBack = { navController.popBackStack() },
                onSubmit = { category, description, phone ->
                    viewModel.submitRequest(category, description, phone)
                    navController.popBackStack()
                }
            )
        }
        composable(NavRoutes.Settings) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
