plugins {
    libPlugins()
    id("maven-publish")
}

android {
    defineLib(namespace = "com.rainc.tools")
}

dependencies {
    androidXCore()
    material()
    composeLibs()
    koin()

    tests()
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.github.ainceborn"
                artifactId = "tools"
                version = Metadata.versionName
            }
        }
    }
}