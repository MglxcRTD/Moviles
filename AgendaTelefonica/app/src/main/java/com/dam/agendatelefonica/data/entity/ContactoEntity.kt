package com.dam.agendatelefonica.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad que representa un contacto en la base de datos.
 * Contiene los campos mínimos exigidos + foto opcional.
 */
@Entity(tableName = "contactos")
data class ContactoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "nombre")
    val nombre: String,

    @ColumnInfo(name = "apellidos")
    val apellidos: String,

    @ColumnInfo(name = "telefono_movil")
    val telefonoMovil: String,

    @ColumnInfo(name = "telefono_secundario")
    val telefonoSecundario: String = "",

    @ColumnInfo(name = "grupo")
    val grupo: String = "General",

    @ColumnInfo(name = "direccion")
    val direccion: String = "",

    @ColumnInfo(name = "foto_uri")
    val fotoUri: String? = null
)
