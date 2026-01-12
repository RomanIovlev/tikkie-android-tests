package com.tikkie.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.tikkie.presentation.details.PaymentDetailsScreen
import com.tikkie.presentation.main.MainScreen
import com.tikkie.presentation.request.RequestStep1AmountScreen
import com.tikkie.presentation.request.RequestStep2DescriptionScreen
import com.tikkie.presentation.request.RequestStep3ShareScreen
import com.tikkie.presentation.request.RequestStep4SuccessScreen
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun TikkieNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(Screen.Main.route) {
            MainScreen(
                onNavigateToCreateRequest = {
                    navController.navigate(Screen.RequestStep1Amount.route)
                },
                onNavigateToPaymentDetails = { paymentId ->
                    navController.navigate(Screen.PaymentDetails.createRoute(paymentId))
                }
            )
        }
        
        composable(Screen.RequestStep1Amount.route) {
            RequestStep1AmountScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToStep2 = { amount ->
                    navController.navigate(Screen.RequestStep2Description.createRoute(amount))
                }
            )
        }
        
        composable(
            route = Screen.RequestStep2Description.route,
            arguments = listOf(
                navArgument("amount") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val amount = backStackEntry.arguments?.getString("amount") ?: "0.00"
            RequestStep2DescriptionScreen(
                amount = amount,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToStep3 = { description ->
                    navController.navigate(
                        Screen.RequestStep3Share.createRoute(amount, description)
                    )
                },
                onNavigateToPaymentDetails = { paymentId ->
                    // Clear the back stack up to Main screen and navigate to payment details
                    navController.popBackStack(Screen.Main.route, inclusive = false)
                    navController.navigate(Screen.PaymentDetails.createRoute(paymentId))
                }
            )
        }
        
        composable(
            route = Screen.RequestStep3Share.route,
            arguments = listOf(
                navArgument("amount") { type = NavType.StringType },
                navArgument("description") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val amount = backStackEntry.arguments?.getString("amount") ?: "0.00"
            val description = backStackEntry.arguments?.getString("description") ?: ""
            RequestStep3ShareScreen(
                amount = amount,
                description = description,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onPaymentRequestCreated = {
                    navController.navigate(
                        Screen.RequestStep4Success.createRoute(amount, description)
                    )
                }
            )
        }
        
        composable(
            route = Screen.RequestStep4Success.route,
            arguments = listOf(
                navArgument("amount") { type = NavType.StringType },
                navArgument("description") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val amount = backStackEntry.arguments?.getString("amount") ?: "0.00"
            val description = backStackEntry.arguments?.getString("description") ?: ""
            RequestStep4SuccessScreen(
                amount = amount,
                description = description,
                onNavigateToPayments = {
                    navController.popBackStack(Screen.Main.route, inclusive = false)
                }
            )
        }
        
        composable(
            route = Screen.PaymentDetails.route,
            arguments = listOf(
                navArgument("paymentId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val paymentId = backStackEntry.arguments?.getString("paymentId") ?: ""
            PaymentDetailsScreen(
                paymentId = paymentId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

