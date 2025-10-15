plugins {
	java
	id("org.springframework.boot") version "3.5.6"
	id("io.spring.dependency-management") version "1.1.7"
    `maven-publish`
}

group = "com.dovaogedot"
version = "1.0.0"
description = "REST API for managing a movie database"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            
            groupId = "com.dovaogedot"
            artifactId = "kmdb"
            version = "1.0.0"
            
            pom {
                name.set("KMDB")
                description.set("REST API for managing a movie database")
            }
        }
    }
}

tasks.register<Copy>("copyPom") {
    dependsOn("generatePomFileForMavenPublication")
    from("build/publications/maven/pom-default.xml")
    into(".")
    rename("pom-default.xml", "pom.xml")
}

repositories {
	mavenCentral()
}

dependencies {
    // Live reload
    developmentOnly("org.springframework.boot:spring-boot-devtools")

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-security")


    // SQLite driver
    implementation("org.xerial:sqlite-jdbc:3.50.3.0")

    // Hibernate dialects (needed for SQLiteDialect)
    implementation("org.hibernate.orm:hibernate-community-dialects:6.6.29.Final")

    // Lombok
 	compileOnly("org.projectlombok:lombok:1.18.42")
	annotationProcessor("org.projectlombok:lombok:1.18.42")
	
	testCompileOnly("org.projectlombok:lombok:1.18.42")
	testAnnotationProcessor("org.projectlombok:lombok:1.18.42")   

    // MapStruct
    implementation("org.mapstruct:mapstruct:1.6.3")
    annotationProcessor("org.mapstruct:mapstruct-processor:1.6.3")

    // SpringDoc OpenAPI Starter WebMVC UI
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.13")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
