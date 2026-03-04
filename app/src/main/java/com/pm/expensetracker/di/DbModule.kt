package com.pm.expensetracker.di

import android.content.Context
import androidx.room.Room
import com.pm.expensetracker.data.local.db.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DbModule {

    @Provides
    @Singleton
    fun provideDb(
        @ApplicationContext context: Context
    ): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "expense_db"
        ).build()

    @Provides
    fun provideDao(db: AppDatabase) =
        db.transactionDao()
}