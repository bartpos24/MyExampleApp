// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.openapi.generator)
}

openApiGenerate {
    generatorName.set("kotlin")
    inputSpec.set("$rootDir/specs/openapi.json")
    outputDir.set("$rootDir/generated/openapi")
    apiPackage.set("com.example.myexampleapp.api")
    modelPackage.set("com.example.myexampleapp.model")
    configOptions.set(mapOf(
        "dateLibrary" to "threetenbp",
        "collectionType" to "list",
        "parcelizeModels" to "true",
        "serializationLibrary" to "gson"
    ))
}

tasks.register("generateApi") {
    dependsOn("openApiGenerate")
}