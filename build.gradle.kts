plugins {
    alias(libs.plugins.paperNms)
}

group = "net.okocraft.images"
// The version of the jar and of plugin.yml carries the Minecraft version it is built for.
version = "1.0-mc${libs.versions.paper.get().replaceAfter(".build", "").removeSuffix(".build")}"

repositories {
    mavenCentral()
}

paperPlugin {
    paper(libs.paper.api)
    jarName = "Images-${project.version}"
}
