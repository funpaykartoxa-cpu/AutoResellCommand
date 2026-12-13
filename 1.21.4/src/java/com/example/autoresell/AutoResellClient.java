package com.example.autoresell;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import org.lwjgl.glfw.GLFW;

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

	private KeyBinding toggleKey;
	private boolean enabled = true;

	private int ticks;
	private boolean firstSendPending = true;

	@Override
	public void onInitializeClient() {
		toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.autoresellcommand.toggle",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				"category.autoresellcommand"));
		ClientTickEvents.END_CLIENT_TICK.register(this::onEndTick);
	}

	private void onEndTick(MinecraftClient client) {
		while (toggleKey.wasPressed()) {
			enabled = !enabled;
			reset();
			if (client.player != null) {
				client.player.sendMessage(Text.translatable(
						enabled ? "message.autoresellcommand.enabled" : "message.autoresellcommand.disabled")
						.formatted(enabled ? Formatting.GREEN : Formatting.RED), true);
			}
		}

		if (!enabled) {
			reset();
			return;
		}

		if (client.player == null || client.world == null || client.getNetworkHandler() == null) {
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
		client.player.networkHandler.sendChatCommand(COMMAND);
	}

	private void reset() {
		ticks = 0;
		firstSendPending = true;
	}
}
