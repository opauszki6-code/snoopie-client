# Snoopie Client

Fabric client mod starter for Minecraft 1.21.11 / Java 21.

## Build
Run `gradle build`. The mod JAR is created in `build/libs/`.

## Install
1. Install Fabric Loader for Minecraft 1.21.11.
2. Install the matching Fabric API.
3. Put the built `snoopie-client-1.0.0.jar` in `.minecraft/mods`.
4. Launch the Fabric profile and press **Right Shift**.

## GitHub Actions
Push this project to GitHub. The workflow in `.github/workflows/build.yml`
builds the project and uploads the JAR as a workflow artifact.

## Current status
This starter includes a custom Right-Shift menu and a personal Base Finder waypoint:
use **Mark Base Here** to save your current coordinates, view distance, or clear the marker.
The waypoint is in-memory and resets when the game restarts. HUD/visual modules and Auto Totem
are still planned rather than implemented. Use gameplay-affecting features
only in single-player or on servers that explicitly allow them.
