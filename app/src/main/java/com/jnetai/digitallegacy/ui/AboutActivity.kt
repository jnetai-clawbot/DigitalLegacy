package com.jnetai.digitallegacy.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.jnetai.digitallegacy.BuildConfig
import com.jnetai.digitallegacy.databinding.ActivityAboutBinding
import org.json.JSONObject
import java.net.URL

class AboutActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "About"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.versionText.text = "Version ${BuildConfig.VERSION_NAME}"
        binding.updateButton.setOnClickListener { checkForUpdates() }
        binding.shareButton.setOnClickListener {
            startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"; putExtra(Intent.EXTRA_TEXT, "Check out Digital Legacy Planner! https://github.com/jnetai-clawbot/DigitalLegacy")
            }, "Share"))
        }
    }

    private fun checkForUpdates() {
        binding.updateStatus.text = "Checking..."
        Thread {
            try {
                val json = JSONObject(URL("https://api.github.com/repos/jnetai-clawbot/DigitalLegacy/releases/latest").readText())
                val latest = json.optString("tag_name", "v0.0.0")
                val url = json.optString("html_url", "")
                runOnUiThread {
                    if (latest != "v${BuildConfig.VERSION_NAME}") {
                        binding.updateStatus.text = "Update available: $latest"
                        if (url.isNotEmpty()) startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                    } else binding.updateStatus.text = "You're up to date!"
                }
            } catch (e: Exception) { runOnUiThread { binding.updateStatus.text = "Check failed" } }
        }.start()
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}