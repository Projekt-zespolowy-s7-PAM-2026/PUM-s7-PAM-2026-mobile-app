package com.michi.mobile.domain.repository

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val token: Flow<String?>
    val hasCompletedOnboarding: Flow<Boolean>

    suspend fun login(email: String, password: String): Result<String>
    suspend fun resetPassword(email: String): Result<Unit>
    suspend fun setOnboardingCompleted(completed: Boolean)
    suspend fun logout()
}
