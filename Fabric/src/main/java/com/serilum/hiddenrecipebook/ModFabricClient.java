package com.serilum.hiddenrecipebook;

import com.natamus.collective.check.ShouldLoadCheck;
import com.serilum.hiddenrecipebook.data.Variables;
import com.serilum.hiddenrecipebook.events.BookGUIEvent;
import com.serilum.hiddenrecipebook.util.Reference;
import com.serilum.hiddenrecipebook.util.Util;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public class ModFabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() { 
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		registerEvents();
	}
	
	private void registerEvents() {
		ModCommon.registerHotkeys();

		ClientTickEvents.END_CLIENT_TICK.register((Minecraft client) -> {
			BookGUIEvent.onClientTick(client);
		});

		ScreenEvents.AFTER_INIT.register((Minecraft client, Screen screen, int scaledWidth, int scaledHeight) -> {
			BookGUIEvent.onGUIScreen(client, screen, scaledWidth, scaledHeight);

			if (Util.isRecipeBookScreen(screen)) {
				ScreenKeyboardEvents.afterKeyPress(screen).register((Screen eventScreen, int key, int scancode, int modifiers) -> {
					if (Variables.hotkey.matches(key, scancode)) {
						BookGUIEvent.onHotkeyPress();
					}
				});
			}
		});
	}
}
