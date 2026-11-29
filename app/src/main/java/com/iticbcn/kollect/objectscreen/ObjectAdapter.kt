package com.iticbcn.kollect.objectscreen

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.iticbcn.kollect.data.ObjectItem

/**
 * Adapter de la llista vertical d'objectes.
 *
 * @param items Objectes mostrats.
 * @param onObjectClick Acció en seleccionar un objecte.
 */
class ObjectAdapter(
    private var items: MutableList<ObjectItem>,
    private val onObjectClick: (ObjectItem) -> Unit
) : RecyclerView.Adapter<ObjectViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ObjectViewHolder(parent)

    override fun onBindViewHolder(holder: ObjectViewHolder, position: Int) {
        val item = items[position]
        holder.name.text = item.name
        holder.details.text = item.details
        holder.itemView.setOnClickListener { onObjectClick(item) }
    }

    override fun getItemCount() = items.size

    fun update(newItems: List<ObjectItem>) {
        items = newItems.toMutableList()
        notifyDataSetChanged()
    }
}
