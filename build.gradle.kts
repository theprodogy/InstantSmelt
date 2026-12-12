plugins {
    java
    id("com.gradleup.shadow") version "9.6.1"
}

group = "dev.revsies"
version = "1.1.0"

repositories {
    mavenCentral()
    maven {
        name = "spigotmc"
        url = uri("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
    }
}

dependencies {
    compileOnly("org.spigotmc:spigot-api:1.21-R0.1-SNAPSHOT")
    compileOnly("org.jetbrains:annotations:26.0.2")
    implementation("net.kyori:adventure-text-minimessage:4.26.1")
    implementation("net.kyori:adventure-text-serializer-legacy:4.26.1")

    testImplementation("org.spigotmc:spigot-api:1.21-R0.1-SNAPSHOT")
    testImplementation(platform("org.junit:junit-bom:5.12.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

tasks {
    withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release.set(21)
        options.compilerArgs.addAll(listOf("-Xlint:all", "-Werror"))
    }
    processResources {
        val pluginVersion = project.version.toString()
        inputs.property("version", pluginVersion)
        filteringCharset = "UTF-8"
        filesMatching("**/*.yml") {
            filter { line -> line.replace("\${version}", pluginVersion) }
        }
    }
    test {
        useJUnitPlatform()
    }
    jar {
        enabled = false
    }
    shadowJar {
        archiveFileName.set("InstantSmelt-${project.version}.jar")
        relocate("net.kyori", "dev.revsies.instantsmelt.libs.kyori")
        exclude("META-INF/maven/**", "META-INF/versions/*/module-info.class", "module-info.class")
        mergeServiceFiles()
    }
    assemble {
        dependsOn(shadowJar)
    }
}
