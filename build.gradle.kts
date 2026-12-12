plugins {
    java
}

group = "dev.revsies"
version = "1.0.1"

repositories {
    mavenCentral()
    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21-R0.1-SNAPSHOT")
    testImplementation("io.papermc.paper:paper-api:1.21-R0.1-SNAPSHOT")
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
        archiveFileName.set("InstantSmelt-${project.version}.jar")
    }
}
