package com.example.nativeandroidapp

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.nativeandroidapp.ui.theme.NativeandroidappTheme
import android.os.Bundle as AndroidBundle
import android.util.Log

class MainActivity : ComponentActivity() {

    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NativeandroidappTheme {
                Scaffold(modifier = Modifier
                    .fillMaxSize()
                ) { innerPadding ->
                    MainContent(
                        modifier = Modifier.padding(innerPadding),
                        onOpenRn = { openFashionFactoryRn() },
                        onOpenRnVersionCheck = { openRNVersionCheck() }
                    )
                }
            }
        }
    }

    private fun openFashionFactoryRn() {
        // WebViewActivity temporarily disabled - testing RNVersionCheck only
        Log.d(TAG, "WebViewActivity disabled for RN 0.82.1 testing")
        // TODO: Re-enable when switching back to RN 0.71.19 modules
        // val intent = Intent(this, WebViewActivity::class.java)
        // startActivity(intent)
    }

    private fun openRNVersionCheck() {
        // Start the RNVersionCheck React Native Activity (RN 0.83.1)
        try {
            val intent = Intent(this, RNVersionCheckActivity::class.java)
            startActivity(intent)
            Log.d(TAG, "RNVersionCheckActivity started successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to start RNVersionCheckActivity", e)
        }
    }
}

@Composable
fun MainContent(
    modifier: Modifier = Modifier,
    onOpenRn: () -> Unit,
    onOpenRnVersionCheck: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Hello Android!")
        Button(onClick = onOpenRn) {
            Text(text = "Open RN 0.71.19 (WebView)")
        }
        Button(onClick = onOpenRnVersionCheck) {
            Text(text = "Open RN 0.83.1 (Latest)")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NativeandroidappTheme {
        MainContent(onOpenRn = {}, onOpenRnVersionCheck = {})
    }
}
