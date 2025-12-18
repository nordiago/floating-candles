package com.nordiago.floating_candles.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelReader;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(CandleBlock.class)
public class CandleBlockMixin {

    @Inject(method = "canSurvive", at = @At("HEAD"), cancellable = true)
    protected void onCanSurvive(BlockState state, LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> info) {
        // Skip the vanilla check for Block.sideCoversSmallSquare()
        info.setReturnValue(true);
   }
}
