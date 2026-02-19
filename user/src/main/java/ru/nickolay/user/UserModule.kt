package ru.nickolay.user

import dagger.Binds
import dagger.Module
import ru.nickolay.core.UserRepository
import javax.inject.Singleton

@Module
interface UserModule {
    @Binds
    @Singleton
    fun bindUserRepository(impl: UserRepositoryImpl): UserRepository
}