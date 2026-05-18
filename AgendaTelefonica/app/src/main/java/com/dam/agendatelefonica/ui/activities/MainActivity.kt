package com.dam.agendatelefonica.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.SearchView
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.dam.agendatelefonica.R
import com.dam.agendatelefonica.StoreApplication
import com.dam.agendatelefonica.data.entity.ContactoEntity
import com.dam.agendatelefonica.ui.adapter.ContactoAdapter
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch

/**
 * Activity principal que muestra la lista de contactos.
 * Permite buscar, filtrar por grupo, añadir, editar y eliminar contactos.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ContactoAdapter
    private lateinit var fabAnadir: FloatingActionButton
    private lateinit var spinnerGrupo: Spinner
    private lateinit var searchView: SearchView
    private lateinit var tvVacio: TextView

    // Referencia al DAO a través de la Application
    private val contactoDao by lazy {
        (application as StoreApplication).database.contactoDao()
    }

    // Grupo seleccionado en el filtro
    private var grupoSeleccionado: String = "Todos"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        recyclerView = findViewById(R.id.recyclerContactos)
        fabAnadir = findViewById(R.id.fabAnadir)
        spinnerGrupo = findViewById(R.id.spinnerFiltroGrupo)
        searchView = findViewById(R.id.searchView)
        tvVacio = findViewById(R.id.tvVacio)

        // Configurar RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = ContactoAdapter(
            emptyList(),
            onContactoClick = { contacto ->
                // Abrir detalle del contacto
                val intent = Intent(this, ContactDetailActivity::class.java)
                intent.putExtra("CONTACTO_ID", contacto.id)
                startActivity(intent)
            },
            onContactoLongClick = { contacto ->
                // Mostrar dialogo para eliminar
                mostrarDialogoEliminar(contacto)
            }
        )
        recyclerView.adapter = adapter

        // Botón flotante para añadir contacto
        fabAnadir.setOnClickListener {
            val intent = Intent(this, AddEditContactActivity::class.java)
            startActivity(intent)
        }

        // Configurar búsqueda
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                query?.let { buscarContactos(it) }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()) {
                    cargarContactos()
                } else {
                    buscarContactos(newText)
                }
                return true
            }
        })

        // Configurar filtro por grupo
        configurarSpinnerGrupos()
    }

    override fun onResume() {
        super.onResume()
        // Recargar contactos al volver a la pantalla
        cargarContactos()
        configurarSpinnerGrupos()
    }

    /**
     * Carga los contactos desde la base de datos usando corrutinas.
     * Filtra por grupo si hay uno seleccionado.
     */
    private fun cargarContactos() {
        lifecycleScope.launch {
            val contactos = if (grupoSeleccionado == "Todos") {
                contactoDao.obtenerTodosContactos()
            } else {
                contactoDao.obtenerContactosPorGrupo(grupoSeleccionado)
            }
            adapter.actualizarLista(contactos)
            // Mostrar mensaje si no hay contactos
            tvVacio.visibility = if (contactos.isEmpty()) View.VISIBLE else View.GONE
            recyclerView.visibility = if (contactos.isEmpty()) View.GONE else View.VISIBLE
        }
    }

    /**
     * Busca contactos por nombre o apellido.
     */
    private fun buscarContactos(texto: String) {
        lifecycleScope.launch {
            val contactos = contactoDao.buscarContactos(texto)
            adapter.actualizarLista(contactos)
            tvVacio.visibility = if (contactos.isEmpty()) View.VISIBLE else View.GONE
            recyclerView.visibility = if (contactos.isEmpty()) View.GONE else View.VISIBLE
        }
    }

    /**
     * Configura el Spinner con los grupos disponibles.
     */
    private fun configurarSpinnerGrupos() {
        lifecycleScope.launch {
            val grupos = mutableListOf("Todos")
            grupos.addAll(contactoDao.obtenerGrupos())

            val spinnerAdapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_item,
                grupos
            )
            spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerGrupo.adapter = spinnerAdapter

            spinnerGrupo.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    grupoSeleccionado = grupos[position]
                    cargarContactos()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }
        }
    }

    /**
     * Muestra un diálogo de confirmación para eliminar un contacto.
     */
    private fun mostrarDialogoEliminar(contacto: ContactoEntity) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar contacto")
            .setMessage("¿Estás seguro de que quieres eliminar a ${contacto.nombre} ${contacto.apellidos}?")
            .setPositiveButton("Eliminar") { _, _ ->
                lifecycleScope.launch {
                    contactoDao.eliminarContacto(contacto)
                    cargarContactos()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
