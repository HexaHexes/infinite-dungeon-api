pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://maven.neoforged.net/releases")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("dev.kikugie.stonecutter") version "0.9.8"
}

stonecutter {
    create(rootProject) {
        // This library targets Minecraft 1.21.1 on NeoForge only.
        version("1.21.1-neoforge", "1.21.1").buildscript = "build.neoforge.gradle"
        vcsVersion = "1.21.1-neoforge"
    }
}

rootProject.name = "infinite_dungeon_api"