package com.infinitysolutions.borutoapptheme.domain.repository

import androidx.paging.PagingData
import com.infinitysolutions.borutoapptheme.domain.modal.Hero
import kotlinx.coroutines.flow.Flow

interface RemoteDataSource {
    fun getAllHeroes(): Flow<PagingData<Hero>>
    fun searchHeroes(query: String): Flow<PagingData<Hero>>
}