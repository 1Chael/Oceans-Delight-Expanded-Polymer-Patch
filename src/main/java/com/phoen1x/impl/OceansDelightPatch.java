package com.phoen1x.impl;

import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import eu.pb4.polymer.resourcepack.extras.api.ResourcePackExtras;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OceansDelightPatch implements ModInitializer {
	public static final String MOD_ID = "oceansdelight-patch";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		PolymerResourcePackUtils.addModAssets(MOD_ID);
		PolymerResourcePackUtils.addModAssets("oceansdelight");
		ResourcePackExtras.forDefault().addBridgedModelsFolder(Identifier.fromNamespaceAndPath("oceansdelight", "block"));
	}
}
