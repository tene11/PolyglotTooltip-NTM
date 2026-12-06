// NeoForge（1.21.1 / 26.1）
plugins {
    id("java-library")
    id("net.neoforged.moddev") version "2.0.141"
    id("idea")
}

fun prop(name: String): String = property(name) as String
fun propOrNull(name: String): String? = (findProperty(name) as String?)?.takeIf { it.isNotBlank() }

val mcVersion = prop("deps.minecraft")
val modId = prop("mod.id")
val javaVersion = prop("java_version").toInt()

group = prop("mod.group")
version = "${prop("mod.version")}+$mcVersion"
base.archivesName = "$modId-neoforge"

java.toolchain.languageVersion = JavaLanguageVersion.of(javaVersion)

neoForge {
    version = prop("deps.neoforge")
    runs {
        register("client") {
            client()
            gameDirectory = file("runs/client")
        }
    }
    mods {
        register(modId) { sourceSet(sourceSets.main.get()) }
    }
}

// 開発用 runClient だけで使う依存（jar の依存には載らない）
val localRuntime: Configuration by configurations.creating

repositories {
    mavenCentral()
    exclusiveContent {
        forRepository { maven("https://cursemaven.com") { name = "CurseMaven" } }
        filter { includeGroup("curse.maven") }
    }
}

dependencies {
    compileOnly("io.github.llamalad7:mixinextras-common:0.3.5")

    propOrNull("deps.polyglottooltip")?.let {
        compileOnly("curse.maven:polyglottooltip-1485078:$it")
        localRuntime("curse.maven:polyglottooltip-1485078:$it")
    }
    propOrNull("deps.ntm")?.let {
        compileOnly("curse.maven:ntm-continuum-1719328:$it")
        localRuntime("curse.maven:ntm-continuum-1719328:$it")
    }
    propOrNull("deps.golemcore")?.let {
        compileOnly("curse.maven:golem-core-1719361:$it")
        localRuntime("curse.maven:golem-core-1719361:$it")
    }
    propOrNull("deps.gemrender")?.let { localRuntime("curse.maven:gemrender-1735539:$it") }
}

configurations.runtimeClasspath { extendsFrom(localRuntime) }

sourceSets.main {
    resources.exclude("fabric.mod.json", "META-INF/mods.toml", "pack.mcmeta")
}

tasks {
    withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release = javaVersion
    }
    processResources {
        val values = mapOf(
            "mod_id" to modId,
            "mod_name" to prop("mod.name"),
            "mod_version" to version.toString(),
            "mod_license" to prop("mod.license"),
            "minecraft_version_range" to prop("minecraft_version_range"),
            "loader_range" to prop("neoforge_range"),
            "mixin_compatibility" to "JAVA_$javaVersion",
        )
        inputs.properties(values)
        filesMatching(listOf("META-INF/neoforge.mods.toml", "*.mixins.json")) { expand(values) }
    }
}

idea { module { isDownloadSources = true; isDownloadJavadoc = true } }
