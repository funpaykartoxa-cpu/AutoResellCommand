## AutoResellCommand 1.0.1

**Исправлено:** после первой команды мод отправлял `/ah resell` каждые 5 секунд вместо 70.

Теперь таймер работает как задумано:

- первая отправка — через **5 секунд** после входа в мир;
- все следующие — строго каждые **70 секунд** (1 400 тиков);
- при выходе из мира таймер сбрасывается, и после следующего входа снова действует задержка 5 секунд.

Собрано для Minecraft **1.21.4**, **1.21.11** и **26.3**.

---

**Fixed:** after the first command the mod sent `/ah resell` every 5 seconds instead of 70.

The timer now works as intended:

- first send — 5 seconds after joining a world;
- all following sends — every 70 seconds (1,400 ticks);
- leaving the world resets the timer, and the next join waits 5 seconds again.

Built for Minecraft **1.21.4**, **1.21.11** and **26.3**.
