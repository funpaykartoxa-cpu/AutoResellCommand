# AutoResellCommand

A client-side Fabric mod that automatically sends `/ah resell` to chat — 5 seconds after joining a world and then every 70 seconds while you are in game.

No more having to remember about the auction in the middle of a fight, a build or a mining session: the mod does it for you.

---

## What the mod does

- **Sends `/ah resell` automatically** — 5 seconds after appearing in the world.
- **Repeats every 70 seconds** (1,400 game ticks) while the character is in the world.
- **Stays silent in menus and during loading** — the timer only runs in game.
- **Touches nothing extra** — doesn't open the auction, doesn't select lots, doesn't read the inventory or chat.
- **Requires no configuration** — install the mod, join the server, and it works.

## How it works

| Step | What happens |
|---|---|
| 1 | You join a world — the timer starts |
| 2 | After 5 seconds the first `/ah resell` command is sent |
| 3 | After that the command is sent every 70 seconds |
| 4 | You leave the world — the timer resets and waits for the next join |

The mod lives entirely on the client: it simply sends an ordinary command on your behalf, exactly as if you had typed it into chat manually.

## Why it's useful

On servers with an auction (AuctionHouse), lots are eventually taken off sale. A regular `/ah resell` extends the listing, and the item doesn't disappear from the list while you go about your business.

## Supported versions

| Minecraft | Fabric Loader | Java |
|---|---|---|
| 1.21.4 | 0.16+ | 21+ |
| 1.21.11 | 0.16+ | 21+ |
| 26.3 | 0.16+ | 25 |

Download the jar that matches your game version.

## Installation

1. Install **Fabric Loader** for the required Minecraft version.
2. Download **Fabric API** and put it in the `mods` folder.
3. Put `autoresellcommand-1.0.0.jar` into `.minecraft/mods`.
4. Launch the game and join a server that has the `/ah resell` command.

The mod is client-side — you don't need to install it on the server, and it doesn't interfere with other players.

## Frequently asked questions

**Is Fabric API required?**
Yes, the mod uses its client event API. Without Fabric API the mod will not load.

**Can the interval be changed?**
Not in the current version — 70 seconds is hardcoded on purpose so that the mod works right after installation without a config.

**Will the mod work on any server?**
No. The `/ah resell` command only exists where an auction based on AuctionHouse is installed. On other servers it will return an error — the mod will keep working as usual.

**Does the mod send anything to third-party servers?**
No. The mod has no networking code other than the command itself in Minecraft chat.

**Is this cheating?**
The mod doesn't bypass anticheat and doesn't change game behaviour — it merely repeats a command that you could type yourself. However, automation may violate the rules of a particular server: check the rules before use.

## Disclaimer

Automatic command sending may violate the rules of individual servers. Use the mod at your own risk and only where it is allowed.
