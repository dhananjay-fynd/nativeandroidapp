package com.example.nativeandroidapp

import android.app.Application
import com.facebook.react.ReactApplication
import com.facebook.react.ReactNativeHost
import com.facebook.react.ReactPackage
import com.facebook.react.shell.MainReactPackage
import com.facebook.soloader.SoLoader

class MainApplication : Application(), ReactApplication {

    private val mReactNativeHost = object : ReactNativeHost(this) {
        override fun getUseDeveloperSupport(): Boolean = BuildConfig.DEBUG

        override fun getPackages(): List<ReactPackage> {
            // WebViewActivity manages its own packages directly
            // This is just for compatibility if needed elsewhere
            return listOf(MainReactPackage())
        }

        override fun getJSMainModuleName(): String = "index"
    }

    // ReactApplication interface implementation
    // Note: In RN 0.82+, this is a property, not a function
    override val reactNativeHost: ReactNativeHost
        get() = mReactNativeHost

    override fun onCreate() {
        super.onCreate()
        SoLoader.init(this, false)

        // Prewarm temporarily disabled - ReactNativePreloader references old modules
        // TODO: Re-enable when switching back to RN 0.71.19
        // ReactNativePreloader.prewarm(this)
    }
}
