package com.example.bastoninteligente

import android.app.Application
import com.example.bastoninteligente.data.local.datastore.DataStoreManager
import com.example.bastoninteligente.data.local.mqtt.MqttManager
import com.example.bastoninteligente.data.local.room.RoomAppContainer
import com.example.bastoninteligente.data.local.room.RoomAppDataContainer
import com.example.bastoninteligente.data.network.RetrofitAppContainer
import com.example.bastoninteligente.data.network.RetrofitDefaultAppContainer

class BastonInteligenteApplication : Application() {

    /**
     * Instancia de AppContainer utilizada por el resto de las clases para obtener dependencias
     */
    lateinit var roomContenedor: RoomAppContainer

    val dataStoreManager: DataStoreManager by lazy { DataStoreManager(this) }

    val retrofitContenedor: RetrofitAppContainer by lazy { RetrofitDefaultAppContainer() }

    val mqttManager: MqttManager by lazy { MqttManager() }

    override fun onCreate() {
        super.onCreate()
        roomContenedor = RoomAppDataContainer(this)
    }

}