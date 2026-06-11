plugins {
    libPlugins(isComposeEnable = true)
    id("maven-publish")
}

android {
    defineLib(
        namespace = "com.rainc.compose",
        isComposeEnable = true
    )
}

dependencies {
    androidXCore()
    androidLifecycle()
    material()
    qrCodeGenerator()
    coil()

    apiComposeLibs()

    genericData()
    theme()
    tools()
    coroutines()

    tests()
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.github.ainceborn"
                artifactId = "compose"
                version = Metadata.versionName
            }
        }
    }
}
