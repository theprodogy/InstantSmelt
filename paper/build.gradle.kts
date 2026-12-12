plugins {
    id("com.gradleup.shadow")
}

dependencies {
    implementation(project(":core"))
    compileOnly("io.papermc.paper:paper-api:1.21-R0.1-SNAPSHOT")
}

tasks {
    jar {
        enabled = false
    }
    shadowJar {
        archiveFileName.set("InstantSmelt-Paper-${project.version}.jar")
        destinationDirectory.set(rootProject.layout.buildDirectory.dir("libs"))
    }
    assemble {
        dependsOn(shadowJar)
    }
}
