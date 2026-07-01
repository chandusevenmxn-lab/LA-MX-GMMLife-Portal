package com.example.la_mx_gmmlife_portal.features.claims

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.la_mx_gmmlife_portal.core.network.Claim
import com.example.la_mx_gmmlife_portal.core.network.ClaimRequest
import com.example.la_mx_gmmlife_portal.core.network.Policy
import com.example.la_mx_gmmlife_portal.core.repository.ClaimsRepository
import com.example.la_mx_gmmlife_portal.core.repository.PolicyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ClaimsViewModel(
    private val claimsRepository: ClaimsRepository = ClaimsRepository(),
    private val policyRepository: PolicyRepository = PolicyRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow<ClaimsUiState>(ClaimsUiState.Idle)
    val uiState: StateFlow<ClaimsUiState> = _uiState.asStateFlow()

    private val _policies = MutableStateFlow<List<Policy>>(emptyList())
    val policies: StateFlow<List<Policy>> = _policies.asStateFlow()

    private val _claims = MutableStateFlow<List<Claim>>(emptyList())
    val claims: StateFlow<List<Claim>> = _claims.asStateFlow()

    init {
        fetchPolicies()
        fetchClaims()
    }

    private fun fetchClaims() {
        viewModelScope.launch {
            claimsRepository.getClaims()
                .onSuccess { _claims.value = it }
        }
    }

    private fun fetchPolicies() {
        viewModelScope.launch {
            policyRepository.getPolicies()
                .onSuccess { _policies.value = it }
        }
    }

    fun submitClaim(policyId: String, description: String, amount: Double) {
        if (policyId.isEmpty() || description.isEmpty() || amount <= 0) {
            _uiState.value = ClaimsUiState.Error("Please fill in all fields correctly.")
            return
        }

        viewModelScope.launch {
            _uiState.value = ClaimsUiState.Loading
            val request = ClaimRequest(policyId, description, amount)
            claimsRepository.submitClaim(request)
                .onSuccess { 
                    _uiState.value = ClaimsUiState.Success("Claim submitted successfully! ID: $it")
                    fetchClaims() // Refresh list
                }
                .onFailure { _uiState.value = ClaimsUiState.Error(it.message ?: "Submission failed") }
        }
    }

    fun resetState() {
        _uiState.value = ClaimsUiState.Idle
    }
}

sealed class ClaimsUiState {
    object Idle : ClaimsUiState()
    object Loading : ClaimsUiState()
    data class Success(val message: String) : ClaimsUiState()
    data class Error(val message: String) : ClaimsUiState()
}
