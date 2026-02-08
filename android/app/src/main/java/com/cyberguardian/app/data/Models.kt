package com.cyberguardian.app.data

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "parent", // "parent" or "admin"
    val status: String = "active",
    val createdAt: Long = System.currentTimeMillis()
)

data class Child(
    val id: String = "",
    val name: String = "",
    val age: String = "",
    val device: String = "Android",
    val parentId: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

data class Threat(
    val id: String = "",
    val type: String = "",
    val source: String = "",
    val target: String = "",
    val status: String = "blocked",
    val parentId: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

data class AppUsage(
    val name: String,
    val time: String,
    val category: String,
    val icon: String = ""
)

data class ActivityLog(
    val app: String,
    val time: String,
    val action: String,
    val icon: String = ""
)

data class SystemHealth(
    val cpu: Float = 32f,
    val ram: Float = 54f,
    val api: Float = 99.9f
)

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Auth : Screen("auth")
    object ParentDashboard : Screen("parent/dashboard")
    object ParentActivity : Screen("parent/activity")
    object ParentThreats : Screen("parent/threats")
    object ParentSettings : Screen("parent/settings")
    object DailyReport : Screen("parent/daily_report")
    object WeeklyInsights : Screen("parent/weekly_insights")
    object AdminDashboard : Screen("admin/dashboard")
}
