# <img src="https://github.com/TravikSkoot/screenshot-folder-opener/blob/master/src/main/resources/assets/screenshotfolderopener/icon.png?raw=true" alt="Mod Icon" width="32"/> Screenshot Folder Opener

Skip the folder hunt. Right-click a screenshot in chat to open its folder with the file already selected.

## The problem

After taking a screenshot, getting to the file means opening the game directory, then `screenshots`, and scrolling until you find the right one. That is a lot of clicking for something you do all the time.

## What it does

Every screenshot message in chat is clickable. **Right-click the one you want** and your file explorer opens straight in the screenshots folder, with exactly that file already selected. No manual navigating, no searching, no detour through the game directory.

Your normal left-click still opens the image itself, exactly like vanilla. The mod only adds a shortcut to the folder.

<img src="https://github.com/TravikSkoot/screenshot-folder-opener/blob/master/docs/images/demo.gif?raw=true" alt="Demo: Right-clicking on the screenshot name opens the folder" width="500"/>

## Client-side only

This mod runs entirely on your client. You do **not** need to install it on a server, and it works on any server, including vanilla ones. Servers never see or need the mod.

## Features

- Jump directly to your screenshots folder from any screenshot message
- The file you right-clicked is selected for you automatically
- Tooltip on the message explains both click actions
- Fully client-side, no server installation required

## Supported languages

The tooltip and the Mod Menu description are translated into 17 languages:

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

Spotted a mistake or want to add your language? Translations live in `src/main/resources/assets/screenshotfolderopener/lang/`. Pull requests are welcome, see the [Contributing Guide](docs/CONTRIBUTING.md).

## Compatibility

- Fabric Loader
- Client-side only
- Safe on vanilla and modded servers alike

## Community

- [License](LICENSE)
- [Code of Conduct](docs/CODE_OF_CONDUCT.md)
- [Contributing Guide](docs/CONTRIBUTING.md)
- [Security Policy](docs/SECURITY.md)