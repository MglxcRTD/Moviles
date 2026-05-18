package com.dam.agendatelefonica.ui.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.dam.agendatelefonica.R
import com.dam.agendatelefonica.data.entity.ContactoEntity

/**
 * Adapter para mostrar la lista de contactos en un RecyclerView.
 * Recibe un listener para manejar clicks y long clicks.
 */
class ContactoAdapter(
    private var listaContactos: List<ContactoEntity>,
    private val onContactoClick: (ContactoEntity) -> Unit,
    private val onContactoLongClick: (ContactoEntity) -> Unit
) : RecyclerView.Adapter<ContactoAdapter.ContactoViewHolder>() {

    /**
     * ViewHolder que contiene las referencias a las vistas de cada item.
     */
    inner class ContactoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgFoto: ImageView = itemView.findViewById(R.id.imgContactoFoto)
        val tvNombre: TextView = itemView.findViewById(R.id.tvContactoNombre)
        val tvTelefono: TextView = itemView.findViewById(R.id.tvContactoTelefono)
        val tvGrupo: TextView = itemView.findViewById(R.id.tvContactoGrupo)
        val tvInicial: TextView = itemView.findViewById(R.id.tvContactoInicial)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contacto, parent, false)
        return ContactoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactoViewHolder, position: Int) {
        val contacto = listaContactos[position]

        // Nombre completo
        holder.tvNombre.text = "${contacto.nombre} ${contacto.apellidos}"
        holder.tvTelefono.text = contacto.telefonoMovil
        holder.tvGrupo.text = contacto.grupo

        // Foto o inicial del nombre
        if (contacto.fotoUri != null) {
            try {
                holder.imgFoto.setImageURI(Uri.parse(contacto.fotoUri))
                holder.imgFoto.visibility = View.VISIBLE
                holder.tvInicial.visibility = View.GONE
            } catch (e: Exception) {
                // Si falla cargar la foto, mostrar la inicial
                mostrarInicial(holder, contacto)
            }
        } else {
            mostrarInicial(holder, contacto)
        }

        // Click normal -> ver detalle
        holder.itemView.setOnClickListener {
            onContactoClick(contacto)
        }

        // Long click -> eliminar
        holder.itemView.setOnLongClickListener {
            onContactoLongClick(contacto)
            true
        }
    }

    /**
     * Muestra la inicial del contacto cuando no tiene foto.
     */
    private fun mostrarInicial(holder: ContactoViewHolder, contacto: ContactoEntity) {
        holder.imgFoto.visibility = View.GONE
        holder.tvInicial.visibility = View.VISIBLE
        holder.tvInicial.text = contacto.nombre.firstOrNull()?.uppercase() ?: "?"

        // Asignar color según el grupo
        val colorRes = when (contacto.grupo) {
            "Familia" -> R.color.grupo_familia
            "Amigos" -> R.color.grupo_amigos
            "Trabajo" -> R.color.grupo_trabajo
            "Estudios" -> R.color.grupo_estudios
            else -> R.color.grupo_general
        }
        holder.tvInicial.setBackgroundResource(R.drawable.bg_circle)
        holder.tvInicial.backgroundTintList =
            holder.itemView.context.getColorStateList(colorRes)
    }

    override fun getItemCount(): Int = listaContactos.size

    /**
     * Actualiza la lista de contactos y refresca el RecyclerView.
     */
    fun actualizarLista(nuevaLista: List<ContactoEntity>) {
        listaContactos = nuevaLista
        notifyDataSetChanged()
    }
}
