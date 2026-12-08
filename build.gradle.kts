import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    id("cqf.git-version")
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.spotless)
}

spotless {
    val excluded =
        arrayOf(
            "**/generated/**",
            "**/generated-sources/**",
            "**/build/**",
            "**/bin/**",
            "**/.gradle/**",
        )
    kotlin {
        target("**/*.kt")
        targetExclude(*excluded)
        ktfmt("0.56").kotlinlangStyle()
    }
    kotlinGradle {
        target("**/*.gradle.kts")
        targetExclude(*excluded)
        ktfmt("0.56").kotlinlangStyle()
    }
}

repositories {
    mavenCentral()
    maven { url = uri("https://central.sonatype.com/repository/maven-snapshots/") }
}

kotlin {
    compilerOptions { freeCompilerArgs.add("-Xexpect-actual-classes") }
    jvmToolchain(17)
    jvm()

    js {
        useEsModules()
        browser { testTask { enabled = false } }
        nodejs()
        binaries.library()
        generateTypeScriptDefinitions()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser { testTask { enabled = false } }
        nodejs { testTask { enabled = false } }
        binaries.library()
        generateTypeScriptDefinitions()
    }

    sourceSets {
        jvmMain {
            dependencies {
                api(project.dependencies.platform(libs.hapi.fhir.bom))
                api(libs.hapi.fhir.base)
            }
        }

        commonTest { dependencies { implementation(libs.kotlin.test) } }

        jvmTest {
            dependencies {
                implementation(libs.kotlin.test.junit5)
                implementation(libs.junit.jupiter)
                implementation(libs.hapi.fhir.structures.r4)
            }
        }
    }
}

tasks.withType<Test> { useJUnitPlatform() }
