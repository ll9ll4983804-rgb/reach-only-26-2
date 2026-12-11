package com.ayman.reachonly.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class ReachAttackMixin {
    private static final double REACH_DISTANCE = 4.5;

    @Inject(method = "entityInteractionRange", at = @At("RETURN"), cancellable = true)
    private void reachonly$overrideReach(CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(REACH_DISTANCE);
    }
}
