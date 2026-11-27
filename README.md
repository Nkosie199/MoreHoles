# More Holes

Molly the mole has one power: digging. Survive as many days as you can, made with [libGDX](https://libgdx.com/). It
runs in a browser and on a desktop.

**Play it:** https://nkosie199.github.io/MoreHoles/ (rebuilt and published by GitHub on every push to `master`, see
`.github/workflows/web.yml`).

## How it plays

- **Air.** Tunnels joined to a hole in the surface have air; the rest go stale (drawn darker). Without air Molly's
  air bar empties and then she suffocates.
- **Snakes** slither in through open holes and hunt Molly through the tunnels. They can't dig, so packing dirt into a
  tunnel walls them out.
- **Humans** walk across the surface and fill in every hole they pass.
- **Food.** Grubs turn up on the surface and feed and heal Molly, but out there **birds** dive at her.
- **Days.** Each day lasts 45 seconds. Like Tetris levels, every new day sends more and faster snakes, humans and
  birds, makes Molly hungrier, and is worth more points.

Holes are the whole game: Molly needs them to breathe and eat, and every hole is a way in for snakes.

## Screens

- **Menu**: Molly, Play, How to play, Settings, and the best score on this device.
- **How to play**: the goal, and every on-screen button next to the keys that do the same.
- **Settings** (saved in the browser): on-screen buttons (Auto shows them on touch screens, Always, Off) and speed
  (Gentle slows the whole world down, Normal).
- **Pause** (the pause button at the top right, P or Esc, or leaving the tab): Keep playing, Start again, Menu.
- **Game over**: what got Molly, the day and score, "New best!" when it is one, Dig again and Menu.

## Controls

| | Keyboard | On-screen buttons | Touching the field |
|---|---|---|---|
| Move, and dig by moving into soil | Arrows or WASD (hold) | Arrow pad (hold) | Hold where Molly should go |
| Pack dirt into the tunnel behind Molly | Space or E | Pack dirt | Tap Molly |
| Pause | P or Esc | Pause (top right) | |
| Menus | Up / Down to choose, Enter or Space to pick, Esc to go back | Tap | |

The arrow pad and Pack dirt sit under the game when the phone is upright, and either side of it when it is sideways,
so fingers never cover the field. Several fingers work at once. Molly earns one dirt per tile dug and can carry five.

## Platforms

- **Browser** (what LuckyB players get): fills the window and keeps the game's shape. On a desktop browser, click the
  game once so it gets the keyboard.
- **Desktop** (Windows, macOS, Linux): a 640x640 window.

## Build and run

- Desktop: `gradlew lwjgl3:run` (Windows: `gradlew.bat lwjgl3:run`).
- Browser: `gradlew html:dist` builds into `html/build/dist`; serve it, e.g.
  `python -m http.server 8090 --directory html/build/dist`, then open http://localhost:8090.
- Tests: `gradlew core:test` checks the game rules in `core/src/main/java/com/mygdx/moreholes/world`.

## Deploy

Every push to `master` runs `.github/workflows/web.yml`, which builds the browser version and pushes it to the
`gh-pages` branch. GitHub Pages serves it at https://nkosie199.github.io/MoreHoles/ once Pages is turned on in the
repo's Settings → Pages (deploy from branch `gh-pages`, `/ (root)`).

**Put it on LuckyB:** Profile → Publish a Game, Launch Mode **New Tab**, the link above as Launch URL, 1 COA. The full
process is in LuckyB's `docs/HOST_YOUR_GAME.md`.

## Code

- `core/.../world`: the rules, with no drawing (`World` ties together `Burrow`, `Molly`, `Snake`, `Human`, `Bird`,
  `Food`, `DayClock` and `Difficulty`).
- `core/.../view`: draws a `World`.
- `core/...`: the screens (`MenuScreen`, `PlayScreen`), layout and controls.
- `core/.../ui`: buttons, menus, How to play and Settings screens, shared with Stack Attack.
- `lwjgl3`: desktop launcher. `html`: browser launcher (GWT).
