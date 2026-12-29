<p align="center">
  <img src="docs/readme/banner.png" alt="Curse of the Forest: Harana sa Dilim" width="100%">
</p>

<h1 align="center">🌲 Curse of the Forest 🌙</h1>

<p align="center">
  A 2D platformer adventure built with Java and LibGDX for <b>OOP 101</b> (BatStateU, CS-2103) by <b>Team CUPIDS (No. 6)</b>.
</p>

<p align="center">
  <img alt="Java 21" src="https://img.shields.io/badge/Java-21-E76F00?style=for-the-badge&logo=openjdk&logoColor=white">
  <img alt="LibGDX 1.13.1" src="https://img.shields.io/badge/LibGDX-1.13.1-E74C3C?style=for-the-badge">
  <img alt="Gradle 8.14" src="https://img.shields.io/badge/Gradle-8.14-02303A?style=for-the-badge&logo=gradle&logoColor=white">
  <img alt="JUnit 5" src="https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white">
  <br>
  <img alt="Tiled maps" src="https://img.shields.io/badge/Maps-Tiled-4A90D9?style=for-the-badge">
  <img alt="Desktop only" src="https://img.shields.io/badge/Platform-Desktop-555555?style=for-the-badge&logo=windows&logoColor=white">
  <img alt="OOP 101 final project" src="https://img.shields.io/badge/OOP%20101-Final%20Project-14241B?style=for-the-badge">
</p>

---

Dayo keeps dreaming of a purple moon necklace and a voice that whispers *"Come..."*. The trail leads him into the cursed Narra Forest of San Nicolas, ruled by creatures from Philippine folklore. Across five stages he must keep his Courage and Sanity up, collect coins, buy items from Duwende Tonyo, and beat a different mini-game in each stage, until he faces the Mangkukulam at the heart of the curse and learns that a harana, not a fight, is what can lift it.

> [!NOTE]
> **Status: feature-complete (Nov 23, 2026).** The full journey plays from the main menu through the introduction, all five stages with their mini-games, the serenade and the ending, then back to the menu. Final art and UI polish are in progress.

## 📑 Contents

