package com.example.vidgrab

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val urlInput = findViewById<EditText>(R.id.urlInput)
        val btn = findViewById<Button>(R.id.downloadBtn)
        val progress = findViewById<ProgressBar>(R.id.progress)
        val status = findViewById<TextView>(R.id.status)

        btn.setOnClickListener {
            val url = urlInput.text.toString().trim()
            if (url.isEmpty()) {
                status.text = getString(R.string.enter_url)
                return@setOnClickListener
            }

            btn.isEnabled = false
            progress.progress = 0
            status.text = getString(R.string.downloading)

            lifecycleScope.launch {
                try {
                    Downloader.run(this@MainActivity, url) { p ->
                        progress.progress = p.toInt()
                    }
                    status.text = getString(R.string.done)
                } catch (e: Exception) {
                    status.text = getString(R.string.failed) + " " + (e.message ?: "")
                } finally {
                    btn.isEnabled = true
                }
            }
        }
    }
}
