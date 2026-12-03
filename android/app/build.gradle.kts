// La app del navegador de monte. Reusa el motor de guía ya probado
// (:engine, de trabakutik-navegacion, incluido como build compuesto en
// settings.gradle.kts) sin copiarlo. Mapa con MapLibre GL (gratis, sin
// cuenta) sobre tiles topográficos de OpenTopoMap. UI en Jetpack Compose.
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.trabakutik.monte"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.trabakutik.monte"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "0.1-fase1"

        // Clave de MapTiler (Fase 4: estilo topo vectorial + terreno 3D real).
        // Viene de un secreto de GitHub Actions (MAPTILER_KEY), nunca del
        // propio código — si no está puesta, queda vacía y EstiloMapa.kt cae
        // automáticamente a OpenTopoMap, sin que el build falle por su ausencia.
        buildConfigField("String", "MAPTILER_KEY", "\"${System.getenv("MAPTILER_KEY") ?: ""}\"")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    composeOptions {
        // Versión del compilador de Compose compatible con Kotlin 1.9.24
        // (no se sube a Kotlin 2.x por el límite de peticiones a Maven
        // Central ya conocido en este entorno).
        kotlinCompilerExtensionVersion = "1.5.14"
    }
}

dependencies {
    implementation("com.trabakutik.navegacion:engine:1.0")

    implementation(platform("androidx.compose:compose-bom:2024.06.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.0")
    debugImplementation("androidx.compose.ui:ui-tooling")

    implementation("org.maplibre.gl:android-sdk:11.5.2")
}
