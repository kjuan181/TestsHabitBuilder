plugins {
    java
    id("net.serenity-bdd.serenity-gradle-plugin") version "4.2.12"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val serenityVersion = "4.1.20"
val cucumberVersion = "7.18.1"

dependencies {
    // Serenity Core y Screenplay
    implementation("net.serenity-bdd:serenity-core:$serenityVersion")
    implementation("net.serenity-bdd:serenity-junit:$serenityVersion")
    implementation("net.serenity-bdd:serenity-screenplay:$serenityVersion")
    implementation("net.serenity-bdd:serenity-screenplay-webdriver:$serenityVersion")

    // Integración con Cucumber (BDD)
    implementation("net.serenity-bdd:serenity-cucumber:$serenityVersion")
    implementation("io.cucumber:cucumber-java:$cucumberVersion")
    implementation("io.cucumber:cucumber-junit:$cucumberVersion")

    // Selenium WebDriver
    implementation("org.seleniumhq.selenium:selenium-java:4.23.0")

    // WebDriverManager (para manejar ChromeDriver automáticamente)
    implementation("io.github.bonigarcia:webdrivermanager:5.9.2")

    // JUnit 4 (para el runner)
    testImplementation("junit:junit:4.13.2")

    // Logging simple (para eliminar el warning SLF4J)
    implementation("org.slf4j:slf4j-simple:2.0.9")
}

tasks.test {
    useJUnit()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

