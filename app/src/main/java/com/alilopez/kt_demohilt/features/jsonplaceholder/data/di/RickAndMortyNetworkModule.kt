package com.alilopez.kt_demohilt.features.jsonplaceholder.data.di

import com.alilopez.kt_demohilt.core.di.JsonPlaceHolderRetrofit
import com.alilopez.kt_demohilt.core.di.RickAndMortyRetrofit
import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.api.JsonPlaceHolderApi
import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.api.RickAndMortyApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton



@Module
@InstallIn(SingletonComponent::class)
object RickAndMortyNetworkModule {
    @Provides
    @Singleton
    fun provideRickAndMortyHolderApi(@RickAndMortyRetrofit retrofit: Retrofit): RickAndMortyApi{
        return retrofit.create(RickAndMortyApi::class.java)
    }
}
