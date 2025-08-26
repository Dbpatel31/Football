package com.example.football.di

import com.example.football.data.repositiory.PlayerDatabaseRepoImpl
import com.example.football.data.repositiory.PlayerRepoImpl
import com.example.football.domain.repository.PlayerDatabaseRepo
import com.example.football.domain.repository.PlayerRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun providePlayerRepo(impl:PlayerRepoImpl):PlayerRepo= impl

    @Provides
    fun providePlayerDatabaseRepo(impl:PlayerDatabaseRepoImpl):PlayerDatabaseRepo= impl
}