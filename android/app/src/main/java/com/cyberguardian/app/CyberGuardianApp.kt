package com.cyberguardian.app

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cyberguardian.app.data.Screen
import com.cyberguardian.app.ui.screens.*
import com.cyberguardian.app.viewmodel.AppViewModel

@Composable
fun CyberGuardianApp() {
    val navController = rememberNavController()
    val viewModel: AppViewModel = viewModel()
    val appState by viewModel.appState.collectAsState()

    LaunchedEffect(appState.isAuthenticated, appState.user) {
        when {
            !appState.onboardingComplete -> {
                navController.navigate(Screen.Onboarding.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
            !appState.isAuthenticated -> {
                navController.navigate(Screen.Auth.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
            appState.user?.role == "admin" -> {
                navController.navigate(Screen.AdminDashboard.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
            else -> {
                navController.navigate(Screen.ParentDashboard.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = if (appState.onboardingComplete) Screen.Auth.route else Screen.Onboarding.route
    ) {
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onComplete = {
                    viewModel.completeOnboarding()
                }
            )
        }
        
        composable(Screen.Auth.route) {
            AuthScreen(
                onLogin = { email, password name, role ->
                    viewModel.login(email, password, name, role)
                }
            )
        }
        
        composable(Screen.ParentDashboard.route) {
            ParentDashboardScreen(
                viewModel = viewModel,
                navController = navController,
                onNavigate = { route -> navController.navigate(route) }
            )
        }
        
        composable(Screen.ParentActivity.route) {
            LiveActivityScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.ParentThreats.route) {
            ThreatCenterScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.ParentSettings.route) {
            SettingsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onLogout = { viewModel.logout() }
            )
        }
        
        composable(Screen.DailyReport.route) {
            DailyReportScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.WeeklyInsights.route) {
            WeeklyInsightsScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.AdminDashboard.route) {
            AdminDashboardScreen(
                viewModel = viewModel,
                onLogout = { viewModel.logout() }
            )
        }
    }
}
