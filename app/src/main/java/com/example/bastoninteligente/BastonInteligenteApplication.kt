package com.example.bastoninteligente

import android.app.Application
import com.example.bastoninteligente.data.local.datastore.DataStoreManager
import com.example.bastoninteligente.data.local.room.AppContainer
import com.example.bastoninteligente.data.local.room.AppDataContainer

class BastonInteligenteApplication : Application() {

    /**
     * Instancia de AppContainer utilizada por el resto de las clases para obtener dependencias
     */
    lateinit var contenedor: AppContainer

    val dataStoreManager: DataStoreManager by lazy { DataStoreManager(this) }

    override fun onCreate() {
        super.onCreate()
        contenedor = AppDataContainer(this)
    }

}
