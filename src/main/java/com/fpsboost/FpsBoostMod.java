package com.fpsboost;

import net.minecraft.client.CloudStatus;
import net.minecraft.client.GraphicsStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(FpsBoostMod.MODID)
public class FpsBoostMod {
    public static final String MODID = "fpsboost";
    private static boolean applied = false;

    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
    public static class ClientEvents {
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.START || applied) return;
            applied = true;

            Minecraft mc = Minecraft.getInstance();

            mc.options.particles().set(ParticleStatus.MINIMAL);
            mc.options.graphicsMode().set(GraphicsStatus.FAST);
            mc.options.ambientOcclusion().set(false);
            mc.options.entityShadows().set(false);
            mc.options.entityDistanceScaling().set(0.75);
            mc.options.mipmapLevels().set(0);
            mc.options.cloudStatus().set(CloudStatus.OFF);
            mc.options.biomeBlendRadius().set(0);
            mc.options.renderDistance().set(8);
            mc.options.simulationDistance().set(5);
            mc.options.save();
        }
    }
}
