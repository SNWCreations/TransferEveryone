plugins {
    java
}

repositories {
    mavenCentral()
    maven {
        url = uri("https://libraries.minecraft.net")
    }
}

dependencies {
    implementation(project(":common"))

    compileOnly("net.md-5:bungeecord-api:1.21-R0.3")
}

tasks.processResources {
    val props = mapOf("version" to project.version)
    inputs.properties(props)
    expand(props)
    filteringCharset = "UTF-8"
    filesMatching("bungee.yml") {
        expand(props)
    }
}
