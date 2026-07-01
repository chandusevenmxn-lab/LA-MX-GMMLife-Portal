package com.example.la_mx_gmmlife_portal.core.network

import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Body
import retrofit2.http.Path

interface InsuranceApiService {
    
    // Policy Service Endpoints
    @GET("policies")
    suspend fun getPolicies(): List<Policy>

    @GET("policies/{id}")
    suspend fun getPolicyDetails(@Path("id") policyId: String): Policy

    // Claims Service Endpoints
    @POST("claims")
    suspend fun submitClaim(@Body claim: ClaimRequest): ClaimResponse
}

data class Policy(
    val id: String,
    val type: String,
    val status: String,
    val premium: Double
)

data class ClaimRequest(
    val policyId: String,
    val description: String,
    val amount: Double
)

data class ClaimResponse(
    val claimId: String,
    val status: String
)

data class Claim(
    val id: String,
    val policyId: String,
    val description: String,
    val amount: Double,
    val status: String
)
