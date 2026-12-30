package com.autodock.carhub

import android.content.Intent
import androidx.car.app.CarAppService
import androidx.car.app.Screen
import androidx.car.app.Session
import androidx.car.app.validation.HostValidator

class AutoCarAppService : CarAppService() {

    override fun createHostValidator(): HostValidator {
        // Geliştirme ve test için tüm hostlara izin verir.
        // Play Store yayını öncesinde ALLOW_ALL_HOSTS_VALIDATOR yerine imzalı liste kullanın.
        return HostValidator.ALLOW_ALL_HOSTS_VALIDATOR
    }

    override fun onCreateSession(): Session {
        return object : Session() {
            override fun onCreateScreen(intent: Intent): Screen {
                return MainCarScreen(carContext)
            }
        }
    }
}
