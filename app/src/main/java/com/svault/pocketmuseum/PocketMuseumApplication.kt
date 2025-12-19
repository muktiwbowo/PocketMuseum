package com.svault.pocketmuseum

import android.app.Application
import com.svault.pocketmuseum.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class PocketMuseumApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@PocketMuseumApplication)
            modules(appModule)
        }
    }
}
