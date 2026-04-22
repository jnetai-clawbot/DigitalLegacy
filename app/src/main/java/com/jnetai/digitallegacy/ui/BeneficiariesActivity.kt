package com.jnetai.digitallegacy.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.jnetai.digitallegacy.LegacyApp
import com.jnetai.digitallegacy.databinding.ActivityBeneficiariesBinding
import com.jnetai.digitallegacy.databinding.ItemBeneficiaryBinding
import com.jnetai.digitallegacy.model.Beneficiary
import kotlinx.coroutines.launch

class BeneficiariesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBeneficiariesBinding
    private val app get() = application as LegacyApp

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBeneficiariesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Beneficiaries"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val adapter = BenAdapter({ b -> deleteBeneficiary(b) })
        binding.beneficiaryRecycler.adapter = adapter

        lifecycleScope.launch {
            adapter.items = app.database.dao().getAllBeneficiaries()
            adapter.notifyDataSetChanged()
        }

        binding.addButton.setOnClickListener { showAddDialog() }
    }

    private fun showAddDialog() {
        val name = binding.nameEdit.text?.toString()?.trim() ?: ""
        val rel = binding.relationshipEdit.text?.toString()?.trim() ?: ""
        val contact = binding.contactEdit.text?.toString()?.trim() ?: ""
        if (name.isBlank()) { Toast.makeText(this, "Name required", Toast.LENGTH_SHORT).show(); return }

        lifecycleScope.launch {
            app.database.dao().insertBeneficiary(Beneficiary(name = name, relationship = rel, contactInfo = contact))
            (binding.beneficiaryRecycler.adapter as BenAdapter).let { a ->
                a.items = app.database.dao().getAllBeneficiaries()
                a.notifyDataSetChanged()
            }
            binding.nameEdit.text?.clear()
            binding.relationshipEdit.text?.clear()
            binding.contactEdit.text?.clear()
        }
    }

    private fun deleteBeneficiary(b: Beneficiary) {
        AlertDialog.Builder(this).setTitle("Delete ${b.name}?").setPositiveButton("Delete") { _, _ ->
            lifecycleScope.launch { app.database.dao().deleteBeneficiary(b); refreshList() }
        }.setNegativeButton("Cancel", null).show()
    }

    private fun refreshList() { lifecycleScope.launch {
        (binding.beneficiaryRecycler.adapter as BenAdapter).let { a ->
            a.items = app.database.dao().getAllBeneficiaries(); a.notifyDataSetChanged()
        }
    }}

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}

class BenAdapter(val onDelete: (Beneficiary) -> Unit) : RecyclerView.Adapter<BenAdapter.VH>() {
    var items: List<Beneficiary> = emptyList()
    inner class VH(val binding: ItemBeneficiaryBinding) : RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(ItemBeneficiaryBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    override fun getItemCount() = items.size
    override fun onBindViewHolder(h: VH, pos: Int) {
        val b = items[pos]
        h.binding.nameText.text = b.name
        h.binding.relationshipText.text = b.relationship
        h.binding.contactText.text = b.contactInfo
        h.binding.root.setOnLongClickListener { onDelete(b); true }
    }
}