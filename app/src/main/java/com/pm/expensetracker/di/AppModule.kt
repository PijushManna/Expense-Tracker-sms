package com.pm.expensetracker.di

import android.content.Context
import com.pm.expensetracker.data.impl.SmsRepoImpl
import com.pm.expensetracker.domain.SmsRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@InstallIn(SingletonComponent::class)
@Module
object AppModule {

    @Provides
    fun provideContext(@ApplicationContext context: Context): Context = context

    @Provides
    fun provideSmsRepo(context: Context): SmsRepo = SmsRepoImpl(context)
}