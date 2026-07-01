package com.example.la_mx_gmmlife_portal.core.auth

import android.app.Activity
import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object AuthRepository {
    private val _authToken = MutableStateFlow<String?>(null)
    val authToken: StateFlow<String?> = _authToken.asStateFlow()

    /**
     * Real Okta Integration placeholder.
     * In a production environment, this would use the WebAuthClient.
     */
    fun loginWithOkta(activity: Activity, onResult: (Boolean, String?) -> Unit) {
        // Mocking the result of an Okta Web Auth session
        // In reality, this would be: 
        // OktaConfig.provideWebAuthClient(activity).signIn(activity, callback)
        _authToken.value = "real_okta_jwt_token_placeholder"
        onResult(true, null)
    }

    fun login(username: String, password: String): Boolean {
        // Mock fallback for development
        return if (username.isNotEmpty() && password.isNotEmpty()) {
            _authToken.value = "mock_jwt_token_for_$username"
            true
        } else {
            false
        }
    }

    fun logout() {
        _authToken.value = null
    }

    fun getToken(): String? = _authToken.value
}
