package com.example.bastoninteligente.data.local.room

import androidx.room.Dao
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UsuarioDao {
    @Query("SELECT * FROM usuarios WHERE usuario = :usuario AND contra = :contra LIMIT 1")
    fun obtenerUsuario(usuario: String, contra: String): Flow<Usuario>
}