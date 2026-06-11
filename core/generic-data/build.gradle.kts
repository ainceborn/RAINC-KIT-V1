plugins {
    libPlugins(isComposeEnable = true)
    id("maven-publish")
}

android {
    defineLib(namespace = "com.rainc.generic.data")
}

dependencies {
    androidXCore()
    material()
    tests()
    composeLibs()
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.github.ainceborn"
                artifactId = "generic-data"
                version = Metadata.versionName
            }
        }
    }
}