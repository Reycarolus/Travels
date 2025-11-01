package com.example.travels

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

// El lambda 'onItemClick' se llamará cuando se pulse una imagen,
// pasando el drawable resource ID de la imagen pulsada.
class ImageAdapter(
    private val images: List<Int>,
    private val onItemClick: (Int) -> Unit
) : RecyclerView.Adapter<ImageAdapter.ImageViewHolder>() {

    // Crea la vista para cada ítem.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.activity_item_image, parent, false)
        return ImageViewHolder(view)
    }

    // Vincula los datos (la imagen) a la vista.
    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        val imageResId = images[position]
        holder.imageView.setImageResource(imageResId)

        // Configura el listener de clic para el ítem.
        holder.itemView.setOnClickListener {
            onItemClick(imageResId)
        }
    }

    // Devuelve el número total de ítems.
    override fun getItemCount(): Int = images.size

    // Clase interna para mantener la referencia a la vista del ítem.
    class ImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.imageViewItem)
    }
}
