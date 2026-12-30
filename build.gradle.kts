plugins {
    id("com.gradleup.shadow") version "8.3.6" apply false
}

group = "snw.mods.transfer.everyone"
version = "1.0"

val platformNames = mapOf(
    ":bungeecord" to "BungeeCord",
    ":velocity" to "Velocity",
)

subprojects {
    group = rootProject.group
    version = rootProject.version

    pluginManager.withPlugin("java") {
        val targetJavaVersion = 8
        extensions.configure<JavaPluginExtension> {
            val javaVersion = JavaVersion.toVersion(targetJavaVersion)
            sourceCompatibility = javaVersion
            targetCompatibility = javaVersion
            if (JavaVersion.current() < javaVersion) {
                toolchain.languageVersion.set(JavaLanguageVersion.of(targetJavaVersion))
            }
        }

        tasks.withType<JavaCompile>().configureEach {
            options.encoding = "UTF-8"
            if (targetJavaVersion >= 10 || JavaVersion.current().isJava10Compatible) {
                options.release.set(targetJavaVersion)
            }
        }

        val platformName = platformNames[path]
        if (platformName != null) {
            pluginManager.apply("com.gradleup.shadow")

            tasks.named<Jar>("jar") {
                enabled = false
            }

            val shadowJar = tasks.named<Jar>("shadowJar") {
                archiveBaseName.set("${rootProject.name}-$platformName")
                archiveClassifier.set("")
            }

            tasks.named("assemble") {
                dependsOn(shadowJar)
            }
        }
    }
}
