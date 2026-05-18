package com.dam.agendatelefonica

import android.app.Application
import com.dam.agendatelefonica.data.database.AppDatabase

/**
 * Clase Application personalizada.
 * Inicializa la base de datos de forma lazy (se crea cuando se necesite).
 */
class StoreApplication : Application() {

    // Base de datos accesible desde toda la app
    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }
}
