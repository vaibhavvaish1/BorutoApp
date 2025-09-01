package com.infinitysolutions.borutoapptheme.di

import com.infinitysolutions.borutoapptheme.data.local.BorutoDatabase
import com.infinitysolutions.borutoapptheme.data.remote.BorutoApi
import com.infinitysolutions.borutoapptheme.data.repository.RemoteDataSourceImplementation
import com.infinitysolutions.borutoapptheme.domain.repository.RemoteDataSource
import com.infinitysolutions.borutoapptheme.util.Constants.BASE_URL
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@ExperimentalSerializationApi
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun providesHttpClient(): OkHttpClient{
        return OkHttpClient.Builder()
            .readTimeout(15, TimeUnit.MINUTES)
            .connectTimeout(15, TimeUnit.MINUTES)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofitInstance(okHttpClient: OkHttpClient): Retrofit{
        val contentType = "application/json".toMediaType()
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(Json.asConverterFactory(contentType))
            .build()
    }

    @Provides
    @Singleton
    fun providesBorutoApi(retrofit: Retrofit): BorutoApi {
       return  retrofit.create(BorutoApi::class.java)
    }

    @Provides
    @Singleton
    fun providesRemoteDataSource(borutoApi: BorutoApi, borutoDatabase: BorutoDatabase): RemoteDataSource {
        return RemoteDataSourceImplementation(borutoApi, borutoDatabase)
    }
}