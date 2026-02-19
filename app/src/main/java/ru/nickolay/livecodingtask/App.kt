package ru.nickolay.livecodingtask

import android.app.Application
import ru.nickolay.user.UserActivity

class App: Application() {
    lateinit var appComponent: AppComponent

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.create()
    }

    fun inject(activity: UserActivity) {
        appComponent.inject(activity)
    }
}