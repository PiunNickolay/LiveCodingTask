package ru.nickolay.core

import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
interface CoreModule {
    @Binds
    fun bindLogProvider(impl: LogProviderImpl): LogProvider
}