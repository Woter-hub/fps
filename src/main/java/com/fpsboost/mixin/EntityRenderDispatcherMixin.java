package com.fpsboost.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {
    // Сущности дальше 48 блоков не проходят в отрисовку вовсе (48 * 48 = 2304)
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void fpsboost$cullFarEntities(Entity entity, double x, double y, double z,
                                          float partialTick, PoseStack poseStack,
                                          MultiBufferSource buffer, int packedLight,
                                          CallbackInfo ci) {
        if (x * x + y * y + z * z > 2304.0) {
            ci.cancel();
        }
    }
}
