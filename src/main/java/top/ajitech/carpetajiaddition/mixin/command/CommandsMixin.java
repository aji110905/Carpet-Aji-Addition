package top.ajitech.carpetajiaddition.mixin.command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
//#if MC < 260400
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
//#endif
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import top.ajitech.carpetajiaddition.command.CommandRegister;

@Mixin(Commands.class)
public class CommandsMixin {
    //#if MC < 260400
    @Shadow
    @Final
    private CommandDispatcher<CommandSourceStack> dispatcher;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void onInit(Commands.CommandSelection commandSelection, CommandBuildContext commandBuildContext, CallbackInfo ci) {
        CommandRegister.INSTANCE.register(dispatcher, commandBuildContext);
    }
    //#else
    //$$ @Inject(method = "registerVanillaCommands", at = @At("RETURN"))
    //$$ private static void onRegisterVanillaCommands(CommandDispatcher<CommandSourceStack> dispatcher, Commands.CommandSelection commandSelection, CommandBuildContext commandBuildContext, CallbackInfo ci) {
    //$$     CommandRegister.INSTANCE.register(dispatcher, commandBuildContext);
    //$$ }
    //#endif
}
