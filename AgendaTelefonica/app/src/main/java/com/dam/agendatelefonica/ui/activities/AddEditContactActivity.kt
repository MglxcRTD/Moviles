package com.dam.agendatelefonica.ui.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.lifecycleScope
import com.dam.agendatelefonica.R
import com.dam.agendatelefonica.StoreApplication
import com.dam.agendatelefonica.data.entity.ContactoEntity
import de.hdodenhof.circleimageview.CircleImageView
import kotlinx.coroutines.launch
import java.io.File

/**
 * Activity para añadir un nuevo contacto o editar uno existente.
 * Si recibe un CONTACTO_ID, entra en modo edición.
 */
class AddEditContactActivity : AppCompatActivity() {

    private lateinit var imgFoto: CircleImageView
    private lateinit var btnFoto: Button
    private lateinit var etNombre: EditText
    private lateinit var etApellidos: EditText
    private lateinit var etTelefonoMovil: EditText
    private lateinit var etTelefonoSecundario: EditText
    private lateinit var spinnerGrupo: Spinner
    private lateinit var etDireccion: EditText
    private lateinit var btnGuardar: Button
    private lateinit var tvTitulo: TextView

    private val contactoDao by lazy {
        (application as StoreApplication).database.contactoDao()
    }

    // ID del contacto si estamos editando, -1 si es nuevo
    private var contactoId: Int = -1

    // URI de la foto seleccionada
    private var fotoUri: String? = null

    // URI temporal para la cámara
    private var tempCameraUri: Uri? = null

    // Grupos disponibles
    private val grupos = arrayOf("General", "Familia", "Amigos", "Trabajo", "Estudios")

