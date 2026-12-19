rootProject.name = "mycelium-bom"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://repo.onelitefeather.dev/releases")
    }
    versionCatalogs {
        create("libs") {
            version("minestom", "2026.12.17a-26.4.1")
            version("adventure", "5.2.0")
            version("junit.bom", "6.1.3")
            version("mockito", "5.25.0")
            version("cyano", "0.9.0")
            version("cyclonedx", "3.6.1")

            library("minestom","net.minestom", "minestom").versionRef("minestom")
            library("cyano", "net.onelitefeather", "cyano").versionRef("cyano")
            library("adventure.minimessage", "net.kyori", "adventure-text-minimessage").versionRef("adventure")

            // Junit libraries
            library("junit.bom", "org.junit", "junit-bom").versionRef("junit.bom")

            // Mock libraries
            library("mockito-core", "org.mockito", "mockito-core").versionRef("mockito")
            library("mockito-junit-jupiter", "org.mockito", "mockito-junit-jupiter").versionRef("mockito")

            plugin("cyclonedx", "org.cyclonedx.bom").versionRef("cyclonedx")
        }
    }
}
