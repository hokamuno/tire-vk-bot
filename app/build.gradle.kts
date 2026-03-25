plugins {
    application
    id("org.springframework.boot") version "4.0.4"
    id("com.diffplug.spotless") version "6.25.0"
}

apply(plugin = "io.spring.dependency-management")


spotless {
    java {
        googleJavaFormat()
        removeUnusedImports()
    }
}


repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    implementation("jakarta.xml.bind:jakarta.xml.bind-api:4.0.2")
    implementation("javax.xml.bind:jaxb-api:2.3.1")
    implementation("org.glassfish.jaxb:jaxb-runtime:2.3.1")


    implementation("com.google.code.gson:gson:2.8.0")
    implementation("com.squareup.retrofit2:retrofit:2.1.0")
    implementation("com.squareup.retrofit2:converter-gson:2.1.0")
    implementation("com.squareup.retrofit2:converter-jackson:2.11.0")
    implementation("org.jsoup:jsoup:1.18.1")

    implementation("joda-time:joda-time:2.13.0")

    runtimeOnly("org.postgresql:postgresql")


    implementation("io.github.bivashy:java-vk-bots-longpoll-api:4.1.8")

    implementation(libs.guava)
    implementation("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

application {
    mainClass = "ru.hokamuno.App"
}

