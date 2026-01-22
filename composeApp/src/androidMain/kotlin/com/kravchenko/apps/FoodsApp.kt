package com.kravchenko.apps

import android.app.Application
import com.kravchenko.apps.di.initKoin
import org.koin.android.ext.koin.androidContext

class FoodsApp() : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin{
            androidContext(this@FoodsApp)
        }
    }
}