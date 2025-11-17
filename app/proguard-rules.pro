# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# React Native ProGuard Rules

# Keep React Native classes
-keep class com.facebook.react.** { *; }
-keep class com.facebook.hermes.** { *; }
-keep class com.facebook.flipper.** { *; }

# Keep JS Runtime classes
-keep class com.facebook.jni.** { *; }

# Keep Native Modules
-keep class com.fashionfactory.** { *; }

# Keep JS Bundle
-keep class androidx.core.** { *; }

# Keep methods used by React Native
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}

# Keep Hermes JS Engine
-keep class com.facebook.hermes.** { *; }
-dontwarn com.facebook.hermes.**

# Keep React Native annotations
-keepattributes *Annotation*
-keepattributes Exceptions
-keepattributes InnerClasses
-keepattributes Signature
-keepattributes SourceFile,LineNumberTable

# Keep JSI (JavaScript Interface)
-keep class com.facebook.react.bridge.JSBundleLoader { *; }
-keep class com.facebook.react.bridge.CatalystInstance { *; }
-keep class com.facebook.react.bridge.NativeModule { *; }
-keep class com.facebook.react.bridge.ReactApplicationContext { *; }
-keep class com.facebook.react.bridge.ReactContext { *; }
-keep class com.facebook.react.bridge.ReactContextBaseJavaModule { *; }

# Keep React Native UI components
-keep class com.facebook.react.uimanager.** { *; }
-keep class com.facebook.react.views.** { *; }

# Keep FashionFactory specific classes if any
-keep class com.fashionfactory.** { *; }

# Keep third-party React Native modules
-keep class com.swmansion.gesturehandler.** { *; }
-keep class com.swmansion.reanimated.** { *; }
-keep class com.th3rdwave.safeareacontext.** { *; }
-keep class com.reactnativecommunity.asyncstorage.** { *; }

# Keep React Native Screens
-keep class com.swmansion.rnscreens.** { *; }

# Additional rules for React Native modules
-dontwarn com.swmansion.**
-dontwarn com.th3rdwave.**
-dontwarn com.reactnativecommunity.**