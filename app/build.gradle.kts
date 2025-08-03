plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.arplacementapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.arplacementapp"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false // Changed from minifyEnabled
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        // Consider using the Compose BOM to manage compiler extension version
        // This version should align with your Kotlin and Compose versions.
        // You can find the compatibility map here:
        // https://developer.android.com/jetpack/androidx/releases/compose-kotlin
        kotlinCompilerExtensionVersion = "1.5.3" // Example: Update to a version compatible with your Kotlin/Compose versions
    }
    packagingOptions {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // It's good practice to use the Compose BOM to manage versions of Compose libraries.
    // Make sure this version is compatible with your Kotlin version.
    val composeBom = platform("androidx.compose:compose-bom:2024.02.01") // Example: Use a recent BOM
    implementation(composeBom)
    androidTestImplementation(composeBom)

    // Core Android dependencies - Consider updating to the latest stable versions
    implementation(libs.androidx.core.ktx.v1120) // Or latest
    implementation(libs.androidx.lifecycle.runtime.ktx.v270) // Or latest
    implementation(libs.androidx.activity.compose.v182) // Or latest

    // Jetpack Compose
    implementation(libs.ui)
    implementation(libs.ui.graphics)
    implementation(libs.ui.tooling.preview)
    implementation(libs.material3)

    // Navigation
    implementation(libs.androidx.navigation.compose) // Or latest

    // Coil for image loading
    implementation(libs.coil.compose) // Or latest

    // ARCore and Sceneform
    // Sceneform is no longer actively maintained by Google.
    // Consider migrating to Google's SceneView for AR Compose applications if possible,
    // or be aware of potential limitations and lack of updates with Sceneform.
    implementation(libs.core) // Or latest
    implementation(libs.sceneform.ux)
    implementation(libs.sceneform.core)


    // Testing dependencies
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation(libs.androidx.junit.v115) // Or latest
    androidTestImplementation(libs.androidx.espresso.core.v351) // Or latest
    androidTestImplementation(libs.ui.test.junit4)
    debugImplementation(libs.ui.tooling)
    debugImplementation(libs.ui.test.manifest)
}
