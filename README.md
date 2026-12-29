# Masturbation Client — Fabric 1.21.11

A first client-side build based on the supplied TikTok clip: dark collection UI, indicator cards, accent palette, and a small pixel-art editor.

## Requirements
- Minecraft Java Edition 1.21.11
- Fabric Loader 0.18.1 or newer
- Fabric API 0.141.1+1.21.11
- Java JDK 21
- Gradle (or add the Gradle wrapper from a standard Fabric template)

## Build
From this folder, run:

```bash
gradle build
```

The remapped mod jar will be in `build/libs/`.

## Open the menu
Launch Minecraft with Fabric and press **Right Shift**. You can change the key in Options → Controls → Key Binds → Masturbation Client.

## Current prototype features
- Indicator collection with selectable cards and local enable/disable switches.
- Pixel grid editor with paint/erase and eight accent colors.
- Settings page with accent color selection.

This is the first playable UI prototype. Indicator cards currently control their local UI state; actual in-game HUD rendering and saving custom pixel designs are the next development steps.
