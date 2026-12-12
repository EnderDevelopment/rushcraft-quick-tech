# Rushcraft: Quick Tech — Minecraft Mod

Rushcraft: Quick Tech (in-game name Rush Protocol, mod id `rush_protocol`) is a fast-paced Fabric mod for Minecraft 1.21.11 that turns any tech-focused modpack or vanilla world into a compressed resource rush. It removes the slow vanilla grind, RPG classes, skill trees, and quest books, and replaces them with a single timed 72-minute real-time challenge: every player instantly receives a tech starter kit of iron, copper, redstone, coal, quartz, food, tools, and a blast furnace, automatic supply drops deliver circuit-friendly materials every five minutes, and escalating elite hostile waves of armored zombies, bow skeletons, and charged creepers pressure every player every ten minutes. It is built as the engine for a "three-day phase" style modpack: short, intense, resource-rich, and fun for multiplayer teams.

## Features

- `/rush start` (operator, permission level 2+) begins a 72-minute real-time run and gives every online player a starter kit: 32 iron ingots, 32 copper ingots, 32 redstone, 32 coal, 16 quartz, 32 bread, an iron pickaxe, an iron sword, and a blast furnace.
- Supply drops every 5 minutes deliver 16 iron ingots, 24 copper ingots, 24 redstone, 4 repeaters, and 2 ender pearls to every player.
- Elite waves every 10 minutes spawn near each player: a 40-health zombie in full diamond armor with a diamond sword whose attack damage grows each wave, a 30-health bow skeleton, and a charged creeper with an enlarged blast.
- `/rush stop` (operator) ends the current run and clears the timer.
- `/rush status` (all players) shows how many minutes remain.
- Server-wide chat announcements mark the start, every supply drop, every wave, and the final completion, so multiplayer teams can coordinate.

## Install

1. Install Minecraft 1.21.11 with Fabric Loader 0.20.1 or newer using the Fabric installer.
2. Add the matching Fabric API for Minecraft 1.21.11 to your `mods` folder.
3. Make sure Java 21 or newer is installed.
4. Place the built `rush_protocol-1.0.0.jar` in the `mods` folder of your Minecraft client (for singleplayer) or your server.
5. Launch the game or restart the server. The mod loads on both client and server; all commands run server-side.

## Use

1. Open a singleplayer world with cheats enabled, or join a server where you are an operator (permission level 2 or higher).
2. Run `/rush start`. Everyone online receives the starter kit and the 72-minute timer begins.
3. Play your tech build as normal: every 5 minutes a supply drop lands in every player's inventory, and every 10 minutes an elite wave spawns around each player.
4. Check the countdown at any time with `/rush status`.
5. End a run early with `/rush stop` (operators only).
6. When the timer reaches zero, the run completes automatically with a final announcement — lock in your tech build before the last wave hits.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/ff0dd541-5e1f-4524-8feb-10d6c51bb569?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=ff0dd541-5e1f-4524-8feb-10d6c51bb569
