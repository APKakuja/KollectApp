package com.iticbcn.kollect.collection

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.iticbcn.kollect.R

/** Manté les referències de les vistes d'una targeta de col·lecció. */
class CollectionViewHolder(parent: ViewGroup) : RecyclerView.ViewHolder(
    LayoutInflater.from(parent.context).inflate(R.layout.item_collection, parent, false)
) {
    val name: TextView = itemView.findViewById(R.id.collectionName)
}
