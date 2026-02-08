package com.cyberguardian.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.cyberguardian.app.data.Screen
import com.cyberguardian.app.ui.theme.*
import com.cyberguardian.app.viewmodel.AppViewModel

@Composable
fun ParentDashboardScreen(
    viewModel: AppViewModel,
    navController: NavController,
    onNavigate: (String) -> Unit
) {
    val appState by viewModel.appState.collectAsState()
    var selectedTab by remember { mutableStateOf(0) }
    var showNotifications by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = when (selectedTab) {
                                0 -> "Dashboard"
                                1 -> "Activity"
                                2 -> "Threats"
                                3 -> "Settings"
                                else -> "Dashboard"
                            },
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = appState.user?.name ?: "",
                            fontSize = 12.sp,
                            color = Gray500
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { showNotifications = !showNotifications }) {
                        Badge(
                            containerColor = if (appState.threats.isNotEmpty()) Red500 else Color.Transparent
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Notifications"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Gray900
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Dashboard, null) },
                    label = { Text("Dashboard", fontSize = 10.sp) }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.Activity, null) },
                    label = { Text ("Activity", fontSize = 10.sp) }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.Shield, null) },
                    label = { Text("Threats", fontSize = 10.sp) }
                )
                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = { Icon(Icons.Default.Settings, null) },
                    label = { Text("Settings", fontSize = 10.sp) }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Gray50)
        ) {
            when (selectedTab) {
                0 -> DashboardContent(onNavigate)
                1 -> LiveActivityScreen(onBack = {})
                2 -> ThreatCenterScreen(onBack = {})
                3 -> SettingsScreen(viewModel, {}, { viewModel.logout() })
            }
        }
    }
}

@Composable
fun DashboardContent(onNavigate: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Stats
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Screen Time",
                    value = "4h 32m",
                    icon = Icons.Default.Schedule,
                    color = Blue600
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Threats",
                    value = "13",
                    icon = Icons.Default.Shield,
                    color = Red500
                )
            }
        }

        // Menu items
        item {
            MenuCard(
                icon = Icons.Default.Description,
                title = "Daily Report",
                subtitle = "Today's activity summary",
                colorTint = Orange500,
                onClick = { onNavigate(Screen.DailyReport.route) }
            )
        }

        item {
            MenuCard(
                icon = Icons.Default.TrendingUp,
                title = "Weekly Insights",
                subtitle = "Trends & patterns",
                colorTint = Color(0xFF9333EA),
                onClick = { onNavigate(Screen.WeeklyInsights.route) }
            )
        }
    }
}

@Composable
fun StatCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    icon: ImageVector,
    color: Color
) {
    Card(
        modifier = modifier.height(120.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column {
                Text(
                    text = value,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gray900
                )
                Text(
                    text = title,
                    fontSize = 12.sp,
                    color = Gray500,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun MenuCard(
    icon: ImageVector,
    title String,
    subtitle: String,
    colorTint: Color,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(colorTint.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = colorTint,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold,
                        color = Gray900,
                        fontSize = 16.sp
                    )
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        color = Gray500
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Gray500
            )
        }
    }
}
