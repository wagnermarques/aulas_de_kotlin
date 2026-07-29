plugins {
    // Plugin do Kotlin para a JVM
    kotlin("jvm") version "2.2.0"
    // Plugin "application" gera a tarefa ./gradlew run e empacota o app
    application
}

repositories {
    // Onde o Gradle baixa as dependências (biblioteca padrão do Kotlin etc.)
    mavenCentral()
}

// Alinha o alvo de bytecode do Kotlin e do Java em 21 (o JDK instalado é o 25,
// mas geramos bytecode 21 para compatibilidade). Assim evitamos baixar outro JDK.
java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
    }
}

application {
    // Classe que contém a função main(). Em Kotlin, o arquivo Main.kt
    // vira a classe "MainKt" no pacote biblioteca.
    mainClass.set("biblioteca.MainKt")
}
