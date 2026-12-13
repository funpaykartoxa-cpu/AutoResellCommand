# AutoResellCommand

A client-side Fabric mod that automatically sends `/ah resell` to chat — 5 seconds after joining a world and then every 70 seconds while you are in game.

No more having to remember about the auction in the middle of a fight, a build or a mining session: the mod does it for you.

---

## What the mod does

- **Sends `/ah resell` automatically** — 5 seconds after appearing in the world.
- **Repeats every 70 seconds** (1,400 game ticks) while the character is in the world.
- **Stays silent in menus and during loading** — the timer only runs in game.
- **Touches nothing extra** — doesn't open the auction, doesn't select lots, doesn't read the inventory or chat.
- **Toggle keybind** — assign one under `Options → Controls → AutoResellCommand` (unbound by default). The state is shown in chat.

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
3. Put `autoresellcommand-1.0.2.jar` into `.minecraft/mods`.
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

---

## Русский

Клиентский Fabric-мод, который сам отправляет `/ah resell` в чат — через 5 секунд после входа в мир и далее каждые 70 секунд, пока вы в игре.

Больше не нужно вспоминать про аукцион посреди боя, стройки или шахты: мод делает это за вас.

### Что делает мод

- **Отправляет `/ah resell` автоматически** — через 5 секунд после появления в мире.
- **Повторяет каждые 70 секунд** (1 400 игровых тиков), пока персонаж находится в мире.
- **Молчит в меню и на загрузке** — таймер работает только в игре.
- **Не трогает ничего лишнего** — не открывает аукцион, не выбирает лоты, не читает инвентарь и чат.
- **Кнопка включения/выключения** — назначается в `Настройки → Управление → AutoResellCommand` (по умолчанию не назначена). Состояние показывается в чате.

### Как это работает

| Шаг | Что происходит |
|---|---|
| 1 | Вы заходите в мир — таймер запускается |
| 2 | Через 5 секунд уходит первая команда `/ah resell` |
| 3 | Далее команда отправляется каждые 70 секунд |
| 4 | Вышли из мира — таймер сбрасывается и ждёт следующего входа |

Мод живёт полностью на клиенте: он просто отправляет обычную команду от вашего имени, как если бы вы ввели её в чат вручную.

### Зачем это нужно

На серверах с аукционом (AuctionHouse) лоты со временем снимаются с продажи. Регулярный `/ah resell` продлевает размещение, и товар не пропадает из списка, пока вы занимаетесь своими делами.

### Поддерживаемые версии

| Minecraft | Fabric Loader | Java |
|---|---|---|
| 1.21.4 | 0.16+ | 21+ |
| 1.21.11 | 0.16+ | 21+ |
| 26.3 | 0.16+ | 25 |

Скачайте jar, который соответствует вашей версии игры.

### Установка

1. Установите **Fabric Loader** для нужной версии Minecraft.
2. Скачайте **Fabric API** и положите его в папку `mods`.
3. Положите `autoresellcommand-1.0.2.jar` в `.minecraft/mods`.
4. Запустите игру и зайдите на сервер с командой `/ah resell`.

Мод клиентский — на сервер его ставить не нужно, и остальным игрокам он не мешает.

### Частые вопросы

**Нужен ли Fabric API?**
Да, мод использует его API событий клиента. Без Fabric API мод не загрузится.

**Можно ли изменить интервал?**
В текущей версии нет — 70 секунд зашиты в код специально, чтобы мод работал сразу после установки без конфига.

**Будет ли мод работать на любом сервере?**
Нет. Команда `/ah resell` есть только там, где установлен аукцион на AuctionHouse. На других серверах она вернёт ошибку — мод при этом продолжит работать как обычно.

**Мод что-то отправляет на сторонние серверы?**
Нет. Мод не имеет сетевого кода, кроме самой команды в чат Minecraft.

**Это читерство?**
Мод не обходит античит и не меняет поведение игры — он лишь повторяет команду, которую вы можете ввести сами. Но автоматизация может нарушать правила конкретного сервера: перед использованием проверьте правила.

### Дисклеймер

Автоматическая отправка команд может нарушать правила отдельных серверов. Используйте мод на свой риск и только там, где это разрешено.
