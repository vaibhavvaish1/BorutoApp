package com.infinitysolutions.borutoapptheme.di

import android.content.Context
import androidx.room.Room
import com.infinitysolutions.borutoapptheme.data.local.BorutoDatabase
import com.infinitysolutions.borutoapptheme.util.Constants.BORUTO_DATABASE
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {
    fun provideDatabase(
        @ApplicationContext context: Context,
    ) = Room.databaseBuilder(
        context,
        BorutoDatabase::class.java,
        BORUTO_DATABASE
    ).build()
}