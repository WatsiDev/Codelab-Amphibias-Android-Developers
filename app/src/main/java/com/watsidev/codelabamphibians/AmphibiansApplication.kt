package com.watsidev.codelabamphibians

import android.app.Application
import com.watsidev.codelabamphibians.data.AppContainer
import com.watsidev.codelabamphibians.data.DefaultAppContainer

class AmphibiansApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}