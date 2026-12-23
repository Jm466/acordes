// SPDX-License-Identifier: GPL-3.0-or-later

// Maven Central throttles shared addresses, also through the plugin portal, which redirects to it (decision 0058).
val mirror = uri("https://maven-central.storage-download.googleapis.com/maven2/")

fun RepositoryHandler.useMirror() {
    withType<MavenArtifactRepository>().configureEach {
        if (url.host == "repo.maven.apache.org") url = mirror
    }
}

beforeSettings {
    pluginManagement.repositories {
        maven(mirror)
        google()
        gradlePluginPortal()
    }
    pluginManagement.repositories.useMirror()
    dependencyResolutionManagement.repositories.useMirror()
}
