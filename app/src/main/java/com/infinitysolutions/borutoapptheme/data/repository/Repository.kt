package com.infinitysolutions.borutoapptheme.data.repository


import androidx.paging.PagingData
import com.infinitysolutions.borutoapptheme.domain.modal.Hero
import com.infinitysolutions.borutoapptheme.domain.repository.DataStoreOperations
import com.infinitysolutions.borutoapptheme.domain.repository.RemoteDataSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class Repository @Inject constructor(private val dataStore: DataStoreOperations,
    private val dataSource: RemoteDataSource) {
    suspend fun saveOnBoardingState(completed: Boolean) {
        dataStore.saveOnBoardingState(completed)
    }

    fun readOnBoardingState(): Flow<Boolean> {
        return dataStore.readOnBoardingState()
    }

    fun getAllHeroes(): Flow<PagingData<Hero>> {
        return dataSource.getAllHeroes()
    }
}