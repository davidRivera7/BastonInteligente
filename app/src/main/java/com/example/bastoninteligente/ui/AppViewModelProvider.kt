package com.example.bastoninteligente.ui

import android.app.Application
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.bastoninteligente.BastonInteligenteApplication
import com.example.bastoninteligente.ui.home.InicioSesionViewModel
import com.example.bastoninteligente.ui.item.ClimaViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            InicioSesionViewModel(
                dataStoreManager = bastonInteligenteApplication().dataStoreManager
            )
        }
        initializer {
            ClimaViewModel(
                climaRepository = bastonInteligenteApplication().retrofitContenedor.climaRepository
            )
        }
    }
}

/**
 * Función de extensión para consultar el objeto [Application] y devuelve una instancia de
 * [InventoryApplication]
 */
fun CreationExtras.bastonInteligenteApplication(): BastonInteligenteApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as BastonInteligenteApplication)
