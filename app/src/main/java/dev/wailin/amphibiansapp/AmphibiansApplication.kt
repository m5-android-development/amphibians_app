package dev.wailin.amphibiansapp

import android.app.Application
import dev.wailin.amphibiansapp.di.AppContainer
import dev.wailin.amphibiansapp.di.DefaultAppContainer

class AmphibiansApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}