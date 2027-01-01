package com.phoen1x.mixin;

import com.phoen1x.impl.block.OceansDelightWaterloggableFactoryBlock;
import com.phoen1x.impl.item.OceansDelightPolyBaseItem;
import com.scouter.oceansdelight.OceansDelight;
import eu.pb4.factorytools.api.block.FactoryBlock;
import eu.pb4.factorytools.api.block.model.generic.BlockStateModelManager;
import eu.pb4.polymer.core.api.block.PolymerBlock;
import eu.pb4.polymer.core.api.item.PolymerItem;
import eu.pb4.polymer.virtualentity.api.BlockWithElementHolder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.phoen1x.impl.OceansDelightPatch.LOGGER;

@Mixin(OceansDelight.class)
public class OceansDelightMixin {
	@Inject(method = "onInitialize", at = @At("TAIL"))
	private void polymerify(CallbackInfo ci) {
		int blocks = 0;
		for (Block block : BuiltInRegistries.BLOCK) {
			Identifier id = BuiltInRegistries.BLOCK.getKey(block);
			if (!id.getNamespace().equals(OceansDelight.MODID)) {
				continue;
			}
			BlockStateModelManager.addBlock(id, block);
			FactoryBlock overlay = OceansDelightWaterloggableFactoryBlock.CAMPFIRE;
			PolymerBlock.registerOverlay(block, overlay);
			BlockWithElementHolder.registerOverlay(block, overlay);
			blocks++;
			LOGGER.info("Applied Polymer overlay to block {}", id);
		}

		int items = 0;
		for (var item : BuiltInRegistries.ITEM) {
			if (BuiltInRegistries.ITEM.getKey(item).getNamespace().equals(OceansDelight.MODID)) {
				PolymerItem.registerOverlay(item, new OceansDelightPolyBaseItem(item));
				items++;
			}
		}
		LOGGER.info("Applied Polymer overlays to {} blocks and {} items", blocks, items);
	}
}
