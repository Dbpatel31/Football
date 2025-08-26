package com.example.football.di

import android.content.Context
import androidx.room.Room
import com.example.football.data.local.PlayerDao
import com.example.football.data.local.PlayerDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    fun provideDatabase(@ApplicationContext context: Context):PlayerDatabase= Room.databaseBuilder(context, PlayerDatabase::class.java,"football_db").fallbackToDestructiveMigration().build()

    @Provides
    fun providePlayerDao(db:PlayerDatabase): PlayerDao= db.playerDao()
}