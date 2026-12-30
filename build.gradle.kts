plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ktlint) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
}

tasks.register("qualityCheck") {
    group = "verification"
    description = "Runs ktlint, detekt, and Android Lint."

    dependsOn(
        ":app:ktlintCheck",
        ":app:detekt",
        ":app:lintDebug",
    )
}
tasks.register<Exec>("installGitHooks") {
    group = "git hooks"
    description = "Configures the scripts directory as the Git hooks path."
    commandLine("git", "config", "core.hooksPath", "scripts")
}