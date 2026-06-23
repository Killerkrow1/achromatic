package net.killerkrow.achromatic;

import net.fabricmc.api.ModInitializer;

import net.killerkrow.achromatic.utils.ModItemGroups;
import net.killerkrow.achromatic.utils.ModItems;
import net.killerkrow.achromatic.effects.ModStatusEffects;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Achromatic implements ModInitializer {
	public static final String MOD_ID = "achromatic";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModItemGroups.registerItemGroups();
		ModStatusEffects.initialize();
	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
