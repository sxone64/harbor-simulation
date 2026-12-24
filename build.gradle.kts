plugins {
    java
    application
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "com.github.sxone64"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

javafx {
    version = "25.0.5.1"
    modules("javafx.controls", "javafx.fxml")
}

application {
    mainModule = "com.github.sxone64.harbor"
    mainClass = "com.github.sxone64.harbor.Main"
    // JavaFX loads native libraries, which Java 25 warns about otherwise.
    applicationDefaultJvmArgs =
        listOf("--enable-native-access=javafx.graphics")
}

dependencies {
    implementation("org.jspecify:jspecify:1.0.1")

    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}
