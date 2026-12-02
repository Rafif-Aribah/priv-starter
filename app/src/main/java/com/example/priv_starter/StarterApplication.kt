package com.example.priv_starter

import android.app.Application
import com.example.priv_starter.core.networkModule
import com.example.priv_starter.data.dataModule
import com.example.priv_starter.feature.detail.detailModule
import com.example.priv_starter.feature.home.homeModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class StarterApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@StarterApplication)
            modules(networkModule, dataModule, homeModule, detailModule)
        }
    }
}