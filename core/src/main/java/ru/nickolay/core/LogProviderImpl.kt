package ru.nickolay.core

import android.util.Log
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LogProviderImpl @Inject constructor() : LogProvider {
    override fun log(message: String) {
        Log.d("PROVIDELOG", message)
    }

}