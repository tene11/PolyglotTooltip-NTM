// Forge 1.20.1（ModDevGradle Legacy）
plugins {
    id("java-library")
    id("net.neoforged.moddev.legacyforge") version "2.0.141"
    id("idea")
}

fun prop(name: String): String = property(name) as String
fun propOrNull(name: String): String? = (findProperty(name) as String?)?.takeIf { it.isNotBlank() }

val mcVersion = prop("deps.minecraft")
val modId = prop("mod.id")
val javaVersion = prop("java_version").toInt()

group = prop("mod.group")
version = "${prop("mod.version")}+$mcVersion"
base.archivesName = "$modId-forge"

java.toolchain.languageVersion = JavaLanguageVersion.of(javaVersion)

legacyForge {
    version = prop("deps.forge")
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

// Forge 1.20.1 は実行時に SRG 名なので、Mixin の refmap を作る。
mixin {
    add(sourceSets.main.get(), "$modId.refmap.json")
    config("$modId.mixins.json")
}

repositories {
    mavenCentral()
    exclusiveContent {
        forRepository { maven("https://cursemaven.com") { name = "CurseMaven" } }
        filter { includeGroup("curse.maven") }
    }
}

dependencies {
    compileOnly("org.spongepowered:mixin:0.8.5")
    annotationProcessor("org.spongepowered:mixin:0.8.5:processor")
    // Forge 1.20.1 本体は MixinExtras を同梱していないが、前提の Golem Core が Jar-in-Jar で入れている。
    compileOnly("io.github.llamalad7:mixinextras-common:0.3.5")
    annotationProcessor("io.github.llamalad7:mixinextras-common:0.3.5")

    propOrNull("deps.polyglottooltip")?.let {
        modCompileOnly("curse.maven:polyglottooltip-1485078:$it")
        modRuntimeOnly("curse.maven:polyglottooltip-1485078:$it")
    }
    propOrNull("deps.ntm")?.let {
        modCompileOnly("curse.maven:ntm-continuum-1719328:$it")
        modRuntimeOnly("curse.maven:ntm-continuum-1719328:$it")
    }
    propOrNull("deps.golemcore")?.let {
        modCompileOnly("curse.maven:golem-core-1719361:$it")
        modRuntimeOnly("curse.maven:golem-core-1719361:$it")
    }
    propOrNull("deps.gemrender")?.let { modRuntimeOnly("curse.maven:gemrender-1735539:$it") }
}

sourceSets.main {
    resources.exclude("fabric.mod.json", "META-INF/neoforge.mods.toml")
}

tasks {
    // Forge 1.20.1 は jar マニフェストの MixinConfigs から Mixin 設定を読む。
    jar {
        manifest.attributes("MixinConfigs" to "$modId.mixins.json")
    }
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
            "loader_range" to prop("forge_range"),
            "mixin_compatibility" to "JAVA_$javaVersion",
        )
        inputs.properties(values)
        filesMatching(listOf("META-INF/mods.toml", "*.mixins.json")) { expand(values) }
    }
}

idea { module { isDownloadSources = true; isDownloadJavadoc = true } }
