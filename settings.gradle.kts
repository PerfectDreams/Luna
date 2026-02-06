pluginManagement {
    repositories {
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
        gradlePluginPortal()
    }
}

rootProject.name = "luna"

// ===[ LUNA ]===
include(":bliss")
include(":bliss-standalone")
include(":toast-common")
include(":toast-manager-frontend")
include(":modal-common")
include(":modal-manager-frontend")