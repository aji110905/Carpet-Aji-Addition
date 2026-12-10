package top.ajitech.carpetajiaddition.mixin.rules.noWanderingTraderDespawn;

import top.ajitech.carpetajiaddition.CarpetAjiAdditionRules;
//#if MC < 12111
import net.minecraft.world.entity.animal.horse.TraderLlama;
//#else
//$$ import net.minecraft.world.entity.animal.equine.TraderLlama;
//#endif
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TraderLlama.class)
public abstract class TraderLlamaMixin {
    @Inject(method = "maybeDespawn", at = @At("HEAD"), cancellable = true)
    private void noWanderingTraderDespawn(CallbackInfo ci) {
        if (CarpetAjiAdditionRules.NO_WANDERING_TRADER_DESPAWN.value()) {
            ci.cancel();
        }
    }
}
