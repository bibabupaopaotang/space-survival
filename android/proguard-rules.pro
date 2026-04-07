# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in /sdk/tools/proguard/proguard-android.txt

# Keep LibGDX classes
-keep class com.badlogic.gdx.** { *; }
-keep class com.spacesurvival.** { *; }

# Keep native methods
-keepclasseswithmembernames class * {
    native <methods>;
}
