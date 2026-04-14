pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "automotive"
include(":app")
include(":shared")

// Core modules - 逐步添加
// include(":core:common")
// include(":core:data")
// include(":core:domain")
// include(":core:ui")

// Feature modules - 逐步添加
// include(":feature:media")
// include(":feature:navigation")
// include(":feature:settings")
