package com.phoen1x.mixin;

import com.scouter.oceansdelight.creativetabs.ODTabs;
import eu.pb4.polymer.core.api.item.PolymerCreativeModeTabUtils;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ODTabs.class)
public class ODTabsMixin {
	@Redirect(method = "creativeModeTab", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Registry;register(Lnet/minecraft/core/Registry;Lnet/minecraft/resources/Identifier;Ljava/lang/Object;)Ljava/lang/Object;"))
	private static Object polymerify(Registry<?> registry, Identifier id, Object entry) {
		PolymerCreativeModeTabUtils.registerPolymerCreativeModeTab(id, (CreativeModeTab) entry);
		return entry;
	}
}
