package com.example.bastoninteligente.data.local.room

import android.content.Context

/**
 * Contenedor de App para inyecciones de dependencias
 */
interface RoomAppContainer {
    val usuariosRepository: UsuariosRepository
}

class RoomAppDataContainer(private val context: Context) : RoomAppContainer {
    override val usuariosRepository: UsuariosRepository by lazy {
        OfflineUsuariosRepository(BastonInteligenteDatabase.getDatabase(context).usuarioDao())
    }
}
