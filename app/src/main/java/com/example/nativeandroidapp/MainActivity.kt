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
                        onOpenRn = { openFashionFactoryRn() }
                    )
                }
            }
        }
    }

    private fun openFashionFactoryRn() {
        // Start the FashionFactory React Native Activity
        try {
            val intent = Intent(this, FashionFactoryActivity::class.java)
            // If you want to pass initial props:
            // val extras = AndroidBundle().apply {
            //     putString("initialScreen", "home")
            // }
            // intent.putExtras(extras)
            startActivity(intent)
            Log.d(TAG, "FashionFactoryActivity started successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to start FashionFactoryActivity", e)
        }
    }
}

@Composable
fun MainContent(modifier: Modifier = Modifier, onOpenRn: () -> Unit) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Hello Android!")
        Button(onClick = onOpenRn) {
            Text(text = "Open RN Fullscreen")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NativeandroidappTheme {
        MainContent(onOpenRn = {})
    }
}
