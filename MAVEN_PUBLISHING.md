# Maven Central Publishing Setup

1. Add `maven-publish` and `signing` plugins to your root and shared module `build.gradle.kts`.
2. Configure publishing in `shared/build.gradle.kts`:

```kotlin
plugins {
    kotlin("multiplatform")
    id("maven-publish")
    id("signing")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["kotlin"])
            groupId = "com.yourorg"
            artifactId = "formvalidation"
            version = "1.0.0"
            pom {
                name.set("KMP Form Validation")
                description.set("Kotlin Multiplatform Form Validation Library")
                url.set("https://github.com/yourorg/formvalidation")
                licenses {
                    license {
                        name.set("The Apache License, Version 2.0")
                        url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
                    }
                }
                developers {
                    developer {
                        id.set("yourid")
                        name.set("Your Name")
                        email.set("your@email.com")
                    }
                }
                scm {
                    connection.set("scm:git:git://github.com/yourorg/formvalidation.git")
                    developerConnection.set("scm:git:ssh://github.com:yourorg/formvalidation.git")
                    url.set("https://github.com/yourorg/formvalidation")
                }
            }
        }
    }
}

signing {
    sign(publishing.publications["maven"])
}
```

3. Set up OSSRH (Sonatype) credentials in `gradle.properties` or environment variables.
4. Run `./gradlew publishToMavenLocal` to test, then `./gradlew publish` to deploy.
5. Use Dokka for documentation: `id("org.jetbrains.dokka")`.

