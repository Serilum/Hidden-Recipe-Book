package com.serilum.hiddenrecipebook;

import com.natamus.collective.services.Services;
import com.serilum.hiddenrecipebook.config.ConfigHandler;
import com.serilum.hiddenrecipebook.data.Variables;
import com.mojang.blaze3d.platform.InputConstants;

public class ModCommon {

	public static void init() {
		ConfigHandler.initConfig();
		load();
	}

	private static void load() {
		
	}

	public static void registerHotkeys() {
		Variables.hotkey = Services.REGISTERKEYMAPPING.registerKeyMapping("collective.hiddenrecipebook.key.togglebook", InputConstants.KEY_TAB,"key.categories.misc");
	}
}