package com.phoen1x.impl.block;

import eu.pb4.factorytools.api.block.FactoryBlock;
import eu.pb4.factorytools.api.block.model.generic.BSMMParticleBlock;
import eu.pb4.factorytools.api.block.model.generic.BlockStateModel;
import eu.pb4.factorytools.api.virtualentity.BlockModel;
import eu.pb4.polymer.blocks.api.BlockModelType;
import eu.pb4.polymer.blocks.api.PolymerBlockResourceUtils;
import eu.pb4.polymer.blocks.api.PolymerTexturedBlock;
import eu.pb4.polymer.virtualentity.api.ElementHolder;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.function.BiFunction;

public record OceansDelightWaterloggableFactoryBlock(BlockState clientState, BlockState waterloggedClientState, boolean tick, BiFunction<BlockState, BlockPos, BlockModel> modelFunction) implements FactoryBlock, PolymerTexturedBlock, BSMMParticleBlock {
	public static final OceansDelightWaterloggableFactoryBlock CAMPFIRE = new OceansDelightWaterloggableFactoryBlock(
			PolymerBlockResourceUtils.requestEmpty(BlockModelType.CAMPFIRE),
			PolymerBlockResourceUtils.requestEmpty(BlockModelType.CAMPFIRE_WATERLOGGED), false, BlockStateModel::midRange);
	public static final OceansDelightWaterloggableFactoryBlock BARRIER = new OceansDelightWaterloggableFactoryBlock(
			Blocks.BARRIER.defaultBlockState(), Blocks.BARRIER.defaultBlockState(), false, BlockStateModel::longRange);

	@Override
	public BlockState getPolymerBlockState(BlockState state, PacketContext context) {
		return state.hasProperty(BlockStateProperties.WATERLOGGED) && state.getValue(BlockStateProperties.WATERLOGGED)
				? waterloggedClientState : clientState;
	}

	@Override
	public @Nullable ElementHolder createElementHolder(ServerLevel world, BlockPos pos, BlockState initialBlockState) {
		return this.modelFunction.apply(initialBlockState, pos);
	}

	@Override
	public boolean tickElementHolder(ServerLevel world, BlockPos pos, BlockState initialBlockState) {
		return this.tick;
	}

	public OceansDelightWaterloggableFactoryBlock withModel(BiFunction<BlockState, BlockPos, BlockModel> modelFunction) {
		return new OceansDelightWaterloggableFactoryBlock(this.clientState, this.waterloggedClientState, this.tick, modelFunction);
	}

	@Override
	public boolean isIgnoringBlockInteractionPlaySoundExceptedEntity(BlockState state, ServerPlayer player, InteractionHand hand, ItemStack stack, ServerLevel world, BlockHitResult blockHitResult) {
		return true;
	}
}
