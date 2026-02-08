package com.cyberguardian.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberguardian.app.ui.theme.*

// Simplified placeholder screens for the remaining views

@Composable
fun LiveActivityScreen(onBack: () -> Unit) {
    SimplePlaceholderScreen(title = "Live Activity", onBack = onBack)
}

@Composable
fun ThreatCenterScreen(onBack: () -> Unit) {
    SimplePlaceholderScreen(title = "Threat Center", onBack = onBack)
}

@Composable
fun DailyReportScreen(onBack: () -> Unit) {
    SimplePlaceholderScreen(title = "Daily Report", onBack = onBack)
}

@Composable
fun WeeklyInsightsScreen(onBack: () -> Unit) {
    SimplePlaceholderScreen(title = "Weekly Insights", onBack = onBack)
}

@Composable
fun SettingsScreen(
    viewModel: com.cyberguardian.app.viewmodel.AppViewModel,
    onBack: () -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    if (onBack != {}) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.Default.ArrowBack, null)
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val appState = viewModel.appState.collectAsState().value
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = appState.user?.name ?: "",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = appState.user?.email ?: "",
                        fontSize = 14.sp,
                        color = Gray500
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Red500
                )
            ) {
                Text("Sign Out")
            }
        }
    }
}

@Composable
private fun SimplePlaceholderScreen(title: String, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Gray50)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(10) { index ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "$title Item ${index + 1}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Gray900
                            )
                            Text(
                                text = "Sample data for demonstration",
                                fontSize = 12.sp,
                                color = Gray500,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
