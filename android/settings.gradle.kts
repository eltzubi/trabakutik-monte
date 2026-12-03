pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

// Trae el motor de navegación (geometría, cruces, guía) ya probado en
// trabakutik-navegacion, como submódulo git — sin copiarlo ni reescribirlo.
// Se incluye el android/ entero (no solo engine/) porque engine/build.gradle.kts
// no fija versión para el plugin kotlin("jvm") por sí solo — la hereda del
// build.gradle.kts raíz de ese proyecto (apply false ahí). Gradle solo
// configura, de este build incluido, lo que hace falta para resolver la
// sustitución (:engine), no :app — no hace falta el SDK de Android aquí.
// La resolución de ":engine" aquí no sale a ninguna red: Gradle lo
// construye localmente desde el submódulo.
includeBuild("../vendor/trabakutik-navegacion/android") {
    dependencySubstitution {
        substitute(module("com.trabakutik.navegacion:engine")).using(project(":engine"))
    }
}

rootProject.name = "trabakutik-monte-android"
include(":app")
