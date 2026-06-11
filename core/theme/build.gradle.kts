plugins {
    libPlugins(isComposeEnable = true)
    id("maven-publish")
}

android {
    defineLib(
        namespace = "com.rainc.theme",
        isComposeEnable = true
    )
}

dependencies {
    androidXCore()
    material()
    composeLibs()
    tests()
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.github.ainceborn"
                artifactId = "theme"
                version = Metadata.versionName
            }
        }
    }
}