    /**
     * Launcher para seleccionar imagen de la galería.
     * Copia la imagen al almacenamiento interno para persistirla.
     */
    private val seleccionarImagenLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                // Copiar la imagen al almacenamiento interno de la app
                val copiedUri = copiarImagenInterna(it)
                if (copiedUri != null) {
                    fotoUri = copiedUri.toString()
                    imgFoto.setImageURI(copiedUri)
                }
            }
        }

    /**
     * Launcher para tomar foto con la cámara.
     */
    private val tomarFotoLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { exito: Boolean ->
            if (exito && tempCameraUri != null) {
                fotoUri = tempCameraUri.toString()
                imgFoto.setImageURI(tempCameraUri)
            }
        }

    /**
     * Launcher para pedir permisos.
     */
    private val permisoLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { concedido: Boolean ->
            if (concedido) {
                mostrarOpcionesFoto()
            } else {
                Toast.makeText(this, "Permiso denegado", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_contact)

        // Inicializar vistas
        imgFoto = findViewById(R.id.imgFotoContacto)
        btnFoto = findViewById(R.id.btnSeleccionarFoto)
        etNombre = findViewById(R.id.etNombre)
        etApellidos = findViewById(R.id.etApellidos)
        etTelefonoMovil = findViewById(R.id.etTelefonoMovil)
        etTelefonoSecundario = findViewById(R.id.etTelefonoSecundario)
        spinnerGrupo = findViewById(R.id.spinnerGrupo)
        etDireccion = findViewById(R.id.etDireccion)
        btnGuardar = findViewById(R.id.btnGuardar)
        tvTitulo = findViewById(R.id.tvTituloFormulario)

        // Configurar spinner de grupos
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, grupos)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerGrupo.adapter = spinnerAdapter

        // Comprobar si estamos editando un contacto existente
        contactoId = intent.getIntExtra("CONTACTO_ID", -1)
        if (contactoId != -1) {
            tvTitulo.text = "Editar contacto"
            cargarDatosContacto()
        } else {
            tvTitulo.text = "Nuevo contacto"
        }

        // Botón para seleccionar foto
        btnFoto.setOnClickListener {
            comprobarPermisosYSeleccionarFoto()
        }

        // Botón guardar
        btnGuardar.setOnClickListener {
            guardarContacto()
        }

        // Botón volver en la toolbar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    /**
     * Carga los datos del contacto existente en los campos del formulario.
     */
    private fun cargarDatosContacto() {
        lifecycleScope.launch {
            val contacto = contactoDao.obtenerContactoPorId(contactoId)
            contacto?.let {
                etNombre.setText(it.nombre)
                etApellidos.setText(it.apellidos)
                etTelefonoMovil.setText(it.telefonoMovil)
                etTelefonoSecundario.setText(it.telefonoSecundario)
                etDireccion.setText(it.direccion)
                fotoUri = it.fotoUri

                // Seleccionar el grupo correcto en el spinner
                val posGrupo = grupos.indexOf(it.grupo)
                if (posGrupo >= 0) spinnerGrupo.setSelection(posGrupo)

                // Cargar foto si existe
                if (it.fotoUri != null) {
                    try {
                        imgFoto.setImageURI(Uri.parse(it.fotoUri))
                    } catch (e: Exception) {
                        imgFoto.setImageResource(R.drawable.ic_persona_placeholder)
                    }
                }
            }
        }
    }

    /**
     * Valida los campos y guarda el contacto (inserción o actualización).
     */
    private fun guardarContacto() {
        val nombre = etNombre.text.toString().trim()
        val apellidos = etApellidos.text.toString().trim()
        val telefonoMovil = etTelefonoMovil.text.toString().trim()
        val telefonoSecundario = etTelefonoSecundario.text.toString().trim()
        val grupo = spinnerGrupo.selectedItem.toString()
        val direccion = etDireccion.text.toString().trim()

        // Validaciones básicas
        if (nombre.isEmpty()) {
            etNombre.error = "El nombre es obligatorio"
            etNombre.requestFocus()
            return
        }
        if (apellidos.isEmpty()) {
            etApellidos.error = "Los apellidos son obligatorios"
            etApellidos.requestFocus()
            return
        }
        if (telefonoMovil.isEmpty()) {
            etTelefonoMovil.error = "El teléfono móvil es obligatorio"
            etTelefonoMovil.requestFocus()
            return
        }

        // Crear la entidad
        val contacto = ContactoEntity(
            id = if (contactoId != -1) contactoId else 0,
            nombre = nombre,
            apellidos = apellidos,
            telefonoMovil = telefonoMovil,
            telefonoSecundario = telefonoSecundario,
            grupo = grupo,
            direccion = direccion,
            fotoUri = fotoUri
        )

        // Guardar en la BD usando corrutinas
        lifecycleScope.launch {
            if (contactoId != -1) {
                contactoDao.actualizarContacto(contacto)
                Toast.makeText(
                    this@AddEditContactActivity,
                    "Contacto actualizado",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                contactoDao.insertarContacto(contacto)
                Toast.makeText(
                    this@AddEditContactActivity,
                    "Contacto guardado",
                    Toast.LENGTH_SHORT
                ).show()
            }
            finish() // Volver a la pantalla anterior
        }
    }

    /**
     * Comprueba permisos y abre las opciones de foto.
     */
    private fun comprobarPermisosYSeleccionarFoto() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Android 13+
            if (ContextCompat.checkSelfPermission(
                    this, Manifest.permission.READ_MEDIA_IMAGES
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                mostrarOpcionesFoto()
            } else {
                permisoLauncher.launch(Manifest.permission.READ_MEDIA_IMAGES)
            }
        } else {
            if (ContextCompat.checkSelfPermission(
                    this, Manifest.permission.READ_EXTERNAL_STORAGE
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                mostrarOpcionesFoto()
            } else {
                permisoLauncher.launch(Manifest.permission.READ_EXTERNAL_STORAGE)
            }
        }
    }

    /**
     * Muestra un diálogo para elegir entre cámara o galería.
     */
    private fun mostrarOpcionesFoto() {
        val opciones = arrayOf("Galería", "Cámara")
        android.app.AlertDialog.Builder(this)
            .setTitle("Seleccionar foto")
            .setItems(opciones) { _, which ->
                when (which) {
                    0 -> seleccionarImagenLauncher.launch("image/*")
                    1 -> abrirCamara()
                }
            }
            .show()
    }

    /**
     * Abre la cámara para tomar una foto.
     */
    private fun abrirCamara() {
        val imageDir = File(cacheDir, "images")
        imageDir.mkdirs()
        val imageFile = File(imageDir, "foto_${System.currentTimeMillis()}.jpg")
        tempCameraUri = FileProvider.getUriForFile(
            this,
            "${packageName}.fileprovider",
            imageFile
        )
        tomarFotoLauncher.launch(tempCameraUri)
    }

    /**
     * Copia una imagen al almacenamiento interno para que persista.
     */
    private fun copiarImagenInterna(uri: Uri): Uri? {
        return try {
            val inputStream = contentResolver.openInputStream(uri) ?: return null
            val imageDir = File(filesDir, "contacto_fotos")
            imageDir.mkdirs()
            val destFile = File(imageDir, "foto_${System.currentTimeMillis()}.jpg")
            destFile.outputStream().use { output ->
                inputStream.copyTo(output)
            }
            Uri.fromFile(destFile)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
