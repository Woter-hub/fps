package com.fpsboost.mixin;

import net.minecraft.client.renderer.texture.TextureAtlas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TextureAtlas.class)
public class TextureAtlasMixin {
    // Анимации текстур (вода, лава, огонь) не пересчитываются каждый кадр
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void fpsboost$freezeAnimations(CallbackInfo ci) {
        ci.cancel();
    }
}
