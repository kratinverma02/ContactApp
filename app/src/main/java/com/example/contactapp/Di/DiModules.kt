package com.example.contactapp.Di

import android.app.Application
import androidx.room.Room
import com.example.contactapp.model.database.ContactDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DiModules {

    @Provides
    fun provideDatabase(context: Application): ContactDatabase {
        return Room.databaseBuilder(
            context.baseContext,
            ContactDatabase::class.java,
            "contact_database"
        ).build()
    }
}