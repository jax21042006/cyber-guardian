package com.cyberguardian.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cyberguardian.app.data.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

data class AppState(
    val isAuthenticated: Boolean = false,
    val onboardingComplete: Boolean = false,
    val user: User? = null,
    val children: List<Child> = emptyList(),
    val threats: List<Threat> = emptyList(),
    val users: List<User> = emptyList(),
    val systemHealth: SystemHealth = SystemHealth()
)

class AppViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()
    private val appId = "cyberguardian-default"
    
    private val _appState = MutableStateFlow(AppState())
    val appState: StateFlow<AppState> = _appState.asStateFlow()

    init {
        checkAuthState()
        loadOnboardingState()
    }

    private fun checkAuthState() {
        val currentUser = auth.currentUser
        _appState.value = _appState.value.copy(
            isAuthenticated = currentUser != null
        )
    }

    private fun loadOnboardingState() {
        // In a real app, load from SharedPreferences
        // For now, default to false
    }

    fun completeOnboarding() {
        // Save to SharedPreferences in real app
        _appState.value = _appState.value.copy(onboardingComplete = true)
    }

    fun login(email: String, password: String, name: String, role: String) {
        viewModelScope.launch {
            try {
                // Sign in anonymously for demo
                auth.signInAnonymously().await()
                
                // Check if user exists in Firestore
                val userQuery = db.collection("artifacts")
                    .document(appId)
                    .collection("public")
                    .document("data")
                    .collection("users")
                    .whereEqualTo("email", email)
                    .get()
                    .await()

                val user = if (userQuery.isEmpty) {
                    // Create new user
                    val newUser = User(
                        id = java.util.UUID.randomUUID().toString(),
                        email = email,
                        name = name,
                        role = role
                    )
                    db.collection("artifacts")
                        .document(appId)
                        .collection("public")
                        .document("data")
                        .collection("users")
                        .document(newUser.id)
                        .set(newUser)
                        .await()
                    newUser
                } else {
                    val doc = userQuery.documents[0]
                    User(
                        id = doc.id,
                        email = doc.getString("email") ?: "",
                        name = doc.getString("name") ?: "",
                        role = doc.getString("role") ?: "parent"
                    )
                }

                _appState.value = _appState.value.copy(
                    isAuthenticated = true,
                    user = user
                )

                if (role == "parent") {
                    loadParentData(user.id)
                } else if (role == "admin") {
                    loadAdminData()
                }
            } catch (e: Exception) {
                // Handle error
                e.printStackTrace()
            }
        }
    }

    fun logout() {
        auth.signOut()
        _appState.value = AppState(onboardingComplete = true)
    }

    private fun loadParentData(parentId: String) {
        viewModelScope.launch {
            try {
                // Load children
                db.collection("artifacts")
                    .document(appId)
                    .collection("public")
                    .document("data")
                    .collection("children")
                    .whereEqualTo("parentId", parentId)
                    .addSnapshotListener { snapshot, _ ->
                        val children = snapshot?.documents?.map { doc ->
                            Child(
                                id = doc.id,
                                name = doc.getString("name") ?: "",
                                age = doc.getString("age") ?: "",
                                device = doc.getString("device") ?: "Android",
                                parentId = doc.getString("parentId") ?: ""
                            )
                        } ?: emptyList()
                        _appState.value = _appState.value.copy(children = children)
                    }

                // Load threats
                db.collection("artifacts")
                    .document(appId)
                    .collection("public")
                    .document("data")
                    .collection("threats")
                    .whereEqualTo("parentId", parentId)
                    .addSnapshotListener { snapshot, _ ->
                        val threats = snapshot?.documents?.map { doc ->
                            Threat(
                                id = doc.id,
                                type = doc.getString("type") ?: "",
                                source = doc.getString("source") ?: "",
                                target = doc.getString("target") ?: "",
                                status = doc.getString("status") ?: "blocked",
                                parentId = doc.getString("parentId") ?: ""
                            )
                        } ?: emptyList()
                        _appState.value = _appState.value.copy(threats = threats)
                    }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun loadAdminData() {
        viewModelScope.launch {
            try {
                // Load all users
                db.collection("artifacts")
                    .document(appId)
                    .collection("public")
                    .document("data")
                    .collection("users")
                    .addSnapshotListener { snapshot, _ ->
                        val users = snapshot?.documents?.map { doc ->
                            User(
                                id = doc.id,
                                name = doc.getString("name") ?: "",
                                email = doc.getString("email") ?: "",
                                role = doc.getString("role") ?: "parent",
                                status = doc.getString("status") ?: "active"
                            )
                        } ?: emptyList()
                        _appState.value = _appState.value.copy(users = users)
                    }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun addChild(name: String, age: String, device: String) {
        viewModelScope.launch {
            try {
                val parentId = _appState.value.user?.id ?: return@launch
                val child = Child(
                    id = java.util.UUID.randomUUID().toString(),
                    name = name,
                    age = age,
                    device = device,
                    parentId = parentId
                )
                db.collection("artifacts")
                    .document(appId)
                    .collection("public")
                    .document("data")
                    .collection("children")
                    .document(child.id)
                    .set(child)
                    .await()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun deleteUser(userId: String) {
        viewModelScope.launch {
            try {
                db.collection("artifacts")
                    .document(appId)
                    .collection("public")
                    .document("data")
                    .collection("users")
                    .document(userId)
                    .delete()
                    .await()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
