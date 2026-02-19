package ru.nickolay.user

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.nickolay.core.LogProvider
import ru.nickolay.core.UserRepository
import javax.inject.Inject

class UserActivity : AppCompatActivity() {

    @Inject lateinit var logProvider: LogProvider
    @Inject lateinit var userRepository: UserRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        (application as App).inject(this)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_user)

        userRepository.getUsers().forEach { logProvider.log(it.name) }
    }
}