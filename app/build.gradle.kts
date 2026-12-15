plugins {
    alias(libs.plugins.android.application) // Android application plugin add karta hai.
    alias(libs.plugins.ksp) // Room ke annotation processing ke liye KSP plugin add karta hai.
}

android {
    namespace = "com.example.kotlinbasics" // App ka namespace define karta hai.

    compileSdk {
        version = release(37) // Android SDK 37 ke against app compile karta hai.
    }

    defaultConfig {
        applicationId = "com.example.kotlinbasics" // App ki unique ID define karta hai.
        minSdk = 24 // Android 7.0 ya us se above devices support karta hai.
        targetSdk = 37 // App ko Android 37 ke behavior ke liye target karta hai.
        versionCode = 1 // App ka internal version number define karta hai.
        versionName = "1.0" // App ka user-visible version name define karta hai.

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner" // Instrumentation tests ke liye runner set karta hai.
    }

    buildTypes {
        release {
            optimization {
                enable = true // Release build mein optimization enable karta hai.
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**") // Optimization ka scope define karta hai.
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11 // Java source compatibility version 11 set karta hai.
        targetCompatibility = JavaVersion.VERSION_11 // Java target compatibility version 11 set karta hai.
    }

    buildFeatures {
        viewBinding = true // XML layouts ke liye ViewBinding enable karta hai.
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx) // Activity ke Kotlin extensions provide karta hai.
    implementation(libs.androidx.appcompat) // Backward-compatible Android UI components provide karta hai.
    implementation(libs.androidx.constraintlayout) // ConstraintLayout provide karta hai.
    implementation(libs.androidx.core.ktx) // Android Core ke Kotlin extensions provide karta hai.
    implementation(libs.material) // Material Design UI components provide karta hai.

    testImplementation(libs.junit) // Unit testing ke liye JUnit provide karta hai.
    androidTestImplementation(libs.androidx.espresso.core) // UI testing ke liye Espresso provide karta hai.
    androidTestImplementation(libs.androidx.junit) // Android instrumentation tests ke liye JUnit provide karta hai.

    implementation(libs.androidx.room.runtime) // Room Database ke core functions provide karta hai.
    ksp(libs.androidx.room.compiler) // Room Entity aur DAO ka generated code create karta hai.
    implementation(libs.mpandroidchart)

}
