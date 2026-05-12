# Add project specific ProGuard rules here.

# Keep Room entities
-keep class com.expensetracker.model.** { *; }
-keep class com.expensetracker.database.** { *; }

# Keep Firebase classes
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }

# MPAndroidChart
-keep class com.github.mikephil.charting.** { *; }

# Keep ViewModel
-keep class com.expensetracker.viewmodel.** { *; }

# Kotlin coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
