package com.example.questfirebase_0247

import android.app.Application
import com.example.questfirebase_0247.repositori.ContainerApp
import com.example.questfirebase_0247.repositori.SiswaContainer

class AplikasiDataSiswa : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = SiswaContainer()
    }
}
