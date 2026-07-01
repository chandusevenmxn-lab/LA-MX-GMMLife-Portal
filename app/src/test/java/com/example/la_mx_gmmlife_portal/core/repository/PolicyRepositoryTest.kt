package com.example.la_mx_gmmlife_portal.core.repository

import com.example.la_mx_gmmlife_portal.core.network.InsuranceApiService
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class PolicyRepositoryTest {

    private lateinit var apiService: InsuranceApiService
    private lateinit var repository: PolicyRepository

    @Before
    fun setup() {
        apiService = mockk()
        repository = PolicyRepository(apiService)
    }

    @Test
    fun `getPolicies returns success with mock data`() = runTest {
        val result = repository.getPolicies()
        assertTrue(result.isSuccess)
        assertTrue(result.getOrNull()?.isNotEmpty() == true)
    }

    @Test
    fun `renewPolicy returns success`() = runTest {
        val result = repository.renewPolicy("POL-001")
        assertTrue(result.isSuccess)
        assertTrue(result.getOrNull() == true)
    }
}
