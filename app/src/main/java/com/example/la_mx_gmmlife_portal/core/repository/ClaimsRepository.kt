package com.example.la_mx_gmmlife_portal.core.repository

import com.example.la_mx_gmmlife_portal.core.network.Claim
import com.example.la_mx_gmmlife_portal.core.network.ClaimRequest
import com.example.la_mx_gmmlife_portal.core.network.InsuranceApiService
import com.example.la_mx_gmmlife_portal.core.network.NetworkModule
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ClaimsRepository(private val apiService: InsuranceApiService = NetworkModule.apiService) {

    suspend fun getClaims(): Result<List<Claim>> = withContext(Dispatchers.IO) {
        try {
            val mockClaims = listOf(
                Claim("CLM-001", "POL-001", "Accident claim", 500.0, "Approved"),
                Claim("CLM-002", "POL-002", "Water damage", 1200.0, "Pending"),
                Claim("CLM-003", "POL-001", "Medical expense", 200.0, "Rejected")
            )
            Result.success(mockClaims)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun submitClaim(request: ClaimRequest): Result<String> = withContext(Dispatchers.IO) {
        try {
            // val response = apiService.submitClaim(request)
            Result.success("CLM-${System.currentTimeMillis()}")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
