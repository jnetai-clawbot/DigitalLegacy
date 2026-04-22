package com.jnetai.digitallegacy.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.jnetai.digitallegacy.LegacyApp
import com.jnetai.digitallegacy.databinding.ActivityAddAssetBinding
import com.jnetai.digitallegacy.model.AssetCategory
import com.jnetai.digitallegacy.model.DigitalAsset
import com.jnetai.digitallegacy.model.Priority
import kotlinx.coroutines.launch

class AddAssetActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddAssetBinding
    private val app get() = application as LegacyApp

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddAssetBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Add Digital Asset"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.categorySpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, AssetCategory.values().map { it.label })
        binding.prioritySpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, Priority.values().map { it.label })

        binding.saveButton.setOnClickListener {
            val name = binding.nameEdit.text?.toString()?.trim() ?: ""
            if (name.isBlank()) { Toast.makeText(this, "Name required", Toast.LENGTH_SHORT).show(); return@setOnClickListener }

            val asset = DigitalAsset(
                name = name,
                category = AssetCategory.values()[binding.categorySpinner.selectedItemPosition],
                description = binding.descEdit.text?.toString()?.trim() ?: "",
                accessInfo = binding.accessEdit.text?.toString()?.trim() ?: "",
                beneficiary = binding.beneficiaryEdit.text?.toString()?.trim() ?: "",
                notes = binding.notesEdit.text?.toString()?.trim() ?: "",
                priority = Priority.values()[binding.prioritySpinner.selectedItemPosition]
            )

            lifecycleScope.launch {
                app.database.dao().insertAsset(asset)
                finish()
            }
        }
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}