plugins {
    id("java")
}

tasks.javadoc {
    destinationDir = file("docs/javadoc")
}

group = "com.hugofont.tema4gradle"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("net.datafaker:datafaker:2.2.2")
}

tasks.test {
    useJUnitPlatform()
}