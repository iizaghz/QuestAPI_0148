package com.example.mydatasiswa

import android.app.Application
import com.example.mydatasiswa.repositori.ContainerApp
import com.example.mydatasiswa.repositori.DefaultContainerApp

class AplikasiSiswa : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = DefaultContainerApp()
    }
}
