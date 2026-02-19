package ru.nickolay.livecodingtask

import dagger.Component
import ru.nickolay.core.CoreModule
import ru.nickolay.user.UserActivity
import ru.nickolay.user.UserModule
import javax.inject.Singleton

@Singleton
@Component(modules = [CoreModule::class, UserModule::class])
interface AppComponent {
    fun inject(activity: UserActivity)
}