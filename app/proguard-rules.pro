# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# ================================================================================================
# General Android & Kotlin Rules
# ================================================================================================

# Keep line numbers and source file names for better crash reports
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Keep annotations
-keepattributes *Annotation*

# Keep generic signature for reflection
-keepattributes Signature

# Keep exception related attributes
-keepattributes Exceptions

# ================================================================================================
# Kotlin Specific Rules
# ================================================================================================

# Kotlin metadata
-keep class kotlin.Metadata { *; }

# Kotlin coroutines
-keepclassmembernames class kotlinx.** {
    volatile <fields>;
}

# Kotlin serialization (if used in future)
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt

# ================================================================================================
# Jetpack Compose Rules
# ================================================================================================

# Keep Compose runtime classes
-keep class androidx.compose.runtime.** { *; }
-keep class androidx.compose.ui.** { *; }

# Keep Composable functions
-keep @androidx.compose.runtime.Composable class * { *; }
-keep @androidx.compose.runtime.Composable interface * { *; }

# Navigation Compose
-keep class androidx.navigation.** { *; }

# ================================================================================================
# Android Architecture Components
# ================================================================================================

# ViewModel
-keep class androidx.lifecycle.** { *; }
-keep class * extends androidx.lifecycle.ViewModel {
    <init>();
}
-keep class * extends androidx.lifecycle.AndroidViewModel {
    <init>(android.app.Application);
}

# ================================================================================================
# Koin Dependency Injection
# ================================================================================================

-keep class org.koin.** { *; }
-keep class org.koin.core.** { *; }
-keep class org.koin.android.** { *; }

# Keep Koin modules
-keep class * extends org.koin.core.module.Module { *; }

# ================================================================================================
# Data Classes & Models
# ================================================================================================

# Keep data classes (important for serialization and reflection)
-keep class com.tikkie.data.model.** { *; }
-keepclassmembers class com.tikkie.data.model.** { *; }

# Keep Parcelable implementations
-keep class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

# ================================================================================================
# R8 Optimizations
# ================================================================================================

# Enable aggressive optimization
-optimizationpasses 5
-allowaccessmodification
-dontpreverify

# Remove logging in release builds
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
    public static *** i(...);
    public static *** w(...);
    public static *** e(...);
}

# ================================================================================================
# WebView (if used in future)
# ================================================================================================

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# ================================================================================================
# Enum Classes
# ================================================================================================

-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# ================================================================================================
# Debugging (Comment out for production builds)
# ================================================================================================

# Uncomment to see what R8 is doing
#-printconfiguration r8-config.txt
#-printusage r8-usage.txt
#-printmapping r8-mapping.txt

