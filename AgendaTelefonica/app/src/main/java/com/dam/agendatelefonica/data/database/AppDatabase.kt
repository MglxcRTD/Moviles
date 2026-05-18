package com.dam.agendatelefonica.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.dam.agendatelefonica.data.dao.ContactoDao
import com.dam.agendatelefonica.data.entity.ContactoEntity

/**
 * Clase que representa la base de datos Room.
 * Usa el patrón Singleton para tener una sola instancia.
 */
@Database(entities = [ContactoEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // Referencia al DAO de contactos
    abstract fun contactoDao(): ContactoDao

    companion object {
        // Volatile para que sea visible entre hilos
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Obtiene la instancia de la base de datos.
         * Si no existe, la crea de forma sincronizada.
         */
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "agenda_telefonica_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
