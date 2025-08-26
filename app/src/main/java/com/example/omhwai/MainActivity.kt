package com.example.omhwai

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val webView = findViewById<WebView>(R.id.webview)
        webView.webViewClient = WebViewClient()

        // Enable JavaScript (optional, but often needed for modern pages)
        val settings = webView.settings
        settings.javaScriptEnabled = true

        // Load local file from assets folder
        webView.loadUrl("file:///Assests/index.html")  // ← fixed path
    }
}