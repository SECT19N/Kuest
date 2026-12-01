plugins {
    kotlin("jvm") version "2.5.0-RC2"
}

group = "dev.section"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}