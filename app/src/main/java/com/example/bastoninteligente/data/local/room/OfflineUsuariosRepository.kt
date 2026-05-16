package com.example.bastoninteligente.data.local.room

import kotlinx.coroutines.flow.Flow

class OfflineUsuariosRepository(private val usuarioDao: UsuarioDao) : UsuariosRepository {
    override fun obtenerUsuarioStream(usuario: String, contra: String): Flow<Usuario?> = usuarioDao.obtenerUsuario(usuario, contra)
}