| | | |
|---|---|---|
| 🎯 [Problem addressed](#-problem-addressed) | 🧭 [Objectives](#-objectives) | 👥 [Target users](#-target-users) |
| ✨ [Main features](#-main-features) | 🗺️ [The five stages](#%EF%B8%8F-the-five-stages) | 🛠️ [Technologies used](#%EF%B8%8F-technologies-used) |
| ▶️ [How to run](#%EF%B8%8F-how-to-run) | 🎮 [Controls](#-controls) | 📁 [Project structure](#-project-structure) |
| 🧑‍🤝‍🧑 [Team members and roles](#-team-members-and-roles) | 🧩 [OOP concepts demonstrated](#-oop-concepts-demonstrated) | 🧪 [Testing](#-testing) |
| 📸 [Screenshots](#-screenshots) | ⚠️ [Known limitations](#%EF%B8%8F-known-limitations) | 🚀 [Future improvements](#-future-improvements) |
| 🤖 [AI use](#-ai-use) | 🙌 [Contributors](#-contributors) | |

## 🎯 Problem addressed

Folklore and courtship traditions such as panliligaw are familiar names to young Filipinos but are rarely presented in an interactive form. The game also needs several challenges that all depend on the same player state, which calls for a structured object-oriented design.

## 🧭 Objectives

1. Implement the five stages (Ang Simula, Ang Palengke ng Duwende, Ang Gubat ng Tikbalang, Tulay ng Nuno sa Punso, Ang Tukso ng Mangkukulam) with the intro, flashbacks, serenade and ending.
2. Build a LibGDX game with Tiled maps, platformer movement and one mini-game per stage.
3. Model Dayo's Courage, Sanity, coins and inventory so that items change later stages.
4. Use inheritance, abstraction, encapsulation and polymorphism where the game needs them.
5. Handle invalid actions and missing assets with exceptions instead of crashing.

## 👥 Target users

Filipino students and casual players interested in Philippine folklore and culture.

## ✨ Main features

- 📖 Five-stage story campaign framed by an introduction, two flashbacks, a serenade and one ending (Ang Sagot)
- 🏃 Platformer gameplay on Tiled maps: run, jump, collect coins
- ❤️ **Courage** and 🧠 **Sanity** meters: the Wakwak's bites, wrong riddle answers and the Tikbalang's forest drain them; reaching 0 is a game over
- 🎁 Lola Pacita's gifts (Rosary, Lumang Gitara) and 🛒 Duwende Tonyo's shop with an inventory. The cave holds at most 10 coins, so Dayo must choose what to buy.
- 🎲 One mini-game per stage (see [The five stages](#%EF%B8%8F-the-five-stages))
- 🔁 Game over with Retry, which restores Dayo's coins, stats and items to how they were when the stage began.
- 🎵 Original music for every stage and UI sounds, with a mute key (F9)

### 🎒 Item effects that change later stages

| Item | Effect |
|---|---|
| 🧿 **Agimat** | Gives 3 minutes instead of 1.5 in Stage 3, and halves the forest's Sanity drain. |
| 🔪 **Itak** (x2) / 🗡️ **Punyal** (x1.5) | Makes bush searches faster. |
| 🥤 **Malunggay Juice** | Gives 5 minutes instead of 3 in Stage 4. |
| 📿 **Rosary** | Softens the Wakwak's bite. |
| 🎸 **Kwerdas ng Gitara** | Adds a line to the serenade. |

## 🗺️ The five stages

<table>
  <tr>
    <td width="42%"><img src="docs/readme/stage1.png" alt="Stage 1: Ang Simula" width="100%"></td>
    <td><b>1️⃣ Ang Simula</b><br>Repeat Lola Pacita's color sequence.</td>
  </tr>
  <tr>
    <td><img src="docs/readme/stage2.png" alt="Stage 2: Ang Palengke ng Duwende" width="100%"></td>
    <td><b>2️⃣ Ang Palengke ng Duwende</b> <i>(Test of Courage)</i><br>Cross the forest edge, meet Duwende Tonyo, then spend 3 minutes in the Wakwak Cave grabbing coins while a swarm hunts you. Torches burn for 5 s when touched (10 s to relight) and slow any Wakwak in their light. Spend the coins at Tonyo's shop.</td>
  </tr>
  <tr>
    <td><img src="docs/readme/stage3.png" alt="Stage 3: Ang Gubat ng Tikbalang" width="100%"></td>
    <td><b>3️⃣ Ang Gubat ng Tikbalang</b><br>Talk to the Tikbalang to start the clock, then hold E at glowing bushes to find the three pieces of the clue <i>"Baliktarin ang damit"</i> and escape.</td>
  </tr>
  <tr>
    <td><img src="docs/readme/stage4.png" alt="Stage 4: Tulay ng Nuno sa Punso" width="100%"></td>
    <td><b>4️⃣ Tulay ng Nuno sa Punso</b><br>Offer the right food for three riddles to earn three potions. Courage drains while a riddle is up and a wrong offering costs 10 more. At 0 Courage Dayo is not beaten: he falls into an 8-second vision of the Wakwak Cave or the Tikbalang forest, then wakes by the Nuno with 50 Courage, the potions taken back and the riddles starting over.</td>
  </tr>
  <tr>
    <td><img src="docs/readme/stage5.png" alt="Stage 5: Ang Tukso ng Mangkukulam" width="100%"></td>
    <td><b>5️⃣ Ang Tukso ng Mangkukulam</b><br>Potion duel. Stun beats Damage, Damage beats Heal, Heal beats Stun. The witch hides her pick.</td>
  </tr>
</table>

## 🛠️ Technologies used

| | Technology | Use |
|---|---|---|
| ☕ | Java 21 | Language |
| 🎮 | LibGDX 1.13.1 | Game framework (desktop LWJGL3 backend only) |
| 🧱 | Tiled map editor | Levels (`.tmx`) |
| 🐘 | Gradle 8.14 | Build (wrapper included) |
| 🧪 | JUnit 5 | Unit tests |
| 🔤 | VCR OSD Mono by Riciery Leal | Font (DaFont, "100% Free"), turned into crisp bitmap fonts at 14, 16, 20, 28 and 56 px by `tools/make_bitmap_font.py`. See [`CREDITS.md`](CREDITS.md). |

## ▶️ How to run

**Requirements:** JDK 21. Everything else is downloaded by Gradle on the first run.

```bash
cd src
./gradlew lwjgl3:run        # Windows: gradlew.bat lwjgl3:run
```

Other commands (run from `src/`):

```bash
./gradlew test              # unit tests
./gradlew lwjgl3:jar        # runnable jar in lwjgl3/build/libs/ (add --fullscreen when running it to start full screen)
```

💡 To open in IntelliJ IDEA: **File > Open** and select the `src` folder (the one with `settings.gradle`).

## 🎮 Controls

| Key | Action |
|---|---|
| <kbd>A</kbd>/<kbd>D</kbd> or arrow keys | Move |
| <kbd>Space</kbd>/<kbd>W</kbd>/<kbd>Up</kbd> | Jump |
| <kbd>E</kbd> | Talk or interact (Stage 3: hold at a bush to search it) |
| <kbd>1</kbd>/<kbd>2</kbd>/<kbd>3</kbd> | Answer or choose (colors, offerings, potions) |
| <kbd>1</kbd>–<kbd>5</kbd> | Buy in the shop; <kbd>U</kbd> drinks the Malunggay Juice |
| <kbd>Enter</kbd>/<kbd>Space</kbd> | Advance a cutscene |
| <kbd>Esc</kbd> | Main menu |
| <kbd>F11</kbd> or <kbd>Alt</kbd>+<kbd>Enter</kbd> | Borderless full screen on/off (the window can also be resized; the game keeps its shape with black bars) |
| <kbd>F9</kbd> | Mute / unmute music and sound |

On the game-over screen, <kbd>R</kbd> retries the stage and <kbd>M</kbd> returns to the menu.

## 📁 Project structure

```
curseoftheforest/
├── src/                     LibGDX Gradle project
│   ├── core/                game code (package com.cupids.curseoftheforest)
│   │   ├── ForestGame, AssetLoader, AudioManager
│   │   ├── player/          Player, Inventory
│   │   ├── stages/          GameStage + 5 stages, StageTimer, TileMap, Checkpoint
│   │   ├── screens/         MainMenuScreen, GameOverScreen, CutScene, Hud, UiSkin (wooden UI frames)
│   │   ├── items/           Item, Weapon, Consumable, Accessory, Potion
│   │   ├── creatures/       Interactable, Creature + 6 creatures, GlowingBush, Torch
│   │   └── minigames/       Shop, InsufficientCoinsException, Riddle, PotionDuel, PotionType
│   ├── lwjgl3/              desktop launcher (Main)
│   └── assets/              maps/ (Tiled), images/ (ui/ holds the UI pieces; animated/ and parallax-v2/ the Blender sprites), audio/, fonts/
├── design/                  UI mockups and spec (design/ui-revamp/UI-SPEC.md), references, Blender export notes
├── docs/                    UML class diagram; readme/ holds the images used in this README
├── tools/                   font, audio and map generator scripts
├── screenshots/
├── CREDITS.md               fonts, art, audio and libraries
└── README.md
```

🧱 **Tiled maps must have:**

- a tile layer named `solid` (any tile there blocks movement);
- an object layer `coins` (rectangles);
- an object layer `markers` with rectangles named `spawn` and `exit`.

A stage may add its own named markers and object layers. Stage 2 (`palengke.tmx`) adds `tonyo` and `cave` markers and `torches` and `wakwak` (roost) layers. Stage 3 (`gubat.tmx`) adds a `tikbalang` marker and a `bushes` layer. Image layers are decorative only. See `src/assets/maps/test.tmx`.

## 🧑‍🤝‍🧑 Team members and roles

| Member | GitHub | Responsibilities |
|---|---|---|
| 👑 **Sir Jairus Matthew M. Baldesco** | [@sjmbaldesco](https://github.com/sjmbaldesco) | Main game class and screens, Player movement and stats, TileMap and collision, GameStage and stage transitions, StageTimer, Stage 3 (Tikbalang clue search). Coordinates tasks and deadlines. |
| 🛒 **Johndel M. Cuentas** | [@jdvoid](https://github.com/jdvoid) | Item hierarchy, Inventory, Shop, InsufficientCoinsException, item effects, Stage 1–2 creatures and mini-game logic. |
| 🎨 **Phebe A. De Galicia** | [@phiiibibii](https://github.com/phiiibibii) | Creature base, Stages 4–5 (Nuno, Riddle, Mangkukulam, PotionDuel), cutscenes and dialogue, HUD, AssetLoader, pixel art, input validation checks, UML, tests, README, presentation. |

👩‍🏫 **Instructor:** Ms. Fatime Marie Agdon ([@morepancakestacks](https://github.com/morepancakestacks)), OOP 101, CS-2103

## 🧩 OOP concepts demonstrated

<p align="center">
  <img src="docs/readme/class-hierarchy.png" alt="Class hierarchy: stages and screens, creatures and interactables, items, game and exceptions" width="100%">
</p>

<p align="center"><sub>📐 Full UML class diagram: <a href="docs/Curse-of-the-Forest-UML-Class-Diagram.pdf"><code>docs/Curse-of-the-Forest-UML-Class-Diagram.pdf</code></a></sub></p>

| Concept | Where |
|---|---|
| 🔒 **Encapsulation** | `Player` keeps stats and coins private; `changeCourage()`/`changeSanity()` clamp to 0..100 and `spendCoins()` rejects overspending. `Inventory.getAll()` returns a read-only list. `GlowingBush` hides its search progress and gives its clue piece only once. `StageTimer` owns its paused/running state. Shop item names live in one place (`Shop.AGIMAT`, ...). |
| 🧬 **Inheritance** | `ForestGame extends Game`; `GameStage`, `MainMenuScreen`, `GameOverScreen`, `CutScene` extend `ScreenAdapter`; five stages extend `GameStage`; `Weapon`/`Consumable`/`Accessory` extend `Item`; `Potion extends Consumable`; six creatures extend `Creature`. |
| 🎭 **Abstraction** | `GameStage`, `Item` and `Creature` are abstract; `Interactable` is an interface shared by creatures and `GlowingBush` (a bush is not a creature, but Dayo interacts with both the same way). |
| 🔀 **Polymorphism** | `ForestGame` holds the current stage as a `GameStage` and LibGDX calls `render()` on it; each stage overrides `init()`, `update()` and `handleInput()`, Stages 3 and 4 override the drain hooks `courageDrainPerSecond()`/`sanityDrainPerSecond()`, and Stage 4 overrides `isFailed()` so 0 Courage starts a vision instead of a game over. `Item.use()` and `Interactable.interact()` are overridden per class: Tonyo opens the shop, Nuno asks riddles, the Tikbalang starts the timer, a bush starts a search. |
| 🛡️ **Exception handling** | `AssetLoader` catches missing images and uses a placeholder; `Player.useItem()` rejects items not in the inventory; `InsufficientCoinsException` for the shop. |
| 📚 **Arrays and collections** | `TileMap` copies the Tiled `solid` layer into a `boolean[][]` for collision; arrays hold the Stage 1 color pattern and the Stage 3 clue; `ArrayList` for coins, inventory, shop stock, bushes, torches, the Wakwak swarm and the collected clue pieces. |

## 🧪 Testing

`./gradlew test` (from `src/`) runs **70 JUnit 5 tests** covering:

- ✅ player movement, collision and stats;
- ✅ the stage timer (including the paused Stage 3 clock);
- ✅ per-stage Courage/Sanity drain;
- ✅ Tiled map markers and the `gubat.tmx` map contract;
- ✅ bush searching with and without weapons, and the Tikbalang starting the timer;
- ✅ the dialogue box (typing, paging, questions that do not pause), fading notices and the game-over reason;
- ✅ full-screen scaling (16:9, 16:10 and ultrawide screens keep the game's shape);
- ✅ ambient effects (fireflies, falling leaves and cave dust stay on screen and blink within range, each stage gets its own mix);
- ✅ scenery art: the Blender parallax-v2 layers load first with the older art as fallback, and swaying grass and ferns grow only on top of ground tiles, the same way every time;
- ✅ Wakwak Cave torches (5 s burn, 10 s relight, light radius), the swarm's slowdown and retreat, the Rosary, and the cave map contract;
- ✅ the Agimat timer and Sanity shield, riddles and the Nuno's reset, Stage 4's fear vision, cutscenes and the potion duel (including a duel Dayo can lose).

Every stage was also smoke-run from the intro to the duel before release.

## 📸 Screenshots

| 🏠 Main menu | 🛒 Tonyo's shop |
|:---:|:---:|
| <img src="docs/readme/main-menu.png" alt="Main menu" width="100%"> | <img src="docs/readme/shop.png" alt="Duwende Tonyo's shop" width="100%"> |
| ⚗️ **Stage 5: Potion duel** | 💀 **Game over** |
| <img src="docs/readme/duel.png" alt="Stage 5 potion duel" width="100%"> | <img src="docs/readme/game-over.png" alt="Game over screen" width="100%"> |

<p align="center">
  <img src="docs/readme/the-end.png" alt="The End: credits screen" width="70%"><br>
  <sub>🌅 The End</sub>
</p>

More in-game captures are in [`screenshots/`](screenshots/), and each stage is shown in [The five stages](#%EF%B8%8F-the-five-stages).

## ⚠️ Known limitations

- Single player, desktop only, one ending; items change timers and difficulty, not the story.
- Simple tile collision, not Box2D; no slopes.
- Duwende Tonyo's shop opens only in Stage 2, so coins found in Stage 3's bushes count toward Dayo's total but cannot be spent.
- The proposal listed Charm and Sincerity (and the code had Resistance) as Dayo's stats; no stage needed them, so they were left out rather than added without a purpose.
- The potion duel is partly luck: the witch picks at random, so a full-health Dayo wins about 63% of duels (Retry restores his potions).

## 🚀 Future improvements

- 🛒 A second visit to Tonyo's shop so Stage 3 coins can be spent.
- 🎨 More hand-drawn decoration in the Tiled maps and animated sprites for every creature.
- 💾 A save system and a stage-select menu.

## 🤖 AI use

The instructor allows AI tools for this project. The team used AI coding assistants to help write, review and explain code. Every member is responsible for understanding and being able to explain the code in their part.

## 🙌 Contributors

See [Team members and roles](#-team-members-and-roles) and the commit history. Fonts, art, audio and libraries are credited in [`CREDITS.md`](CREDITS.md).

<p align="center">
  <img src="src/assets/images/ui/logo.png" alt="Curse of the Forest logo" width="220"><br>
  <sub>Made with ☕ and 🌲 by Team CUPIDS · BatStateU · CS-2103 · 2026</sub>
</p>
