package com.infinitysolutions.borutoapptheme.di

import android.content.Context
import com.infinitysolutions.borutoapptheme.data.repository.DataStoreOperationsImpl
import com.infinitysolutions.borutoapptheme.data.repository.Repository
import com.infinitysolutions.borutoapptheme.domain.repository.DataStoreOperations
import com.infinitysolutions.borutoapptheme.domain.use_cases.UseCases
import com.infinitysolutions.borutoapptheme.domain.use_cases.read_onboarding.ReadOnBoardingUseCase
import com.infinitysolutions.borutoapptheme.domain.use_cases.save_onboarding.SaveOnBoardingUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideDataStoreOperations(@ApplicationContext context: Context) : DataStoreOperations {
        return DataStoreOperationsImpl(context = context)
    }

    @Provides
    @Singleton
    fun providesUseCases(repository: Repository): UseCases{
        return UseCases(
            saveOnBoardingUseCase = SaveOnBoardingUseCase(repository),
            readOnBoardingUseCase = ReadOnBoardingUseCase(repository)
        )
    }
}