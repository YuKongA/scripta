import org.jetbrains.compose.desktop.application.dsl.AotMode

plugins {
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.kotlinMultiplatform)
}

kotlin {
    jvmToolchain(21)
    jvm("desktop")

    sourceSets {
        named("desktopMain").dependencies {
            implementation(projects.sandbox.shared)
            implementation(libs.compose.ui)
        }
    }
}

compose.desktop {
    application {
        mainClass = "top.yukonga.scripta.sandbox.MainKt"
        buildTypes.release.aot {
            mode = AotMode.AppCdsAuto
        }
        jvmArgs +=
            listOf(
                "--enable-native-access=ALL-UNNAMED",
                "-Dskiko.rendering.macos.metalSynchronousLiveResize=true",
                "-Dskiko.rendering.windows.direct3DSynchronousLiveResize=true",
            )
        nativeDistributions {
            packageName = "scripta"
            packageVersion = "1.0.0"
        }
    }
}
