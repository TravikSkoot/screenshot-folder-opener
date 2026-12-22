# <img src="https://raw.githubusercontent.com/TravikSkoot/screenshot-folder-opener/refs/heads/main/src/main/resources/assets/icon.png" alt="Screenshot Folder Opener icon" width="32"/> Screenshot Folder Opener

Skip the folder hunt. Right-click a screenshot in chat to open its folder with the file already selected.

[![License](https://img.shields.io/github/license/TravikSkoot/screenshot-folder-opener)](LICENSE)
[![Modrinth](https://img.shields.io/modrinth/dt/screenshot-folder-opener?logo=modrinth&label=Modrinth)](https://modrinth.com/mod/screenshot-folder-opener)
[![CurseForge](https://img.shields.io/curseforge/dt/1893508?logo=curseforge&label=CurseForge)](https://www.curseforge.com/minecraft/mc-mods/screenshot-folder-opener)

<img src="https://raw.githubusercontent.com/TravikSkoot/screenshot-folder-opener/refs/heads/main/docs/media/demo.gif" alt="Demo: Right-clicking on the screenshot name opens the folder" width="500"/>

## The problem

After taking a screenshot, getting to the file means opening the game directory, then `screenshots`, and scrolling until you find the right one. That is a lot of clicking for something you do all the time.

## What it does

Every screenshot message in chat is clickable. **Right-click the one you want** and your file explorer opens straight in the screenshots folder, with exactly that file already selected.

Your normal left-click still opens the image itself, exactly like vanilla. The mod only adds a shortcut to the folder.

<img src="https://raw.githubusercontent.com/TravikSkoot/screenshot-folder-opener/refs/heads/main/docs/media/tooltip.png" alt="Tooltip explaining both click actions" width="500"/>

## Client-side only

This mod runs entirely on your client. You do **not** need to install it on a server, and it works on any server, including vanilla ones. Servers never see or need the mod.

## Requirements

- Minecraft with Fabric Loader or NeoForge, matching a version in the table below
- Java version required by your Minecraft version
- Fabric API (Fabric only)

## Download

- [Modrinth](https://modrinth.com/mod/screenshot-folder-opener)
- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/screenshot-folder-opener)

Source code is available on [GitHub](https://github.com/TravikSkoot/screenshot-folder-opener).

## Features

- Jump directly to your screenshots folder from any screenshot message
- The file you right-clicked is selected for you automatically
- Tooltip on the message explains both click actions
- Fully client-side, no server installation required

## Compatibility

| Minecraft | Fabric | NeoForge |
|-----------|:------:|:--------:|
| 26.4.x    |   ✅   |    ✅    |
| 26.3      |   ✅   |    ✅    |
| 26.2      |   ✅   |    ✅    |
| 26.1.x    |   ✅   |    ✅    |

- **Other mods:** Mods that change the chat or the screenshot message may interfere with the right-click action. Please report conflicts on the [issue tracker](https://github.com/TravikSkoot/screenshot-folder-opener/issues).
- **Operating systems:** Tested on Windows and macOS. The folder opens with the screenshot already selected.
## FAQ

**Does it work with screenshots from other mods?**
It reacts to the standard screenshot chat message. If another mod replaces that message, the right-click may not work.

**Does it change where screenshots are saved?**
No. Your screenshots stay in the standard `screenshots` folder.

## Supported languages

The tooltip and the Mod Menu description are translated into 17 languages.

<details>
<summary>Show all languages</summary>

| Language              | Code    |
|-----------------------|---------|
| English (US)          | `en_us` |
| German                | `de_de` |
| French                | `fr_fr` |
| Spanish               | `es_es` |
| Italian               | `it_it` |
| Portuguese (Brazil)   | `pt_br` |
| Dutch                 | `nl_nl` |
| Polish                | `pl_pl` |
| Russian               | `ru_ru` |
| Ukrainian             | `uk_ua` |
| Turkish               | `tr_tr` |
| Swedish               | `sv_se` |
| Czech                 | `cs_cz` |
| Japanese              | `ja_jp` |
| Korean                | `ko_kr` |
| Chinese (Simplified)  | `zh_cn` |
| Chinese (Traditional) | `zh_tw` |

</details>

Spotted a mistake or want to add your language? Translations live in `src/main/resources/assets/screenshotfolderopener/lang/`. Pull requests are welcome, see the [Contributing Guide](docs/CONTRIBUTING.md).

## Community

- [License (MIT)](LICENSE)
- [Code of Conduct](docs/CODE_OF_CONDUCT.md)
- [Contributing Guide](docs/CONTRIBUTING.md)
- [Security Policy](docs/SECURITY.md)
