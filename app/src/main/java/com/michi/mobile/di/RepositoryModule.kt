package com.michi.mobile.di

import com.michi.mobile.domain.repository.TestAuthRepositoryImpl
import com.michi.mobile.domain.repository.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
@Suppress("unused")
interface RepositoryModule {
    @Binds
    @Singleton
    fun bindAuthRepository(impl: TestAuthRepositoryImpl): AuthRepository
}
