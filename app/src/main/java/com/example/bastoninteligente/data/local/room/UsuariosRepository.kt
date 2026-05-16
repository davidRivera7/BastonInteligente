package com.example.bastoninteligente.data.local.room

import kotlinx.coroutines.flow.Flow

interface UsuariosRepository {
    fun obtenerUsuarioStream(usuario: String, contra: String): Flow<Usuario?>
}