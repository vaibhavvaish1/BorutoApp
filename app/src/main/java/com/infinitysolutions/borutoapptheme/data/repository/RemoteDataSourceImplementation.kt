package com.infinitysolutions.borutoapptheme.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.infinitysolutions.borutoapptheme.data.local.BorutoDatabase
import com.infinitysolutions.borutoapptheme.data.paging.HeroRemoteMediator
import com.infinitysolutions.borutoapptheme.data.remote.BorutoApi
import com.infinitysolutions.borutoapptheme.domain.modal.Hero
import com.infinitysolutions.borutoapptheme.domain.repository.RemoteDataSource
import com.infinitysolutions.borutoapptheme.util.Constants.ITEMS_PER_PAGE
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalPagingApi::class)
class RemoteDataSourceImplementation (
    private val borutoApi: BorutoApi,
    private val borutoDatabase: BorutoDatabase
) : RemoteDataSource {
    private val heroDao = borutoDatabase.heroDao()
    private val heroRemoteKeysDao = borutoDatabase.heroRemoteKeysDao()

    override fun getAllHeroes(): Flow<PagingData<Hero>> {
        val pagingSourceFactory = { heroDao.getAllHeroes() }
        return Pager(
            config = PagingConfig(pageSize = ITEMS_PER_PAGE),
            remoteMediator = HeroRemoteMediator(borutoApi, borutoDatabase),
            pagingSourceFactory = pagingSourceFactory
        ).flow
    }

    override fun searchHeroes(query: String): Flow<PagingData<Hero>> {
        TODO("Not yet implemented")
    }
}