package com.ssu.week14.example141

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.EditText
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var edtUrl: EditText
    lateinit var btnGo: ImageButton
    lateinit var btnPrev: ImageButton
    lateinit var btnNext: ImageButton
    lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        edtUrl = findViewById(R.id.edtUrl)
        btnGo = findViewById(R.id.btnGo)
        btnPrev = findViewById(R.id.btnPrev)
        btnNext = findViewById(R.id.btnNext)
        webView = findViewById(R.id.webView)
        //웹 뷰 설정
        webView.settings.javaScriptEnabled = true
        webView.webViewClient = WebViewClient()
        //이동 버튼
        btnGo.setOnClickListener {
            var url = edtUrl.text.toString().trim()
            if (url.isNotEmpty()) {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    //targetSdk 28부터 HTTP(cleartext)는 막혀 있어 https를 기본으로 붙인다
                    url = "https://$url"
                }
                webView.loadUrl(url)
            }
        }
        //뒤로 가기 버튼
        btnPrev.setOnClickListener {
            if (webView.canGoBack()) {
                webView.goBack()
            }
        }
        //앞으로 가기 버튼
        btnNext.setOnClickListener {
            if (webView.canGoForward()) {
                webView.goForward()
            }
        }
    }
    //실제 기기의 뒤로 가기 버튼 처리
    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
