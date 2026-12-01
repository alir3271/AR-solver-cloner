pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "AR Solver"

include(":app")
include(":core:common", ":core:database", ":core:security", ":core:storage", ":core:compatibility")
include(":virtualization:api", ":virtualization:managedprofile", ":virtualization:runtime", ":virtualization:process", ":virtualization:packageinstaller", ":virtualization:experimental")
include(":device:profiles", ":device:identifiers", ":device:display", ":device:locale")
include(":google-services:availability", ":google-services:fcm", ":google-services:diagnostics")
