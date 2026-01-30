package com.carlos.actividadfisicasensores.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.carlos.actividadfisicasensores.R
import com.carlos.actividadfisicasensores.model.ActivitySession
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Gestiona la visualización de sesiones de actividad física en un RecyclerView.
 */
class ActivitySessionAdapter (
    private val items: MutableList<ActivitySession> = mutableListOf()
) : RecyclerView.Adapter<ActivitySessionAdapter.VH>() {

    // Formateador local para evitar que cada fila cree una instancia nueva de DateFormat
    private val dateFormatter = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        val tvDuracion: TextView = itemView.findViewById(R.id.tvDuracion)
        val tvFecha: TextView = itemView.findViewById(R.id.tvFecha)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {

        // El contexto se extrae del parent (RecyclerView) para asegurar que el inflado
        // respete el tema y estilo de la Activity actual.
        val view = LayoutInflater
            .from(parent.context)
            .inflate(
                R.layout.item_activity,
                parent,
                false
            )
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {

        val item = items[position]

        holder.tvNombre.text = item.nombreActividad
        // Formateo manual: se añade sufijo 'min' directamente.
        holder.tvDuracion.text = "${item.duracionMin} min"
        // Transformamos el objeto Date en algo legible para el usuario final
        holder.tvFecha.text = dateFormatter.format(item.fechaRegistro)

    }

    override fun getItemCount(): Int = items.size

    /**
     * Actualiza el contenido del adaptador.
     * Actualmente realiza un reemplazo total.
     */
    fun submitList(newItems: List<ActivitySession>){
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

}