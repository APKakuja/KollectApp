package com.iticbcn.kollect.collection

import android.content.Intent
import android.os.Bundle
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.iticbcn.kollect.activities.ObjectActivity
import com.iticbcn.kollect.R
import com.iticbcn.kollect.data.objectConditions
import com.iticbcn.kollect.objectscreen.ObjectAdapter
import com.iticbcn.kollect.objectscreen.ObjectViewModel

class CollectionDetailFragment : Fragment(R.layout.fragment_collection_detail) {
    private var collectionId = ""
    private var objectAdapter: ObjectAdapter? = null
    private lateinit var objectViewModel: ObjectViewModel
    private var guideDismissed = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        objectViewModel = ViewModelProvider(this)[ObjectViewModel::class.java]
        collectionId = requireArguments()
            .getString("collectionId")
            .orEmpty()
        val recyclerView = view.findViewById<RecyclerView>(R.id.objectsRecyclerView)
        objectAdapter = ObjectAdapter(mutableListOf()) { objectItem ->
            Toast.makeText(requireContext(), "Obrint ${objectItem.name}", Toast.LENGTH_SHORT).show()
            startActivity(Intent(requireContext(), ObjectActivity::class.java).apply {
                putExtra(ObjectActivity.EXTRA_OBJECT_ID, objectItem.id)
                putExtra(ObjectActivity.EXTRA_COLLECTION_ID, collectionId)
            })
        }
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = objectAdapter

        objectViewModel.objects.observe(viewLifecycleOwner) { items ->
            objectAdapter?.update(items)
            view.findViewById<TextView>(R.id.objectFilterEmptyMessage).visibility =
                if (items.isEmpty() && objectViewModel.hasObjectsForCollection(collectionId)) {
                    View.VISIBLE
                } else {
                    View.GONE
                }
        }
        objectViewModel.showCollection(collectionId)

        val searchInput = view.findViewById<TextInputEditText>(R.id.objectSearchInput)
        searchInput.setText(objectViewModel.searchQuery)
        searchInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                objectViewModel.setSearchQuery(s?.toString().orEmpty())
            }
            override fun afterTextChanged(s: android.text.Editable?) = Unit
        })

        val filterButton = view.findViewById<MaterialButton>(R.id.filterButton)
        updateFilterButton(filterButton)
        filterButton.setOnClickListener {
            val choices = listOf(getString(R.string.filter_all_conditions)) + objectConditions
            val selectedIndex = objectViewModel.conditionFilter
                ?.let { condition -> choices.indexOfFirst { it.equals(condition, ignoreCase = true) } }
                ?.takeIf { it >= 0 } ?: 0
            AlertDialog.Builder(requireContext())
                .setTitle(R.string.filter_condition_title)
                .setSingleChoiceItems(choices.toTypedArray(), selectedIndex) { dialog, which ->
                    objectViewModel.setConditionFilter(choices[which].takeIf { which > 0 })
                    updateFilterButton(filterButton)
                    dialog.dismiss()
                }
                .setNegativeButton(R.string.cancel, null)
                .show()
        }

        view.findViewById<View>(R.id.addObjectCard).setOnClickListener {
            Toast.makeText(requireContext(), "Afegir objecte", Toast.LENGTH_SHORT).show()
            startActivity(Intent(requireContext(), ObjectActivity::class.java).apply {
                putExtra(ObjectActivity.EXTRA_CREATE, true)
                putExtra(ObjectActivity.EXTRA_COLLECTION_ID, collectionId)
            })
        }

        view.findViewById<View>(R.id.closeEmptyCollectionGuide).setOnClickListener {
            guideDismissed = true
            view.findViewById<View>(R.id.emptyCollectionGuide).visibility = View.GONE
        }

        updateEmptyGuide(view)
    }

    override fun onResume() {
        super.onResume()
        objectViewModel.refresh()
        view?.let(::updateEmptyGuide)
    }

    private fun updateFilterButton(button: MaterialButton) {
        val condition = objectViewModel.conditionFilter
        button.text = if (condition == null) {
            getString(R.string.filter)
        } else {
            getString(R.string.filter_active_condition, condition)
        }
    }

    private fun updateEmptyGuide(root: View) {
        val hasObjects = objectViewModel.hasObjectsForCollection(collectionId)
        val guide = root.findViewById<View>(R.id.emptyCollectionGuide)
        guide.visibility = if (!hasObjects && !guideDismissed) View.VISIBLE else View.GONE
    }
}
