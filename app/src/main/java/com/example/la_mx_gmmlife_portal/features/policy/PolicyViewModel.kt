package com.example.la_mx_gmmlife_portal.features.policy

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.la_mx_gmmlife_portal.core.network.Policy
import com.example.la_mx_gmmlife_portal.core.repository.PaymentRepository
import com.example.la_mx_gmmlife_portal.core.repository.PolicyRepository
import com.example.la_mx_gmmlife_portal.core.telemetry.TelemetryManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PolicyViewModel(
    private val policyRepository: PolicyRepository = PolicyRepository(),
    private val paymentRepository: PaymentRepository = PaymentRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow<PolicyUiState>(PolicyUiState.Loading)
    val uiState: StateFlow<PolicyUiState> = _uiState.asStateFlow()

    init {
        fetchPolicies()
    }

    fun fetchPolicies() {
        viewModelScope.launch {
            _uiState.value = PolicyUiState.Loading
            policyRepository.getPolicies()
                .onSuccess { 
                    _uiState.value = PolicyUiState.Success(it)
                    TelemetryManager.logEvent("PoliciesLoaded", mapOf("count" to it.size.toString()))
                }
                .onFailure { 
                    _uiState.value = PolicyUiState.Error("Failed to load policies: ${it.message}")
                    TelemetryManager.logError("PolicyLoadError", it)
                }
        }
    }

    fun renewPolicy(policyId: String) {
        viewModelScope.launch {
            // Find policy to get amount
            val policy = (uiState.value as? PolicyUiState.Success)?.policies?.find { it.id == policyId }
            val amount = policy?.premium ?: 0.0

            paymentRepository.processPayment(policyId, amount)
                .onSuccess { 
                    policyRepository.renewPolicy(policyId)
                        .onSuccess { fetchPolicies() }
                }
                .onFailure { TelemetryManager.logError("RenewalPaymentFailed", it) }
        }
    }
}

sealed class PolicyUiState {
    object Loading : PolicyUiState()
    data class Success(val policies: List<Policy>) : PolicyUiState()
    data class Error(val message: String) : PolicyUiState()
}
