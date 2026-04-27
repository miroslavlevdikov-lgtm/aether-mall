package com.aethermall.app.ui.composable.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.aethermall.app.ui.composable.screen.cart.CartScreen
import com.aethermall.app.ui.composable.screen.checkout.CheckoutScreen
import com.aethermall.app.ui.composable.screen.home.HomeScreen
import com.aethermall.app.ui.composable.screen.onboarding.OnboardingScreen
import com.aethermall.app.ui.composable.screen.order.OrdersScreen
import com.aethermall.app.ui.composable.screen.athldetails.ATHLDetailsScreen
import com.aethermall.app.ui.composable.screen.settings.SettingsScreen
import com.aethermall.app.ui.composable.screen.splash.SplashScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = NavRoute.Splash,
        modifier = modifier,
    ) {
        composable<NavRoute.Splash> {
            SplashScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(route = NavRoute.Home) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToOnboarding = {
                    navController.navigate(route = NavRoute.Onboarding) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoute.Onboarding> {
            OnboardingScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(NavRoute.Home) {
                        popUpTo(NavRoute.Onboarding) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoute.Home> {
            HomeScreen(
                onNavigateToATHLDetails = { id: Int ->
                    navController.navigate(
                        route = NavRoute.ATHLDetails(id = id)
                    )
                }
            )
        }

        composable<NavRoute.ATHLDetails> { backStackEntry ->
            val athlDetails: NavRoute.ATHLDetails = backStackEntry.toRoute()
            ATHLDetailsScreen(
                athlId = athlDetails.id,
            )
        }

        composable<NavRoute.Cart> {
            CartScreen(
                onNavigateToCheckoutScreen = {
                    navController.navigate(NavRoute.Checkout)
                }
            )
        }

        composable<NavRoute.Checkout> {
            CheckoutScreen(
                onNavigateToOrdersScreen = {
                    navController.navigate(NavRoute.Orders) {
                        popUpTo(NavRoute.Home) { inclusive = false }
                    }
                }
            )
        }

        composable<NavRoute.Orders> {
            OrdersScreen()
        }

        composable<NavRoute.Settings> {
            SettingsScreen()
        }
    }
}