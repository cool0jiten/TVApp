package com.app.radiotv.di

import com.app.radiotv.remote.repo.ApiRepository
import com.app.radiotv.remote.repo.ApiRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import javax.inject.Singleton
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class AppBindingModule {
    @Singleton
    @Binds
    abstract fun bindUserRepository(impl: ApiRepositoryImpl): ApiRepository
}
