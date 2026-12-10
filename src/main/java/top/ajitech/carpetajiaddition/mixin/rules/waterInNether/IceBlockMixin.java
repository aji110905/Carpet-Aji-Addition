package top.ajitech.carpetajiaddition.mixin.rules.waterInNether;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import top.ajitech.carpetajiaddition.CarpetAjiAdditionRules;

import net.minecraft.core.BlockPos;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.block.IceBlock;

@Mixin(IceBlock.class)
public abstract class IceBlockMixin {
    @WrapOperation(
            method = "playerDestroy",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/attribute/EnvironmentAttributeSystem;getValue(Lnet/minecraft/world/attribute/EnvironmentAttribute;Lnet/minecraft/core/BlockPos;)Ljava/lang/Object;"
            )
    )
    private Object waterInNether(EnvironmentAttributeSystem instance, EnvironmentAttribute<?> attribute, BlockPos pos, Operation<Object> original) {
        if (CarpetAjiAdditionRules.WATER_IN_NETHER.value() && attribute == EnvironmentAttributes.WATER_EVAPORATES) {
            return Boolean.FALSE;
        }
        return original.call(instance, attribute, pos);
    }
}
