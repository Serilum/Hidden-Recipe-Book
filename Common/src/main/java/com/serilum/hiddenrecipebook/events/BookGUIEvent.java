package com.serilum.hiddenrecipebook.events;

import com.natamus.collective.functions.MessageFunctions;
import com.serilum.hiddenrecipebook.config.ConfigHandler;
import com.serilum.hiddenrecipebook.data.Variables;
import com.serilum.hiddenrecipebook.util.Util;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.screens.Screen;

import java.util.Date;

public class BookGUIEvent {
	private static Date lastPress = null;
	private static ImageButton recipeBookButton = null;
	private static boolean showBook = !ConfigHandler.shouldHideRecipeBook;

	public static void onGUIScreen(Minecraft client, Screen screen, int scaledWidth, int scaledHeight) {
		if (!Util.isRecipeBookScreen(screen)) {
			return;
		}

		recipeBookButton = Util.getRecipeBookButton(screen);
		if (recipeBookButton == null) {
			return;
		}

		recipeBookButton.visible = showBook;
	}

	public static void onClientTick(Minecraft client) {
		if (client.screen != null) {
			return;
		}

		KeyMapping playerListKey = client.options.keyPlayerList;
		if (Variables.hotkey.isUnbound() || !Variables.hotkey.same(playerListKey)) {
			return;
		}

		playerListKey.setDown(Util.isKeyboardKeyHeld(client, playerListKey));
	}

	public static void onHotkeyPress() {
		if (!ConfigHandler.allowRecipeBookToggleHotkey) {
			return;
		}

		Minecraft mc = Minecraft.getInstance();
		if (!Util.isRecipeBookScreen(mc.screen)) {
			return;
		}

		if (mc.player != null) {
			Date now = new Date();
			if (lastPress != null) {
				long ms = (now.getTime()-lastPress.getTime());
				if (ms < 1000) {
					return;
				}
			}

			lastPress = now;

			String message;
			if (showBook) {
				showBook = false;
				message = "Now hiding recipe book button.";
			}
			else {
				showBook = true;
				message = "Now showing recipe book button.";
			}

			if (recipeBookButton != null) {
				recipeBookButton.visible = showBook;
			}

			if (ConfigHandler.showMessageOnRecipeBookToggle) {
				MessageFunctions.sendMessage(mc.player, message, ChatFormatting.DARK_GREEN);
			}
		}
	}
}
