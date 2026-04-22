import groovy.lang.GroovyObject

object Constants {
    const val ARCHIVE_NAME: String = "template"
    const val MOD_NAME: String = "Template Mod"
    const val MAVEN_GROUP: String = "dev.erudites.template"

    const val MOD_VERSION: String = "0.1.0"
}

buildscript {
    repositories {
        mavenCentral()
        maven("https://maven.minecraftforge.net/")
        maven("https://jitpack.io")
    }
    dependencies {
        classpath("com.anatawa12.forge:ForgeGradle:1.2-1.1.+") {
            isChanging = true
        }
    }
}

plugins {
    id("java-library")
}

apply(plugin = "forge")

base {
    archivesName.set(Constants.ARCHIVE_NAME)
}

group = Constants.MAVEN_GROUP
version = createVersionString()

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    implementation("com.github.LegacyModdingMC.UniMixins:unimixins-all-1.7.10:0.1.22:dev")
    annotationProcessor("com.github.LegacyModdingMC.UniMixins:unimixins-all-1.7.10:0.1.22:dev")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

val minecraft = extensions.getByName("minecraft") as GroovyObject
minecraft.setProperty("version", "1.7.10-10.13.4.1614-1.7.10")
minecraft.setProperty("runDir", "run")
minecraft.setProperty("mappings", "stable_12")

tasks.processResources {
    val props = mapOf(
        "version" to project.version.toString(),
        "id" to Constants.ARCHIVE_NAME,
        "name" to Constants.MOD_NAME
    )

    props.forEach { (k, v) ->
        inputs.property(k, v)
    }

    filesMatching("mcmod.info") {
        expand(props)
    }
}

tasks.test {
    useJUnitPlatform()
}

val outSrgFile = layout.buildDirectory.file("tmp/mixins/${Constants.ARCHIVE_NAME}.srg")
val outRefMapFile = layout.buildDirectory.file("tmp/mixins/${Constants.ARCHIVE_NAME}.refmap.json")

val reobfSrgPath = providers.provider {
    val reobfTask = tasks.named("reobf").get() as GroovyObject
    reobfTask.getProperty("srg").toString()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.compilerArgs.addAll(listOf(
        "-AreobfSrgFile=${reobfSrgPath.get()}",
        "-AoutSrgFile=${outSrgFile.get().asFile.absolutePath}",
        "-AoutRefMapFile=${outRefMapFile.get().asFile.absolutePath}"
    ))
}

tasks.named<Jar>("jar").configure {
    manifest.attributes(mapOf(
        "TweakClass" to "org.spongepowered.asm.launch.MixinTweaker",
        "MixinConfigs" to "${Constants.ARCHIVE_NAME}.mixins.json",
        "ForceLoadAsMod" to "true",
        "FMLCorePluginContainsFMLMod" to "true"
    ))
    from(outRefMapFile) {
        rename { "${Constants.ARCHIVE_NAME}.refmap.json" }
    }
}

tasks.named<JavaExec>("runClient").configure {
    args("--tweakClass", "org.spongepowered.asm.launch.MixinTweaker")
    jvmArgs("-Dmixin.config=${Constants.ARCHIVE_NAME}.mixins.json")
}

tasks.named<JavaExec>("runServer").configure {
    args("--tweakClass", "org.spongepowered.asm.launch.MixinTweaker")
    jvmArgs("-Dmixin.config=${Constants.ARCHIVE_NAME}.mixins.json")
}

fun createVersionString(): String {
    val builder = StringBuilder()

    val isReleaseBuild = project.hasProperty("build.release")
    val buildId = System.getenv("GITHUB_RUN_NUMBER")

    builder.append(Constants.MOD_VERSION)

    if (!isReleaseBuild) {
        builder.append("-snapshot")

        if (buildId != null) {
            builder.append("-build.${buildId}")
        } else {
            builder.append("-local")
        }
    }

    return builder.toString()
}