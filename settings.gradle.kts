pluginManagement {
    repositories {
        maven("https://mirrors.tencent.com/nexus/repository/maven-tencent")
        maven("https://mirrors.tencent.com/nexus/repository/maven-public")
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    resolutionStrategy {
        eachPlugin {
            val id = requested.id.id
            if (id == "com.github.johnrengelman.shadow") {
                useModule("gradle.plugin.com.github.johnrengelman:shadow:7.1.2")
            }
            if (id == "me.champeau.jmh") {
                useModule("me.champeau.jmh:jmh-gradle-plugin:0.7.0")
            }
        }
    }
}

includeBuild("includedBuild/gradleConfiguration")

if (!startParameter.projectProperties.containsKey("check_publication")) {
    include(":utils-internal")
    include(":reaktive")
    include(":reaktive-testing")
    include(":reaktive-annotations")
    include(":coroutines-interop")
    include(":rxjava2-interop")
    include(":rxjava3-interop")
    include(":benchmarks:jmh")
    include(":sample-mpp-module")
    include(":sample-android-app")
    include(":sample-js-browser-app")
    include(":sample-linuxx64-app")
} else {
    include(":tools:check-publication")
}
