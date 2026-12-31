plugins {
    id("com.gradleup.shadow") version "8.3.6" apply false
    id("me.modmuss50.mod-publish-plugin") version "2.2.1"
}

group = "snw.mods.transfer.everyone"
version = "1.0"

val platformNames = mapOf(
    ":bungeecord" to "BungeeCord",
    ":velocity" to "Velocity",
)

val bungeeCordMinecraftVersions = listOf(
    "1.8", "1.8.1", "1.8.2", "1.8.3", "1.8.4", "1.8.5", "1.8.6", "1.8.7", "1.8.8", "1.8.9",
    "1.9", "1.9.1", "1.9.2", "1.9.3", "1.9.4",
    "1.10", "1.10.1", "1.10.2",
    "1.11", "1.11.1", "1.11.2",
    "1.12", "1.12.1", "1.12.2",
    "1.13", "1.13.1", "1.13.2",
    "1.14", "1.14.1", "1.14.2", "1.14.3", "1.14.4",
    "1.15", "1.15.1", "1.15.2",
    "1.16", "1.16.1", "1.16.2", "1.16.3", "1.16.4", "1.16.5",
    "1.17", "1.17.1",
    "1.18", "1.18.1", "1.18.2",
    "1.19", "1.19.1", "1.19.2", "1.19.3", "1.19.4",
    "1.20", "1.20.1", "1.20.2", "1.20.3", "1.20.4", "1.20.5", "1.20.6",
    "1.21", "1.21.1", "1.21.2", "1.21.3", "1.21.4", "1.21.5", "1.21.6", "1.21.7",
    "1.21.8", "1.21.9", "1.21.10", "1.21.11",
    "26.1", "26.1.1", "26.1.2", "26.2", "26.3", "26.4", "26.4.1",
)
val minecraftVersionsByPlatform = mapOf(
    ":bungeecord" to bungeeCordMinecraftVersions,
    ":velocity" to listOf("1.7.2", "1.7.3", "1.7.4", "1.7.5", "1.7.6", "1.7.7", "1.7.8", "1.7.9", "1.7.10") +
        bungeeCordMinecraftVersions,
)
val minecraftVersionsOverride = providers.gradleProperty("modrinthMinecraftVersions")
    .map { versions -> versions.split(',').map(String::trim) }

publishMods {
    type.set(STABLE)
    changelog.set("")
    dryRun.set(providers.gradleProperty("modrinthDryRun").map(String::toBooleanStrict).orElse(false))
}

val modrinthOptions = publishMods.modrinthOptions {
    projectId.set(providers.gradleProperty("modrinthProjectId"))
    accessToken.set(providers.environmentVariable("MODRINTH_TOKEN"))
}

tasks.register("publish") {
    group = "publishing"
    description = "Publishes the BungeeCord and Velocity JARs to Modrinth."
    dependsOn(tasks.named("publishMods"))
}

subprojects {
    group = rootProject.group
    version = rootProject.version

    pluginManager.withPlugin("java") {
        val platformName = platformNames[path]
        if (platformName != null) {
            pluginManager.apply("com.gradleup.shadow")

            tasks.named<Jar>("jar") {
                enabled = false
            }

            val shadowJar = tasks.named<Jar>("shadowJar") {
                archiveBaseName.set("${rootProject.name}-$platformName")
                archiveClassifier.set("")
                from(rootProject.layout.projectDirectory.file("LICENSE"))
            }

            tasks.named("assemble") {
                dependsOn(shadowJar)
            }

            val loader = project.name
            val supportedMinecraftVersions = minecraftVersionsByPlatform.getValue(path)
            rootProject.publishMods.modrinth("modrinth$platformName") {
                from(modrinthOptions)
                file.set(shadowJar.flatMap { it.archiveFile })
                version.set("${rootProject.version}-$loader")
                displayName.set("${rootProject.name} ${rootProject.version} ($platformName)")
                modLoaders.add(loader)
                minecraftVersions.set(minecraftVersionsOverride.orElse(supportedMinecraftVersions))
            }
        }
    }
}
