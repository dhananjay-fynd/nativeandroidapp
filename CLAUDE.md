# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Context

This is the **Native Android** component of a hybrid mobile development setup. It's a Kotlin-based Android application using Jetpack Compose that integrates a React Native module (FashionFactory) as an AAR library. For the complete project overview including React Native and iOS components, see the parent directory's CLAUDE.md.

## Commands

### Build & Run

```bash
# Build debug APK (output: app/build/outputs/apk/debug/)
./gradlew assembleDebug

# Build release APK (requires signing config)
./gradlew assembleRelease

# Install and run on connected device/emulator
./gradlew installDebug

# Clean build artifacts
./gradlew clean

# Run with React Native logging
./gradlew installDebug && adb logcat | grep -E "MainActivity|FashionFactoryActivity|ReactNative"

# Build specific ABI (reduces APK size)
./gradlew assembleDebug -PtargetAbi=arm64-v8a
```

### Testing

```bash
# Run unit tests
./gradlew test

# Run instrumented tests (requires device/emulator)
./gradlew connectedAndroidTest

# Run specific test class
./gradlew test --tests "com.example.nativeandroidapp.ExampleUnitTest"

# Generate test coverage report
./gradlew testDebugUnitTestCoverage
```

### Dependency Management

```bash
# Show dependency tree
./gradlew app:dependencies

# Update dependencies
./gradlew dependencyUpdates

# Refresh React Native AAR
# First build in FashionFactory: cd ../FashionFactory && npm run build-aar
# Then copy: cp ../FashionFactory/android/fashionfactorylib/build/outputs/aar/fashionfactorylib-release.aar app/libs/
```

### Gradle Tasks

```bash
# List all available tasks
./gradlew tasks

# Build with info logging
./gradlew assembleDebug --info

# Build with stack trace on error
./gradlew assembleDebug --stacktrace

# Run lint checks
./gradlew lint
```

## Architecture

### Application Structure

The app follows a standard Android architecture with React Native integration:

```
MainActivity (Compose UI)
    ├── Native UI with Material3 theme
    └── Button → launches FashionFactoryActivity

FashionFactoryActivity (ReactActivity)
    ├── Hosts React Native "FashionFactory" component
    └── Error handling with fallback UI

MainApplication (ReactApplication)
    ├── Initializes React Native infrastructure
    ├── Registers React packages (WebView, Screens, SafeArea)
    └── Manages ReactInstanceManager lifecycle
```

### Alternative React Integration

**SimpleReactActivity** provides direct React instance management without ReactActivity, useful for:
- Bypassing feature flag issues
- Custom lifecycle handling
- Direct bundle loading control

### React Native Integration Mechanism

1. **AAR Library**: `fashionfactorylib-release.aar` contains the bundled React Native JavaScript and resources
2. **Runtime Dependencies**: React Native Android runtime (0.71.19) and Hermes engine
3. **Native Modules**: Loaded from FashionFactory's node_modules via settings.gradle
4. **Feature Flags**: Custom C++ stub (`react_featureflagsjni_stub.cpp`) disables new architecture features

### Build Configuration Details

#### SDK & Version Management
- **Compile SDK**: 36 (latest Android features)
- **Min SDK**: 28 (Android 9.0+, covers 96.2% of devices)
- **Target SDK**: 36 (latest behavior changes)
- **Gradle**: 8.13 with Kotlin DSL
- **AGP**: 8.13.1
- **Kotlin**: 2.0.21

#### Dependency Resolution
The project resolves React Native dependencies from multiple sources:
1. Local AAR: `app/libs/fashionfactorylib-release.aar`
2. FashionFactory node_modules: `../FashionFactory/node_modules/`
3. Maven Central: Runtime React Native packages

#### Native Library Handling
Packaging options use `pickFirst` strategy for `.so` files to resolve conflicts between:
- React Native core
- Hermes engine
- Native modules
- Architecture-specific builds

## Key Files & Their Purposes

### Core Application Files

- **MainApplication.kt**: React Native host initialization, package registration, SoLoader setup
- **MainActivity.kt**: Compose-based native entry point with navigation to React Native
- **FashionFactoryActivity.kt**: ReactActivity wrapper for hosting React Native views
- **SimpleReactActivity.kt**: Alternative React hosting with manual instance management

### Configuration Files

- **app/build.gradle**: Module-level build config, dependencies, React Native integration
- **build.gradle (root)**: Project-level config, React Native version substitution
- **settings.gradle**: Multi-module configuration, React Native module includes
- **gradle.properties**: Build flags (Hermes enabled, new arch disabled)
- **libs.versions.toml**: Centralized dependency version management

### Native Code

- **react_featureflagsjni_stub.cpp**: C++ JNI stub that disables React Native feature flags
- **CMakeLists.txt**: Native library compilation configuration

## Common Development Scenarios

### Updating React Native Bundle

When React Native code changes:
```bash
# 1. Build new bundle and AAR in FashionFactory
cd ../FashionFactory
npm run bundle-android
npm run build-aar

# 2. Copy AAR to native app (automatic with build-aar task)
# Manual if needed: cp android/fashionfactorylib/build/outputs/aar/fashionfactorylib-release.aar ../nativeandroidapp/app/libs/

# 3. Rebuild Android app
cd ../nativeandroidapp
./gradlew clean assembleDebug
```

### Debugging React Native Integration

For Metro bundler development:
```bash
# 1. Start Metro in FashionFactory
cd ../FashionFactory && npm start

# 2. Enable cleartext traffic (already in manifest)
# 3. Run app with debug logging
cd ../nativeandroidapp
./gradlew installDebug
adb logcat | grep ReactNative
```

### Adding New React Native Packages

1. Install in FashionFactory: `cd ../FashionFactory && npm install <package>`
2. If native module, add to settings.gradle:
   ```gradle
   include ':react-native-<module>'
   project(':react-native-<module>').projectDir = new File(rootProject.projectDir, '../FashionFactory/node_modules/react-native-<module>/android')
   ```
3. Add to MainApplication.kt if needed
4. Rebuild AAR and native app

### Troubleshooting Build Issues

**Native library conflicts:**
Add to app/build.gradle packaging options:
```gradle
packFirst '**/lib<library>.so'
```

**React Native version mismatch:**
Check root build.gradle substitution rule matches FashionFactory's version

**Feature flag errors:**
Ensure react_featureflagsjni native library is building correctly

## Performance Considerations

- **Hermes**: Enabled for improved JavaScript performance
- **ProGuard/R8**: Configured with React Native keep rules
- **ABI Splits**: Supported for smaller APKs per architecture
- **Bundle Loading**: Embedded in AAR for faster startup vs network loading

## Testing React Native Integration

Test the integration points:
1. MainActivity launches successfully
2. Button navigates to FashionFactoryActivity
3. React Native view loads without errors
4. Back navigation works correctly
5. Error handling shows toast on bundle load failure

Monitor with: `adb logcat | grep -E "ReactNative|ReactActivity|SoLoader"`