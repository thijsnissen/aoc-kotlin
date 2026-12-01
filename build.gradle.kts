plugins {
    alias(libs.plugins.kotlin)
    alias(libs.plugins.ktfmt)
}

group = "nl.thijsnissen"

version = "0.1.0-SNAPSHOT"

description = "My solutions to the Advent of Code puzzles in Kotlin"

repositories { mavenCentral() }

kotlin {
    jvmToolchain(25)

    compilerOptions {
        freeCompilerArgs.addAll(
            "-Xjsr305=strict",
            "-Werror",
            "-Wextra",
            "-verbose",
            "-Xcontext-sensitive-resolution",
        )
    }
}

testing {
    suites {
        getByName<JvmTestSuite>("test") { useJUnitJupiter(libs.versions.junit.jupiter) }

        withType<JvmTestSuite> {
            targets.all {
                testTask.configure {
                    testLogging { events("passed", "skipped", "failed") }
                    jvmArgs = listOf("-XX:+HeapDumpOnOutOfMemoryError")
                }
            }
        }
    }
}

tasks.register<Exec>("buildTest") {
    group = "build"
    description = "Builds and runs only TestSpec tests."
    commandLine("./gradlew", "test", "--tests", "*TestSpec", "build")
}

tasks.register<Exec>("buildInput") {
    group = "build"
    description = "Builds and runs only InputSpec tests."
    commandLine("./gradlew", "test", "--tests", "*InputSpec", "build")
}

ktfmt { kotlinLangStyle() }
