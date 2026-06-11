plugins {
    libPlugins()
    id("maven-publish")
}

android {
    defineLib(namespace = "com.rainc.coroutinecore")
}

dependencies {
    androidXCore()
    androidLifecycle()
    tools()

    tests()
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.github.ainceborn"
                artifactId = "coroutinecore"
                version = Metadata.versionName
            }
        }
    }
}