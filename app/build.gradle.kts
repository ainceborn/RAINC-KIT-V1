plugins {
    androidApplication(isComposeEnable = true)
}

android {
    defineApp(
        namespace = "com.rainc.kit",
        isComposeEnable = true
    )
}

dependencies {
    material()
    androidXCore()
    androidLifecycle()
    kotlinToolsApi()
    composeLibs()
    compose()
    coroutines()
    genericData()
    theme()
    tools()
    tests()
}