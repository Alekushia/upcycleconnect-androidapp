package com.upcycleconnect.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.upcycleconnect.app.ui.auth.EmailPendingScreen
import com.upcycleconnect.app.ui.auth.LoginScreen
import com.upcycleconnect.app.ui.auth.RegisterScreen
import com.upcycleconnect.app.ui.marketplace.DepositDetailScreen
import com.upcycleconnect.app.ui.marketplace.FavoritesScreen
import com.upcycleconnect.app.ui.marketplace.MarketplaceScreen
import com.upcycleconnect.app.ui.prestations.CreateEditPrestationScreen
import com.upcycleconnect.app.ui.prestations.MesPrestationsScreen
import com.upcycleconnect.app.ui.prestations.PrestationDetailScreen
import com.upcycleconnect.app.ui.profile.ProfileScreen
import com.upcycleconnect.app.ui.suivis.PurchaseDetailScreen
import com.upcycleconnect.app.ui.suivis.SuivisScreen
import java.net.URLDecoder

fun NavGraphBuilder.authGraph(
    navController: NavHostController,
    onAuthenticated: () -> Unit
) {
    composable(Routes.LOGIN) {
        LoginScreenHost(
            navController = navController,
            onAuthenticated = onAuthenticated
        )
    }
    composable(Routes.REGISTER) {
        RegisterScreenHost(
            navController = navController,
            onAuthenticated = onAuthenticated
        )
    }
    composable(
        route = Routes.EMAIL_PENDING,
        arguments = listOf(navArgument("message") { type = NavType.StringType })
    ) { backStackEntry ->
        val encoded = backStackEntry.arguments?.getString("message").orEmpty()
        val message = runCatching { URLDecoder.decode(encoded, "UTF-8") }.getOrDefault(encoded)
        EmailPendingScreen(
            message = message,
            onBackToLogin = {
                navController.navigate(Routes.LOGIN) {
                    popUpTo(Routes.LOGIN) { inclusive = true }
                }
            }
        )
    }
}

fun NavGraphBuilder.mainGraph(
    navController: NavHostController,
    onLoggedOut: () -> Unit,
    snackbar: (String) -> Unit
) {
    composable(Routes.MARKETPLACE) {
        MarketplaceScreen(onDepositClick = { id ->
            navController.navigate(Routes.depositDetail(id))
        })
    }
    composable(Routes.FAVORITES) {
        FavoritesScreen(onDepositClick = { id ->
            navController.navigate(Routes.depositDetail(id))
        })
    }
    composable(Routes.SUIVIS) {
        SuivisScreen(onPurchaseClick = { id ->
            navController.navigate(Routes.purchaseDetail(id))
        })
    }
    composable(Routes.PRESTATIONS) {
        MesPrestationsScreen(
            onCreate = { navController.navigate(Routes.createEditPrestation(null)) },
            onPrestationClick = { id -> navController.navigate(Routes.prestationDetail(id)) },
            onEditDraft = { id -> navController.navigate(Routes.createEditPrestation(id)) }
        )
    }
    composable(Routes.PROFILE) {
        ProfileScreen(onLoggedOut = onLoggedOut, snackbar = snackbar)
    }

    composable(
        route = Routes.DEPOSIT_DETAIL,
        arguments = listOf(navArgument("depositId") { type = NavType.IntType })
    ) { entry ->
        val id = entry.arguments?.getInt("depositId") ?: return@composable
        DepositDetailScreen(
            depositId = id,
            onBack = { navController.popBackStack() },
            onNavigateToSuivis = {
                navController.navigate(Routes.SUIVIS) {
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )
    }

    composable(
        route = Routes.PURCHASE_DETAIL,
        arguments = listOf(navArgument("purchaseId") { type = NavType.IntType })
    ) { entry ->
        val id = entry.arguments?.getInt("purchaseId") ?: return@composable
        PurchaseDetailScreen(purchaseId = id, onBack = { navController.popBackStack() })
    }

    composable(
        route = Routes.PRESTATION_DETAIL,
        arguments = listOf(navArgument("prestationId") { type = NavType.IntType })
    ) { entry ->
        val id = entry.arguments?.getInt("prestationId") ?: return@composable
        PrestationDetailScreen(
            prestationId = id,
            onBack = { navController.popBackStack() },
            onEdit = { editId -> navController.navigate(Routes.createEditPrestation(editId)) }
        )
    }

    composable(
        route = Routes.CREATE_EDIT_PRESTATION,
        arguments = listOf(navArgument("prestationId") { type = NavType.IntType })
    ) { entry ->
        val rawId = entry.arguments?.getInt("prestationId") ?: -1
        CreateEditPrestationScreen(
            prestationId = rawId.takeIf { it >= 0 },
            onBack = { navController.popBackStack() }
        )
    }
}

@Composable
private fun LoginScreenHost(
    navController: NavHostController,
    onAuthenticated: () -> Unit
) {
    val viewModel: com.upcycleconnect.app.ui.auth.AuthViewModel =
        androidx.hilt.navigation.compose.hiltViewModel()

    androidx.compose.runtime.LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                com.upcycleconnect.app.ui.auth.AuthNavEvent.Authenticated -> onAuthenticated()
                is com.upcycleconnect.app.ui.auth.AuthNavEvent.EmailPending ->
                    navController.navigate(Routes.emailPending(event.message))
            }
        }
    }

    LoginScreen(
        onNavigateToRegister = { navController.navigate(Routes.REGISTER) },
        viewModel = viewModel
    )
}

@Composable
private fun RegisterScreenHost(
    navController: NavHostController,
    onAuthenticated: () -> Unit
) {
    val viewModel: com.upcycleconnect.app.ui.auth.AuthViewModel =
        androidx.hilt.navigation.compose.hiltViewModel()

    androidx.compose.runtime.LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                com.upcycleconnect.app.ui.auth.AuthNavEvent.Authenticated -> onAuthenticated()
                is com.upcycleconnect.app.ui.auth.AuthNavEvent.EmailPending ->
                    navController.navigate(Routes.emailPending(event.message))
            }
        }
    }

    RegisterScreen(
        onBackToLogin = { navController.popBackStack(Routes.LOGIN, inclusive = false) },
        viewModel = viewModel
    )
}
