package com.dam.agendatelefonica.data.dao

import androidx.room.*
import com.dam.agendatelefonica.data.entity.ContactoEntity

/**
 * DAO (Data Access Object) para realizar operaciones CRUD
 * sobre la tabla de contactos.
 * Se usan funciones suspend para ejecutarlas en corrutinas.
 */
@Dao
interface ContactoDao {

    // INSERT - Insertar un nuevo contacto
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarContacto(contacto: ContactoEntity)

    // SELECT - Obtener todos los contactos ordenados por nombre
    @Query("SELECT * FROM contactos ORDER BY nombre ASC")
    suspend fun obtenerTodosContactos(): List<ContactoEntity>

    // SELECT por ID - Obtener un contacto concreto
    @Query("SELECT * FROM contactos WHERE id = :id")
    suspend fun obtenerContactoPorId(id: Int): ContactoEntity?

    // UPDATE - Actualizar un contacto existente
    @Update
    suspend fun actualizarContacto(contacto: ContactoEntity)

    // DELETE - Eliminar un contacto
    @Delete
    suspend fun eliminarContacto(contacto: ContactoEntity)

    // FILTRAR - Obtener contactos de un grupo específico
    @Query("SELECT * FROM contactos WHERE grupo = :grupo ORDER BY nombre ASC")
    suspend fun obtenerContactosPorGrupo(grupo: String): List<ContactoEntity>

    // Obtener todos los grupos distintos que existen
    @Query("SELECT DISTINCT grupo FROM contactos ORDER BY grupo ASC")
    suspend fun obtenerGrupos(): List<String>

    // BUSCAR - Buscar contactos por nombre o apellidos
    @Query("SELECT * FROM contactos WHERE nombre LIKE '%' || :texto || '%' OR apellidos LIKE '%' || :texto || '%' ORDER BY nombre ASC")
    suspend fun buscarContactos(texto: String): List<ContactoEntity>
}
