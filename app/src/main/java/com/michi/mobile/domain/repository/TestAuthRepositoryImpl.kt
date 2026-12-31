package com.michi.mobile.domain.repository

import com.michi.mobile.data.local.TokenManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

private const val TEST_NETWORK_DELAY_MS = 800L
private const val TEST_TOKEN = "mock-jwt-token-michi"

@Singleton
class TestAuthRepositoryImpl @Inject constructor(
    private val tokenManager: TokenManager,
) : AuthRepository {

    override val token: Flow<String?> = tokenManager.token
    override val hasCompletedOnboarding: Flow<Boolean> = tokenManager.hasCompletedOnboarding

    override suspend fun login(email: String, password: String): Result<String> {
        delay(TEST_NETWORK_DELAY_MS)
        return if (email.isNotBlank() && password.isNotBlank()) {
            tokenManager.saveTokens(accessToken = TEST_TOKEN, refreshToken = null)
            Result.success(TEST_TOKEN)
        } else {
            Result.failure(IllegalArgumentException("Invalid credentials"))
        }
    }

    override suspend fun resetPassword(email: String): Result<Unit> {
        delay(TEST_NETWORK_DELAY_MS)
        return Result.success(Unit)
    }

    override suspend fun setOnboardingCompleted(completed: Boolean) {
        tokenManager.setOnboardingCompleted(completed)
    }

    override suspend fun logout() {
        tokenManager.clearToken()
    }
}
