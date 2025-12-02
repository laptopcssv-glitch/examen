package com.example.nuevo

import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.example.nuevo.ui.theme.NuevoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            NuevoTheme {
                WebViewScreen()
            }
        }
    }
}

@Composable
fun WebViewScreen() {
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->

            WebView(context).apply {

                // 🔥 Habilitar JavaScript
                settings.javaScriptEnabled = true

                // 🔥 Necesario para login y localStorage
                settings.domStorageEnabled = true

                // 🔥 Permitir abrir archivos locales
                settings.allowFileAccess = true
                settings.allowContentAccess = true

                // 🔥 WebViewClient para permitir abrir index3, index4, etc.
                webViewClient = object : WebViewClient() {
                    override fun shouldOverrideUrlLoading(
                        view: WebView?,
                        request: WebResourceRequest?
                    ): Boolean {

                        val url = request?.url.toString()

                        // ✔ Permitir navegación a archivos dentro de /assets/
                        if (url.startsWith("file:///android_asset/")) {
                            return false  // cargar dentro del WebView
                        }

                        // ❌ Bloquear todo lo de afuera (por seguridad)
                        return true
                    }
                }

                // 📌 Cargar pagina principal
                loadUrl("file:///android_asset/index.html")
            }
        }
    )
}
