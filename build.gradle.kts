// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.openapi.generator)
}

openApiGenerate {
    generatorName.set("kotlin")
    inputSpec.set("$rootDir/specs/openapi.json")
    outputDir.set("$rootDir/web")
    //invokerPackage.set("com.example.web")
    apiPackage.set("com.example.web.api")
    modelPackage.set("com.example.web.model")
    configOptions.set(mapOf(
        "dateLibrary" to "threetenbp",
        "collectionType" to "list",
        "parcelizeModels" to "true",
        "serializationLibrary" to "gson"
    ))
    // Wyłącz generowanie niepotrzebnych plików
    additionalProperties.set(mapOf(
        "gradleBuildFile" to "false",
        "useSpringBoot3" to "false",
        "artifactId" to "web",
        "hideGenerationTimestamp" to "true",
        "generateApiTests" to "false",
        "generateModelTests" to "false",
        "generateApiDocumentation" to "true",
        "generateModelDocumentation" to "false"
    ))
    // Wyłącz generowanie plików projektu
    globalProperties.set(mapOf(
        "supportingFiles" to "false",
//        "models" to "",
//        "apis" to "",
        "modelDocs" to "false",
        "apiTests" to "false",
        "modelTests" to "false",
    ))
}

tasks.register("generateApi") {
    dependsOn("openApiGenerate")
}