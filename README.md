# Night Visuals 1.0.0
Minecraft Java 1.21.11 / Fabric / Windows x64.

## HUD
FPS, coordinates, local clock, biome, direction, keystrokes, armor, ping, dimension, three accent colors. Right Shift opens the settings. Settings save locally.

## Build on GitHub
1. Create an empty repository.
2. Upload the CONTENTS of this ZIP, including `.github`.
3. Open Actions > Build Night Visuals > Run workflow (or push changes).
4. Download NightVisuals-Windows from the successful run.
5. Install Fabric Loader for 1.21.11 and matching Fabric API separately.
6. Run NightLauncher.exe, select Install Built Mod, then open the official Minecraft Launcher and select Fabric 1.21.11.

The launcher is a companion, not a replacement for official account authentication. It does not download the game or dependencies. Java 21 is required for local mod compilation. The CI build uses Gradle 8.14.3. No Gradle wrapper is included. This is source code, not a prebuilt or tested binary; check the GitHub build logs and test in game. The ZIP does not include Minecraft, Fabric API or Java. No warranty of compatibility; mappings may require fixes.
