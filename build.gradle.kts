plugins {
    alias(libs.plugins.kotlin)
    alias(libs.plugins.ktfmt)
}

group = "nl.thijsnissen"

description = "My solutions to the Advent of Code puzzles in Kotlin."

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
            "-Xreturn-value-checker=full",
            "-Xstrict-equality-for-structural-classes",
            "-Xfull-value-classes",
        )
    }
}

dependencies {
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true
    }
}

tasks.register<Test>("testTest") {
    group = "verification"
    description = "Runs only TEST cases."

    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath

    filter { includeTestsMatching("*(TEST)*") }
}

tasks.register<Test>("testInput") {
    group = "verification"
    description = "Runs only INPUT cases."

    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath

    filter { includeTestsMatching("*(INPUT)*") }
}

ktfmt { kotlinLangStyle() }
