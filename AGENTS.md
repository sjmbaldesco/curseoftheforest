# AGENTS.md

Instructions for coding assistants working in this repo. Read `README.md` for the game itself.

Curse of the Forest is the OOP 101 final project of Team CUPIDS (BatStateU, CS-2103): a 2D platformer in Java + LibGDX. Every member must be able to explain their code in the Q&A, so clarity beats cleverness.

## Commands

The Gradle project lives in `src/`, not the repo root. Requires JDK 21.

```bash
cd src
./gradlew lwjgl3:run     # run the game (Windows: gradlew.bat lwjgl3:run)
./gradlew test           # JUnit 5 tests in core/
./gradlew lwjgl3:jar     # runnable jar in lwjgl3/build/libs/
```

Run `./gradlew test` before every commit; it must pass. Report real test counts; never claim a check passed unless it ran.

## Layout

```
src/
├── core/       game code, base package com.cupids.curseoftheforest
│   ├── ForestGame, AssetLoader, AudioManager
│   ├── player/      Player, Inventory
│   ├── stages/      GameStage + 5 stages, StageTimer, TileMap, Checkpoint, scenery helpers
│   ├── screens/     menus, CutScene, Hud, DialogueBox, Toast, KeyPrompt, Theme, UiSkin
│   ├── items/       Item, Weapon, Consumable, Accessory, Potion
│   ├── creatures/   Interactable, Creature + creatures, GlowingBush, Torch
│   └── minigames/   Shop, InsufficientCoinsException, Riddle, PotionDuel, PotionType
│   (tests in core/src/test/java, same packages)
├── lwjgl3/     desktop launcher: com.cupids.curseoftheforest.lwjgl3.Main
└── assets/     maps/ (Tiled .tmx), images/, audio/, fonts/
docs/           UML class diagram (PDF)
screenshots/
```

## Hard constraints

- LibGDX 1.13.1 core + LWJGL3 desktop backend only. No Box2D, no Ashley, no extra libraries.
- Collision is simple axis-by-axis tile collision in `Player`/`TileMap`.
- Keep the OOP structure visible: abstract `GameStage`, `Item`, `Creature`; interfaces `Interactable`, `DisplayToggle`; subclasses override `init()`, `update()`, `handleInput()`, `use()`, `interact()`.
- Use exceptions for invalid actions and missing assets instead of crashing (`InsufficientCoinsException`, the `AssetLoader` placeholder fallback).
- The story follows the approved game script. The Mangkukulam is Luna, who is also Luningning; there is no separate Luningning character.

## Tiled map contract

Every `.tmx` in `src/assets/maps/` has 32 px tiles and:

- tile layer `solid`: any tile there blocks movement
- object layer `coins`: rectangles, one per coin
- object layer `markers`: rectangles named `spawn` and `exit`, plus stage-specific names read with `TileMap.getMarker(name)`

Stage-specific object layers are read with `TileMap.getObjects(layer)` (Stage 2: `torches`, `wakwak`; Stage 3: `bushes`). If a stage needs a new layer, list it here and in `README.md`.

Stage 2 also has a decorative `cave entrance` image layer.

## Who does what (from Nov 29, 2026)

| Member | Area |
|---|---|
| Jairus (@sjmbaldesco) | Lead developer: mechanics, code quality and tests across all classes; presentation slides |
| Phebe (@phiiibibii) | Cutscenes and every story line, matching the game script |
| Johndel (@jdvoid) | Documentation: README, UML, screenshots, testing evidence |

Ask the member in charge before changing another member's area; suggest the change in the PR instead of rewriting it.

## Explain every change

In the PR description, state:

1. What changed and why.
2. The OOP concept involved (inheritance, abstraction, encapsulation, polymorphism, interfaces, exceptions) and where it shows in the code.
3. One question the instructor might ask about it, with a short answer.

## Code style

- Short comments only where the reason is not obvious. No process notes, tool names, ticket or PR references in code.
- No leftover `TODO`s or debug output in `main`.

## Branches, commits, PRs

- Never push to `main`. Create a branch per task (e.g. `jairus/stage-timer-bonus`), open a pull request to `main`, and let another member review it. Jai merges.
- One logical change per commit, with a clear imperative message, committed as the member doing the work.
- Keep `README.md` (structure, OOP table, map contract) in sync when your change affects it.
