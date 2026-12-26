plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose")
    id("maven-publish")
}

/**
 * MoYun UIKit：从工具箱里抽出来的那套界面（卡片 / 胶囊 / 弹层 / 倾斜机身图 / 进场动效）。
 *
 * 做成独立 library 模块的原因：
 * 1. 别的应用直接一行依赖就能用同一套视觉，不用把工具箱整个搬过去；
 * 2. 版式口径（16dp 页边、18dp 卡片圆角、260ms 进场）只在这里改一次；
 * 3. 不依赖工具箱任何业务代码，组件只认调用方传进来的数据。
 */
android {
    namespace = "io.github.moyun.uikit"
    compileSdk {
        version = release(38)
    }

    defaultConfig {
        minSdk = 26
        consumerProguardFiles("consumer-rules.pro")
    }

    buildFeatures { compose = true }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2026.12.00"))
    api("androidx.compose.ui:ui")
    api("androidx.compose.foundation:foundation")
    api("androidx.compose.runtime:runtime")
    api("io.github.suqi8.coui.kmp:coui-ui:2.1.0")
    // 不依赖 material3：开关、文本、卡片都用 COUI 自带的实现，宿主不会再被 Material 主题牵制
}

publishing {
    publications {
        register<MavenPublication>("release") {
            groupId = "io.github.moyun"
            artifactId = "uikit"
            version = "0.1.0"
            afterEvaluate { from(components["release"]) }
        }
    }
}
