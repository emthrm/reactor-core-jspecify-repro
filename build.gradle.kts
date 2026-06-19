plugins {
    kotlin("jvm") version "2.4.0"
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("io.projectreactor:reactor-core:3.8.6")
    // testImplementation("io.projectreactor:reactor-core:3.7.19")
    testImplementation("org.junit.jupiter:junit-jupiter:6.1.0")
}

tasks.test {
    useJUnitPlatform()
}
