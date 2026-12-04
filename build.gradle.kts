plugins {
    id("net.fabricmc.fabric-loom") version "1.14-SNAPSHOT"
}

group = "com.legobmw99.BetterThanMending"
version = "${property("mod.version")}+${property("deps.minecraft")}"
base.archivesName = "BetterThanMending"

repositories {
    mavenCentral()
    maven("https://maven.terraformersmc.com/releases/") {
        content { includeGroupAndSubgroups("com.terraformersmc") }
    }
}

dependencies {
    minecraft("com.mojang:minecraft:${property("deps.minecraft")}")
    implementation("net.fabricmc:fabric-loader:${property("deps.fabric_loader")}")
    implementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fabric_api")}")
    compileOnly("com.terraformersmc:modmenu:${property("deps.modmenu")}")
    // LeivurUI: shared GUI library. Release jar in libs/ (see README); players install it as a mod.
    compileOnly(files("libs/leivurui-${property("deps.leivurui")}+${property("deps.minecraft")}.jar"))
    runtimeOnly(files("libs/leivurui-${property("deps.leivurui")}+${property("deps.minecraft")}.jar"))
}

java {
    withSourcesJar()
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

tasks.processResources {
    inputs.property("version", project.version)
    filesMatching("fabric.mod.json") { expand("version" to project.version) }
}
