package com.jnetai.digitallegacy.ui

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.jnetai.digitallegacy.LegacyApp
import com.jnetai.digitallegacy.R
import com.jnetai.digitallegacy.databinding.ActivityMainBinding
import com.jnetai.digitallegacy.model.DigitalAsset
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val app get() = application as LegacyApp

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Digital Legacy Planner"

        val adapter = AssetAdapter { asset -> showAssetDetail(asset) }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        lifecycleScope.launch {
            val assets = app.database.dao().getAllAssets()
            adapter.items = assets
            adapter.notifyDataSetChanged()
            binding.emptyView.visibility = if (assets.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }

        binding.fab.setOnClickListener {
            startActivity(Intent(this, AddAssetActivity::class.java))
        }
    }

    private fun showAssetDetail(asset: DigitalAsset) {
        startActivity(Intent(this, AssetDetailActivity::class.java).putExtra("asset_id", asset.id))
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_beneficiaries -> { startActivity(Intent(this, BeneficiariesActivity::class.java)); true }
            R.id.action_instructions -> { startActivity(Intent(this, InstructionsActivity::class.java)); true }
            R.id.action_about -> { startActivity(Intent(this, AboutActivity::class.java)); true }
            else -> super.onOptionsItemSelected(item)
        }
    }
}