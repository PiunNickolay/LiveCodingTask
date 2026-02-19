package ru.nickolay.core

interface UserRepository {
    fun getUsers():List<User>
}