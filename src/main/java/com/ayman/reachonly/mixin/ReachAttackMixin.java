package com.ayman.reachonly.mixin;

import com.ayman.reachonly.ReachOnlyMod;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class ReachAttackMixin {

    // تأكد من تطابق اسم الدالة مع كلاس Player في إصدار 26.2 عند البناء
    @Inject(method = "entityInteractionRange", at = @At("RETURN"), cancellable = true)
    private void reachonly$overrideReach(CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(ReachOnlyMod.getReachDistance());
    }
}
