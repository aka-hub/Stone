# Forge Mixin Mod 1.7.10 Template

## Project Setup

1. Generate the repository using this template
2. Clone the repository to your local machine
3. Open the project in IntelliJ IDEA
4. Replace `rootProject.name` in `settings.gradle.kts` with the name of your mod
5. Replace the `Constants` in `build.gradle.kts` with appropriate values for your mod
6. Sync the Gradle project

## Development

1. Replace the base package structure such as `dev.erudites.template` under `src/main/java/`
2. Rename and modify the mod main class `TemplateMod.java` located in `src/main/java/dev/erudites/template/`
3. Update the `@Mod` annotation in the mod main class to match your mod id, name and version
4. Rename `src/main/resources/template.mixins.json` so that it matches the archive name of your mod
5. Review and update the contents of `mcmod.info` and all `*.mixins.json` files under `src/main/resources/`

## Runs

- Add **[UniMixins](https://modrinth.com/mod/unimixins)** to the **`mods` folder as a runtime dependency**.
  - UniMixins is **required at runtime** to load Mixins in a Forge 1.7.10 environment.
  - The game **will not run correctly without UniMixins present** in the runtime `mods/` directory.

## Gradle Tasks

- `./gradlew build` — Builds the mod JAR file