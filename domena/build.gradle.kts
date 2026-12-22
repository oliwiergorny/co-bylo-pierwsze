import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.pitest)
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

kotlin {
    compilerOptions { jvmTarget = JvmTarget.JVM_21 }
}

dependencies {
    implementation(libs.kotlinx.serialization.json)
    testImplementation(libs.junit)
}

pitest {
    pitestVersion = "1.25.9"
    targetClasses = setOf("pl.merito.gorny.cobylopierwsze.domena.*")
    // Serializery generuje kompilator, więc nie ma w nich kodu do sprawdzenia mutacjami.
    excludedClasses = setOf("*\$\$serializer")
    outputFormats = setOf("HTML", "XML")
    timestampedReports = false
    mutationThreshold = 80
}
