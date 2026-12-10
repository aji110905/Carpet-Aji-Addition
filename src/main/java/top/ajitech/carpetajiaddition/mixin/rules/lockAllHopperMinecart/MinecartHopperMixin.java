package top.ajitech.carpetajiaddition.mixin.rules.lockAllHopperMinecart;

import top.ajitech.carpetajiaddition.CarpetAjiAdditionRules;
import net.minecraft.world.entity.vehicle.minecart.MinecartHopper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecartHopper.class)
public abstract class MinecartHopperMixin{
    @Inject(method = "isEnabled", at = @At("HEAD"), cancellable = true)
    private void isEnabled(CallbackInfoReturnable<Boolean> cir) {
        if (CarpetAjiAdditionRules.LOCK_ALL_HOPPER_MINECART.value()) {
            cir.setReturnValue(false);
        }
    }
}
