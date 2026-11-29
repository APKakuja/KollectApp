package com.iticbcn.kollect.objectscreen

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.iticbcn.kollect.R

/** Manté les referències de les vistes d'una fila d'objecte. */
class ObjectViewHolder(parent: ViewGroup) : RecyclerView.ViewHolder(
    LayoutInflater.from(parent.context).inflate(R.layout.item_object, parent, false)
) {
    val name: TextView = itemView.findViewById(R.id.objectName)
    val details: TextView = itemView.findViewById(R.id.objectDetails)
}
