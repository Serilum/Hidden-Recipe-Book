package com.serilum.hiddenrecipebook.util;

import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;

public class Util {
	public static boolean isRecipeBookScreen(Screen screen) {
		return screen instanceof RecipeUpdateListener;
	}

	public static ImageButton getRecipeBookButton(Screen screen) {
		for (GuiEventListener widget : screen.children()) {
			if (widget instanceof ImageButton imageButton && isRecipeBookButtonSized(imageButton)) {
				return imageButton;
			}
		}

		return null;
	}

	public static boolean isRecipeBookButtonSized(ImageButton imageButton) {
		return imageButton.getWidth() == 20 && imageButton.getHeight() == 18;
	}
}
