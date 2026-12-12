plugins {
    id("com.gradleup.shadow") version "9.6.1" apply false
}

allprojects {
    group = "dev.revsies"
    version = "1.3.1"
}

subprojects {
    apply(plugin = "java")

    repositories {
        mavenCentral()
        maven {
            name = "papermc"
            url = uri("https://repo.papermc.io/repository/maven-public/")
        }
        maven {
            name = "spigotmc"
            url = uri("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
        }
    }

    dependencies {
        "compileOnly"("org.jetbrains:annotations:26.0.2")
        "testImplementation"(platform("org.junit:junit-bom:5.12.2"))
        "testImplementation"("org.junit.jupiter:junit-jupiter")
        "testRuntimeOnly"("org.junit.platform:junit-platform-launcher")
    }

    extensions.configure<JavaPluginExtension> {
        toolchain.languageVersion.set(JavaLanguageVersion.of(21))
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release.set(21)
        options.compilerArgs.addAll(listOf("-Xlint:all", "-Werror"))
    }

    tasks.named<ProcessResources>("processResources") {
        val pluginVersion = project.version.toString()
        inputs.property("version", pluginVersion)
        filteringCharset = "UTF-8"
        filesMatching("**/*.yml") {
            filter { line -> line.replace("\${version}", pluginVersion) }
        }
    }

    tasks.named<Test>("test") {
        useJUnitPlatform()
    }
}
