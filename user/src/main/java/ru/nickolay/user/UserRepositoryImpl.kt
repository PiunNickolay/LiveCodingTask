package ru.nickolay.user

import ru.nickolay.core.User
import ru.nickolay.core.UserRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor() : UserRepository {
    override fun getUsers(): List<User> =
        listOf(User("Vasya"), User("Petya"), User("Sasha"))
}