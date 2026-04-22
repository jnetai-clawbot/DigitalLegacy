package com.jnetai.digitallegacy.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.jnetai.digitallegacy.BuildConfig
import com.jnetai.digitallegacy.LegacyApp
import com.jnetai.digitallegacy.databinding.ActivityAssetDetailBinding
import com.jnetai.digitallegacy.model.DigitalAsset
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.net.URL

class AssetDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAssetDetailBinding
    private val app get() = application as LegacyApp
    private var asset: DigitalAsset? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAssetDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val assetId = intent.getLongExtra("asset_id", -1)
        lifecycleScope.launch {
            val assets = app.database.dao().getAllAssets()
            asset = assets.find { it.id == assetId }
            asset?.let { showAsset(it) }
        }

        binding.deleteButton.setOnClickListener {
            asset?.let { a ->
                AlertDialog.Builder(this)
                    .setTitle("Delete Asset?")
                    .setMessage("Delete ${a.name}?")
                    .setPositiveButton("Delete") { _, _ ->
                        lifecycleScope.launch { app.database.dao().deleteAsset(a); finish() }
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
        }
    }

    private fun showAsset(a: DigitalAsset) {
        binding.nameText.text = a.name
        binding.categoryText.text = "Category: ${a.category.label}"
        binding.priorityText.text = "Priority: ${a.priority.label}"
        binding.descText.text = a.description.ifEmpty { "No description" }
        binding.accessText.text = if (a.accessInfo.isNotEmpty()) "Access info stored" else "No access info"
        binding.beneficiaryText.text = if (a.beneficiary.isNotEmpty()) "Beneficiary: ${a.beneficiary}" else "No beneficiary assigned"
        binding.notesText.text = a.notes.ifEmpty { "No notes" }
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}