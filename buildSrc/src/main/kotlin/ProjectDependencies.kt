import org.gradle.api.artifacts.dsl.DependencyHandler

fun DependencyHandler.initScript(isAPI: Boolean = false) {
    if (isAPI) projectApi(":core:initScript") else project(":core:initScript")
}

fun DependencyHandler.navigation(isAPI: Boolean = false) {
    if (isAPI) projectApi(":core:navigation") else project(":core:navigation")
}

fun DependencyHandler.genericData(isAPI: Boolean = false) {
    if (isAPI) projectApi(":core:generic-data") else project(":core:generic-data")
}

fun DependencyHandler.theme(isAPI: Boolean = false) {
    if (isAPI) projectApi(":core:theme") else project(":core:theme")
}

fun DependencyHandler.tools(isAPI: Boolean = false) {
    if (isAPI) projectApi(":core:tools") else project(":core:tools")
}

fun DependencyHandler.random(){
    project(":core:random")
}

fun DependencyHandler.coroutines() {
    project(":core:coroutines")
}

fun DependencyHandler.compose(isAPI: Boolean = false) {
    if(isAPI) projectApi(":core:compose") else project(":core:compose")
}

fun DependencyHandler.scanner() {
    project(":core:scanner")
}

fun DependencyHandler.mapControl() {
    project(":core:map-control")
}

fun DependencyHandler.preferences() {
    project(":core:preferences")
}

fun DependencyHandler.viewComponents() {
    project(":core:view-components")
}

fun DependencyHandler.jsonParser(){
    project(":core:json-parser")
}

fun DependencyHandler.localization() {
    project(":data:localization")
}

fun DependencyHandler.repository(isAPI: Boolean = false) {
    if (isAPI) projectApi(":core:repository") else project(":core:repository")
}

fun DependencyHandler.firebaseData() {
    project(":data:firebase")
}

fun DependencyHandler.firestore() {
    project(":core:firestore")
}

fun DependencyHandler.firebaseGlobal() {

    project(":core:firebaseGlobal")
}

fun DependencyHandler.mapsSettings() {
    project(":feature:maps-settings")
}

fun DependencyHandler.mapsView() {
    project(":feature:maps-view")
}

fun DependencyHandler.esriOffline() {
    project(":feature:esri-offline")
}

fun DependencyHandler.profile() {
    project(":feature:profile")
}

fun DependencyHandler.map() {
    project(":map")
}

fun DependencyHandler.base64Tools()    {
    project(":core:base64Tools")
}

fun DependencyHandler.crypto(isAPI: Boolean = false) {
    if (isAPI) projectApi(":core:crypto") else project(":core:crypto")
}

fun DependencyHandler.cryptoEnvironment(isAPI: Boolean = false) {
    if (isAPI) projectApi(":core:cryptoEnvironment") else project(":core:cryptoEnvironment")
}

fun DependencyHandler.keyProvider() {
    project(":core:keyProvider")
}

fun DependencyHandler.auth() {
    project(":core:auth")
}

fun DependencyHandler.cryptoKeyGenerator() {
    project(":core:cryptoKeyGenerator")
}

fun DependencyHandler.stringUtils() {
    project(":core:stringUtils")
}

fun DependencyHandler.cryptoTools() {
    project(":core:cryptoTools")
}

fun DependencyHandler.RAEngine() {
    project(":core:RAEngine")
}