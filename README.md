# COSMORA — Minecraft 1.20.1 Forge

## Build automatically with GitHub Actions

1. Create a GitHub account and sign in.
2. On GitHub, click **New repository**.
3. Name it `COSMORA`, choose **Public** or **Private**, then click **Create repository**.
4. On the empty repository page, choose **uploading an existing file**.
5. Extract this ZIP on your PC. Open the extracted `COSMORA` folder.
6. Upload the *contents* of that folder (including the hidden `.github` folder) to the repository root. Do not upload the outer folder as a nested folder.
7. Commit the files to the `main` branch.
8. Open the repository's **Actions** tab. Select **Build COSMORA**.
9. Click **Run workflow** → **Run workflow**.
10. Wait for the run to finish with a green checkmark.
11. Open the completed run. At the bottom, under **Artifacts**, download `COSMORA-Forge-1.20.1`.
12. Extract that downloaded artifact ZIP. Copy the `.jar` inside to your Minecraft `mods` folder.

## Important
- The output is a development prototype, not a finished cosmetics system.
- This starter currently includes a client-side particle aura preview and a simple menu opened with **K**.
- Cosmetic multiplayer synchronization, saving selections, actual 3D accessories, wings, capes, backpacks and emotes are not implemented yet.
- Use Minecraft **1.20.1 + Forge 47.x**. Do not use Fabric or NeoForge.
- If the build fails, open the failed GitHub Actions run and copy the first red error section / log excerpt here. Do not share passwords or access tokens.

## Local build alternative
Requires JDK 17 and Gradle 8.8:
```bash
gradle build --no-daemon
```
The JAR will be in `build/libs/`.
