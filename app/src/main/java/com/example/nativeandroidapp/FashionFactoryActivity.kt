package com.example.nativeandroidapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nativeandroidapp.ui.theme.NativeandroidappTheme
import com.facebook.react.ReactActivity
import com.facebook.react.ReactActivityDelegate

class FashionFactoryActivity : ReactActivity() {

    private val TAG = "FashionFactoryActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        try {
            super.onCreate(savedInstanceState)
            Log.d(TAG, "ReactActivity onCreate successful")
        } catch (e: Exception) {
            Log.e(TAG, "Error in ReactActivity onCreate", e)

            // Fallback to show a simple UI if React Native fails
            finish()
            runOnUiThread {
                Toast.makeText(this, "React Native module not available. Please check console for errors.", Toast.LENGTH_LONG).show()
            }
        }
    }

    /**
     * Returns the name of the main component registered from JavaScript.
     * This is used to schedule rendering of the component.
     */
    override fun getMainComponentName(): String = "FashionFactory"

    /**
     * Returns the instance of the [ReactActivityDelegate]. Using default implementation
     * for React Native 0.71.19 which doesn't have feature flags issues
     */
    override fun createReactActivityDelegate(): ReactActivityDelegate {
        return ReactActivityDelegate(this, mainComponentName)
    }
}