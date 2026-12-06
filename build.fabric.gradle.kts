// Fabric（1.20.1 / 1.21.1 / 26.1）
plugins {
    id("java-library")
    id("dev.kikugie.loom-back-compat")
    id("idea")
}

fun prop(name: String): String = property(name) as String
fun propOrNull(name: String): String? = (findProperty(name) as String?)?.takeIf { it.isNotBlank() }

val mcVersion = prop("deps.minecraft")
val modId = prop("mod.id")
val javaVersion = prop("java_version").toInt()

// 26.1 以降は難読化されていないので、Loom はリマップせず mod* 系の設定も作らない。
val obfuscated = mcVersion.substringBefore('.').toInt() < 26
val modImpl = if (obfuscated) "modImplementation" else "implementation"
val modCompile = if (obfuscated) "modCompileOnly" else "compileOnly"
val modRuntime = if (obfuscated) "modLocalRuntime" else "localRuntime"

group = prop("mod.group")
version = "${prop("mod.version")}+$mcVersion"
base.archivesName = "$modId-fabric"

java.toolchain.languageVersion = JavaLanguageVersion.of(javaVersion)

repositories {
    mavenCentral()
    exclusiveContent {
        forRepository { maven("https://cursemaven.com") { name = "CurseMaven" } }
        filter { includeGroup("curse.maven") }
    }
    // GemRender の前提 Flywheel（開発実行時のみ）
    maven("https://maven.createmod.net") {
        name = "CreateMod"
        content { includeGroup("dev.engine-room.flywheel") }
    }
}

dependencies {
    "minecraft"("com.mojang:minecraft:$mcVersion")
    if (obfuscated) "mappings"(loom.officialMojangMappings())

    modImpl("net.fabricmc:fabric-loader:${prop("deps.fabric_loader")}")
    modImpl("net.fabricmc.fabric-api:fabric-api:${prop("deps.fabric_api")}")

    // Fabric Loader 0.15 以降は MixinExtras を同梱している。
    compileOnly("io.github.llamalad7:mixinextras-common:0.3.5")
    annotationProcessor("io.github.llamalad7:mixinextras-common:0.3.5")

    propOrNull("deps.polyglottooltip")?.let {
        modCompile("curse.maven:polyglottooltip-1485078:$it")
        modRuntime("curse.maven:polyglottooltip-1485078:$it")
    }
    propOrNull("deps.ntm")?.let {
        modCompile("curse.maven:ntm-continuum-1719328:$it")
        modRuntime("curse.maven:ntm-continuum-1719328:$it")
    }
    propOrNull("deps.golemcore")?.let {
        modCompile("curse.maven:golem-core-1719361:$it")
        modRuntime("curse.maven:golem-core-1719361:$it")
    }
    propOrNull("deps.gemrender")?.let { modRuntime("curse.maven:gemrender-1735539:$it") }
    propOrNull("deps.gemrender_flywheel")?.let { modRuntime("dev.engine-room.flywheel:flywheel-fabric-$mcVersion:$it") }
}

sourceSets.main {
    // Fabric ではエントリーポイントが要らない（Mixin は fabric.mod.json から読まれる）。
    java.exclude("com/tene11/polyglottooltipntm/PolyglotTooltipNtm.java")
    resources.exclude("META-INF/mods.toml", "META-INF/neoforge.mods.toml", "pack.mcmeta")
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
            "java_version" to javaVersion.toString(),
            "mixin_compatibility" to "JAVA_$javaVersion",
        )
        inputs.properties(values)
        filesMatching(listOf("fabric.mod.json", "*.mixins.json")) { expand(values) }
    }
}

idea { module { isDownloadSources = true; isDownloadJavadoc = true } }
