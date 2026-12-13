package com.example.autoresell;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

/**
 * Автоматически отправляет команду {@code /ah resell} в чат каждые 70 секунд,
 * пока клиент находится в мире.
 */
public final class AutoResellClient implements ClientModInitializer {
	private static final String COMMAND = "ah resell";
	private static final int INTERVAL_TICKS = 70 * 20;
	private static final int FIRST_DELAY_TICKS = 5 * 20;

	private int ticks;

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(this::onEndTick);
	}

	private void onEndTick(Minecraft minecraft) {
		if (minecraft.player == null || minecraft.level == null || minecraft.getConnection() == null) {
			ticks = 0;
			return;
		}

		ticks++;
		int delay = ticks == FIRST_DELAY_TICKS && ticks < INTERVAL_TICKS ? FIRST_DELAY_TICKS : INTERVAL_TICKS;

		if (ticks >= delay) {
			ticks = 0;
			minecraft.player.connection.sendCommand(COMMAND);
		}
	}
}
