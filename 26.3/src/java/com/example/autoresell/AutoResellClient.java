package com.example.autoresell;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

/**
 * Автоматически отправляет команду {@code /ah resell} в чат каждые 70 секунд,
 * пока клиент находится в мире.
 *
 * Кнопка включения/выключения задаётся в «Управлении» (по умолчанию не назначена).
 */
public final class AutoResellClient implements ClientModInitializer {
	private static final String COMMAND = "ah resell";
	private static final int INTERVAL_TICKS = 70 * 20;
	private static final int FIRST_DELAY_TICKS = 5 * 20;

	private KeyMapping toggleKey;
	private boolean enabled = true;

	private int ticks;
	private boolean firstSendPending = true;

	@Override
	public void onInitializeClient() {
		toggleKey = new KeyMapping(
				"key.autoresellcommand.toggle",
				-1,
				KeyMapping.Category.MISC);
		ClientTickEvents.END_CLIENT_TICK.register(this::onEndTick);
	}

	private void onEndTick(Minecraft minecraft) {
		while (toggleKey.consumeClick()) {
			enabled = !enabled;
			reset();
			if (minecraft.player != null) {
				minecraft.player.sendSystemMessage(Component.translatable(
						enabled ? "message.autoresellcommand.enabled" : "message.autoresellcommand.disabled")
						.withStyle(enabled ? ChatFormatting.GREEN : ChatFormatting.RED));
			}
		}

		if (!enabled) {
			reset();
			return;
		}

		if (minecraft.player == null || minecraft.level == null || minecraft.getConnection() == null) {
			reset();
			return;
		}

		ticks++;

		int delay = firstSendPending ? FIRST_DELAY_TICKS : INTERVAL_TICKS;
		if (ticks < delay) {
			return;
		}

		ticks = 0;
		firstSendPending = false;
		minecraft.player.connection.sendCommand(COMMAND);
	}

	private void reset() {
		ticks = 0;
		firstSendPending = true;
	}
}
