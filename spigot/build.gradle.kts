plugins {
    id("com.gradleup.shadow")
}

dependencies {
    implementation(project(":core"))
    compileOnly("org.spigotmc:spigot-api:1.21-R0.1-SNAPSHOT")
    implementation("net.kyori:adventure-text-minimessage:4.26.1")
    implementation("net.kyori:adventure-text-serializer-legacy:4.26.1")
    testImplementation("org.spigotmc:spigot-api:1.21-R0.1-SNAPSHOT")
}

tasks {
    jar {
        enabled = false
    }
    shadowJar {
        archiveFileName.set("InstantSmelt-Spigot-${project.version}.jar")
        destinationDirectory.set(rootProject.layout.buildDirectory.dir("libs"))
        relocate("net.kyori", "dev.revsies.instantsmelt.libs.kyori")
        relocate("org.bstats", "dev.revsies.instantsmelt.libs.bstats")
        exclude("META-INF/maven/**", "META-INF/versions/*/module-info.class", "module-info.class")
        mergeServiceFiles()
    }
    assemble {
        dependsOn(shadowJar)
    }
}
