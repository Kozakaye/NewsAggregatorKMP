package org.example.project

import android.app.Application
import com.example.feature_home.data.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext


class MainApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        GlobalContext.startKoin {
            androidContext(this@MainApplication)
            modules(appModules)
        }
    }
}