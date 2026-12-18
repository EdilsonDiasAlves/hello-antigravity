import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.springframework.boot.gradle.plugin.SpringBootPlugin

plugins {
    kotlin("jvm") version "2.4.10"
    kotlin("plugin.spring") version "2.4.10"
    id("org.springframework.boot") version "4.2.0"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_21)
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(platform(SpringBootPlugin.BOM_COORDINATES))
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.3.0")

    testImplementation("org.springframework.boot:spring-boot-starter-test") {
        exclude(group = "com.vaadin.external.google", module = "android-json")
    }
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test") {
        exclude(group = "com.vaadin.external.google", module = "android-json")
    }
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")

    constraints {
        implementation("org.apache.tomcat.embed:tomcat-embed-core:11.0.30") {
            because("Fixes critical Tomcat vulnerability")
        }
        implementation("org.apache.tomcat.embed:tomcat-embed-websocket:11.0.30") {
            because("Fixes critical Tomcat vulnerability")
        }
        implementation("tools.jackson.core:jackson-core:3.2.4")
        implementation("tools.jackson.core:jackson-databind:3.2.4")
        implementation("com.fasterxml.jackson.core:jackson-core:2.21.10")
        implementation("com.fasterxml.jackson.core:jackson-databind:2.21.10")
        testImplementation("org.objenesis:objenesis:3.6") {
            because("Fixes CVE-2026-116486")
        }
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
