package com.iticbcn.kollect.data

/**
 * Única font de dades dels objectes.
 *
 * Les pantalles utilitzen aquest repositori mitjançant
 * [com.iticbcn.kollect.objectscreen.ObjectViewModel] en comptes de modificar
 * directament una llista d'un Fragment.
 */
object ObjectRepository {
    private val objects = mutableListOf(
        ObjectItem(
            "vintage_card_sample",
            "vintage_cards",
            "Carta especial",
            "Carta vintage de la col·lecció",
            "Molt bo",
            "2005",
            "2026",
            "25"
        )
    )

    fun getAll(): List<ObjectItem> = objects.toList()

    fun findById(id: String): ObjectItem? = objects.find { it.id == id }

    fun add(item: ObjectItem) {
        objects.add(item)
    }

    fun update(item: ObjectItem): Boolean {
        val index = objects.indexOfFirst { it.id == item.id }
        if (index < 0) return false
        objects[index] = item
        return true
    }

    fun delete(id: String): Boolean = objects.removeAll { it.id == id }

    fun deleteForCollection(collectionId: String) {
        objects.removeAll { it.collectionId == collectionId }
    }
}
