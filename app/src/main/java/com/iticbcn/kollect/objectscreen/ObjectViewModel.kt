package com.iticbcn.kollect.objectscreen

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.iticbcn.kollect.data.ObjectItem
import com.iticbcn.kollect.data.ObjectRepository

/**
 * Coordinates object changes and the collection list's search and condition filters.
 * The repository owns the data; this ViewModel exposes only the currently visible list.
 */
class ObjectViewModel : ViewModel() {
    private val _objects = MutableLiveData<List<ObjectItem>>()
    val objects: LiveData<List<ObjectItem>> = _objects

    var searchQuery: String = ""
        private set
    var conditionFilter: String? = null
        private set
    private var collectionId: String? = null

    fun showCollection(id: String) {
        collectionId = id
        refresh()
    }

    fun setSearchQuery(query: String) {
        searchQuery = query
        refresh()
    }

    fun setConditionFilter(condition: String?) {
        conditionFilter = condition
        refresh()
    }

    fun refresh() {
        val id = collectionId ?: return
        val query = searchQuery.trim()
        _objects.value = ObjectRepository.getAll().filter { item ->
            item.collectionId == id &&
                (query.isEmpty() ||
                    item.name.contains(query, ignoreCase = true) ||
                    item.details.contains(query, ignoreCase = true)) &&
                (conditionFilter == null || item.condition.equals(conditionFilter, ignoreCase = true))
        }
    }

    fun findById(id: String): ObjectItem? = ObjectRepository.findById(id)

    fun hasObjectsForCollection(id: String): Boolean =
        ObjectRepository.getAll().any { it.collectionId == id }

    fun add(item: ObjectItem) {
        ObjectRepository.add(item)
        refresh()
    }

    fun update(item: ObjectItem): Boolean {
        val updated = ObjectRepository.update(item)
        refresh()
        return updated
    }

    fun delete(id: String): Boolean {
        val deleted = ObjectRepository.delete(id)
        refresh()
        return deleted
    }

    fun deleteForCollection(id: String) {
        ObjectRepository.deleteForCollection(id)
        refresh()
    }
}
