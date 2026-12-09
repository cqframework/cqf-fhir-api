import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    id("cqf.git-version")
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.spotless)
    alias(libs.plugins.vanniktech.publish)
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

/*
Publishing to Maven Central (https://central.sonatype.org/register/central-portal/):
   - Your account must have privileges to upload org.cqframework artifacts.
   - Put your account info and GPG key in your user's ~/.gradle/gradle.properties (NOT in the repo):
       mavenCentralUsername=foo
       mavenCentralPassword=b@r
       signing.keyId=24875D73
       signing.password=secret
       signing.secretKeyRingFile=/Users/me/.gnupg/secring.gpg
   - Versions ending in '-SNAPSHOT' go to the snapshot repository and are not signed; other versions
     are uploaded to a staging repository, which must then be released manually.
   - Run: ./gradlew publishToMavenCentral
 */
mavenPublishing {
    publishToMavenCentral(true)
    if (!version.toString().endsWith("SNAPSHOT")) {
        signAllPublications()
    }
    coordinates(project.group.toString(), project.name, project.version.toString())
    pom {
        name = project.name
        description = "Common multiplatform API for FHIR used by CQL and clinical-reasoning"
        url = "https://github.com/cqframework/cqf-fhir-api"

        licenses {
            license {
                name = "The Apache License, Version 2.0"
                url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
            }
        }

        developers {
            developer {
                id = "cqframework"
                name = "CQFramework"
                url = "https://github.com/cqframework"
            }
        }

        scm {
            connection = "scm:git:git://github.com/cqframework/cqf-fhir-api.git"
            developerConnection = "scm:git:ssh://github.com:cqframework/cqf-fhir-api.git"
            url = "https://github.com/cqframework/cqf-fhir-api/tree/main"
        }
    }
}
