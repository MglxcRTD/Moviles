package com.dam.agendatelefonica.ui.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.dam.agendatelefonica.R
import com.dam.agendatelefonica.StoreApplication
import de.hdodenhof.circleimageview.CircleImageView
import kotlinx.coroutines.launch

/**
 * Activity que muestra los detalles completos de un contacto.
 * Permite editar, eliminar o llamar al contacto.
 */
class ContactDetailActivity : AppCompatActivity() {

    private lateinit var imgFoto: CircleImageView
    private lateinit var tvInicial: TextView
    private lateinit var tvNombre: TextView
    private lateinit var tvGrupo: TextView
    private lateinit var tvTelefonoMovil: TextView
    private lateinit var tvTelefonoSecundario: TextView
    private lateinit var labelTelSecundario: TextView
    private lateinit var tvDireccion: TextView
    private lateinit var labelDireccion: TextView
    private lateinit var btnEditar: Button
    private lateinit var btnEliminar: Button
    private lateinit var btnLlamar: Button

    private val contactoDao by lazy {
        (application as StoreApplication).database.contactoDao()
    }

    private var contactoId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact_detail)

        // Inicializar vistas
        imgFoto = findViewById(R.id.imgDetalleContactoFoto)
        tvInicial = findViewById(R.id.tvDetalleInicial)
        tvNombre = findViewById(R.id.tvDetalleNombre)
        tvGrupo = findViewById(R.id.tvDetalleGrupo)
        tvTelefonoMovil = findViewById(R.id.tvDetalleTelefonoMovil)
        tvTelefonoSecundario = findViewById(R.id.tvDetalleTelefonoSecundario)
        labelTelSecundario = findViewById(R.id.labelTelSecundario)
        tvDireccion = findViewById(R.id.tvDetalleDireccion)
        labelDireccion = findViewById(R.id.labelDireccion)
        btnEditar = findViewById(R.id.btnEditar)
        btnEliminar = findViewById(R.id.btnEliminar)
        btnLlamar = findViewById(R.id.btnLlamar)

        contactoId = intent.getIntExtra("CONTACTO_ID", -1)

        // Botón editar
        btnEditar.setOnClickListener {
            val intent = Intent(this, AddEditContactActivity::class.java)
            intent.putExtra("CONTACTO_ID", contactoId)
            startActivity(intent)
        }

        // Botón eliminar
        btnEliminar.setOnClickListener {
            mostrarDialogoEliminar()
        }

        // Botón llamar
        btnLlamar.setOnClickListener {
            val telefono = tvTelefonoMovil.text.toString()
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$telefono"))
            startActivity(intent)
        }

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onResume() {
        super.onResume()
        cargarContacto()
    }

    /**
     * Carga los datos del contacto y los muestra en la pantalla.
     */
    private fun cargarContacto() {
        lifecycleScope.launch {
            val contacto = contactoDao.obtenerContactoPorId(contactoId)
            if (contacto == null) {
                Toast.makeText(
                    this@ContactDetailActivity,
                    "Contacto no encontrado",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
                return@launch
            }

            tvNombre.text = "${contacto.nombre} ${contacto.apellidos}"
            tvGrupo.text = contacto.grupo
            tvTelefonoMovil.text = contacto.telefonoMovil

            // Teléfono secundario
            if (contacto.telefonoSecundario.isNotEmpty()) {
                tvTelefonoSecundario.text = contacto.telefonoSecundario
                tvTelefonoSecundario.visibility = View.VISIBLE
                labelTelSecundario.visibility = View.VISIBLE
            } else {
                tvTelefonoSecundario.visibility = View.GONE
                labelTelSecundario.visibility = View.GONE
            }

            // Dirección
            if (contacto.direccion.isNotEmpty()) {
                tvDireccion.text = contacto.direccion
                tvDireccion.visibility = View.VISIBLE
                labelDireccion.visibility = View.VISIBLE
            } else {
                tvDireccion.visibility = View.GONE
                labelDireccion.visibility = View.GONE
            }

            // Foto
            if (contacto.fotoUri != null) {
                try {
                    imgFoto.setImageURI(Uri.parse(contacto.fotoUri))
                    imgFoto.visibility = View.VISIBLE
                    tvInicial.visibility = View.GONE
                } catch (e: Exception) {
                    mostrarInicial(contacto.nombre, contacto.grupo)
                }
            } else {
                mostrarInicial(contacto.nombre, contacto.grupo)
            }
        }
    }

    /**
     * Muestra la inicial del contacto cuando no hay foto.
     */
    private fun mostrarInicial(nombre: String, grupo: String) {
        imgFoto.visibility = View.GONE
        tvInicial.visibility = View.VISIBLE
        tvInicial.text = nombre.firstOrNull()?.uppercase() ?: "?"
        val colorRes = when (grupo) {
            "Familia" -> R.color.grupo_familia
            "Amigos" -> R.color.grupo_amigos
            "Trabajo" -> R.color.grupo_trabajo
            "Estudios" -> R.color.grupo_estudios
            else -> R.color.grupo_general
        }
        tvInicial.setBackgroundResource(R.drawable.bg_circle)
        tvInicial.backgroundTintList = getColorStateList(colorRes)
    }

    /**
     * Diálogo de confirmación para eliminar el contacto.
     */
    private fun mostrarDialogoEliminar() {
        AlertDialog.Builder(this)
            .setTitle("Eliminar contacto")
            .setMessage("¿Estás seguro de que quieres eliminar este contacto?")
            .setPositiveButton("Eliminar") { _, _ ->
                lifecycleScope.launch {
                    val contacto = contactoDao.obtenerContactoPorId(contactoId)
                    contacto?.let {
                        contactoDao.eliminarContacto(it)
                        Toast.makeText(
                            this@ContactDetailActivity,
                            "Contacto eliminado",
                            Toast.LENGTH_SHORT
                        ).show()
                        finish()
                    }
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
