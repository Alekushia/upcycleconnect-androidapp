package com.upcycleconnect.app.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.upcycleconnect.app.AuthGate
import com.upcycleconnect.app.MainViewModel
import com.upcycleconnect.app.data.api.SessionEvent
import com.upcycleconnect.app.data.api.SessionEvents
import com.upcycleconnect.app.ui.components.LoadingBox
import kotlinx.coroutines.launch

@Composable
fun AppRoot(mainViewModel: MainViewModel = hiltViewModel()) {
    val gate by mainViewModel.authGate.collectAsState()

    LaunchedEffect(Unit) {
        SessionEvents.events.collect { event ->
            if (event == SessionEvent.Unauthorized) {
                mainViewModel.onSessionInvalidated()
            }
        }
    }

    when (gate) {
        AuthGate.Loading -> LoadingBox()
        AuthGate.LoggedOut -> AuthFlow(onAuthenticated = mainViewModel::onAuthenticated)
        AuthGate.LoggedIn -> MainApp(onLoggedOut = mainViewModel::onSessionInvalidated)
    }
}

@Composable
private fun AuthFlow(onAuthenticated: () -> Unit) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        authGraph(navController = navController, onAuthenticated = onAuthenticated)
    }
}

@Composable
private fun MainApp(onLoggedOut: () -> Unit) {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = backStackEntry?.destination?.hierarchy?.any { dest ->
        dest.route in BottomTab.entries.map { it.route }
    } == true && currentRoute in BottomTab.entries.map { it.route }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(navController = navController)
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.MARKETPLACE,
            modifier = Modifier.padding(padding)
        ) {
            mainGraph(
                navController = navController,
                onLoggedOut = onLoggedOut,
                snackbar = { message -> scope.launch { snackbarHostState.showSnackbar(message) } }
            )
        }
    }
}
