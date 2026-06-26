import com.arkivanov.gradle.setupMultiplatform
import com.arkivanov.gradle.setupSourceSets

plugins {
    id("kotlin-multiplatform")
    id("com.android.library")
    id("com.arkivanov.gradle.setup")
}

setupMultiplatform()

android {
    namespace = "com.arkivanov.mvikotlin.transform"
}

kotlin {
    setupSourceSets {
        common.main.dependencies {
            implementation(project(":mvikotlin"))
        }

        common.test.dependencies {
            implementation(project(":mvikotlin-test-internal"))
        }
    }
}
