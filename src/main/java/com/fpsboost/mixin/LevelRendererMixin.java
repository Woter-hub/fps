package com.fpsboost.mixin;

import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    // Движок вообще не рисует дождь и снег
    @Inject(method = "renderSnowAndRain", at = @At("HEAD"), cancellable = true)
    private void fpsboost$noRain(CallbackInfo ci) {
        ci.cancel();
    }
}
