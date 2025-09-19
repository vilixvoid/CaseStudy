package com.mayhestagilangm.testkerja.casestudy

import android.app.Application
import com.mayhestagilangm.testkerja.casestudy.di.networkModule
import com.mayhestagilangm.testkerja.casestudy.di.repositoryModule
import com.mayhestagilangm.testkerja.casestudy.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            modules(listOf(networkModule, repositoryModule, viewModelModule))
        }
    }
}
