package com.example.bastoninteligente.data.local.room

import android.content.Context

/**
 * Contenedor de App para inyecciones de dependencias
 */
interface AppContainer {
    val usuariosRepository: UsuariosRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val usuariosRepository: UsuariosRepository by lazy {
        OfflineUsuariosRepository(BastonInteligenteDatabase.getDatabase(context).usuarioDao())
    }
}
