plugins {
    `java-library`
}

repositories {
    mavenCentral()
}

testing {
    suites {
        configureEach {
            if (this is JvmTestSuite) {
                useJUnitJupiter()

                dependencies {
                    implementation(platform("org.junit:junit-bom:6.0.2"))
                    implementation("org.junit.platform:junit-platform-suite-api")
                    runtimeOnly("org.junit.platform:junit-platform-suite-engine")
                    compileOnly("junit:junit:4.13.2")
                    runtimeOnly("org.junit.vintage:junit-vintage-engine")
                }
            }
        }
    }
}

tasks.test {
    filter {
        excludeTestsMatching("junit.JUnit4TestInSuite")
        excludeTestsMatching("junit.JUnit6TestInSuite")
    }
    outputs.upToDateWhen { false }
}
