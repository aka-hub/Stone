package dev.erudites.template.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    @Inject(
        method = "loadWorld(Lnet/minecraft/client/multiplayer/WorldClient;)V",
        at = @At("TAIL")
    )
    private void injectLoadWorld(WorldClient worldClient, CallbackInfo ci) {
        // Your injection code here
    }
}
