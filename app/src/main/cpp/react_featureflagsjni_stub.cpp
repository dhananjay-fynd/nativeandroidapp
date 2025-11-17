#include <jni.h>

// Stub implementation for libreact_featureflagsjni.so
// This provides JNI method stubs that return false for all feature flags

extern "C" {

// All feature flag methods return false (disabled)
JNIEXPORT jboolean JNICALL
Java_com_facebook_react_internal_featureflags_ReactNativeFeatureFlagsCxxInterop_enableFontScaleChangesUpdatingLayout(JNIEnv* env, jobject obj) {
    return JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_facebook_react_internal_featureflags_ReactNativeFeatureFlagsCxxInterop_enableBridgelessArchitecture(JNIEnv* env, jobject obj) {
    return JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_facebook_react_internal_featureflags_ReactNativeFeatureFlagsCxxInterop_commonTestFlag(JNIEnv* env, jobject obj) {
    return JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_facebook_react_internal_featureflags_ReactNativeFeatureFlagsCxxInterop_useModernRuntimeScheduler(JNIEnv* env, jobject obj) {
    return JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_facebook_react_internal_featureflags_ReactNativeFeatureFlagsCxxInterop_enableMicrotasks(JNIEnv* env, jobject obj) {
    return JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_facebook_react_internal_featureflags_ReactNativeFeatureFlagsCxxInterop_batchRenderingUpdatesInEventLoop(JNIEnv* env, jobject obj) {
    return JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_facebook_react_internal_featureflags_ReactNativeFeatureFlagsCxxInterop_enableSpannableBuildingUnification(JNIEnv* env, jobject obj) {
    return JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_facebook_react_internal_featureflags_ReactNativeFeatureFlagsCxxInterop_enableCustomDrawOrderFabric(JNIEnv* env, jobject obj) {
    return JNI_FALSE;
}

// Add a catch-all for any other methods that might be called
// This won't actually work for specific methods, but shows the pattern
JNIEXPORT void JNICALL
Java_com_facebook_react_internal_featureflags_ReactNativeFeatureFlagsCxxInterop_initHybrid(JNIEnv* env, jobject obj) {
    // Empty initialization
}

JNIEXPORT void JNICALL
Java_com_facebook_react_internal_featureflags_ReactNativeFeatureFlagsCxxInterop_override(JNIEnv* env, jobject obj, jobject provider) {
    // Empty override - do nothing
}

// Add more stubs as needed for any other methods called at runtime
// All feature flags should return false to keep features disabled

}
