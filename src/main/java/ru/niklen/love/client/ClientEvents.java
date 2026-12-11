package ru.niklen.love.client;

import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.niklen.love.LoveMod;

@Mod.EventBusSubscriber(modid = LoveMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientEvents {
    private ClientEvents() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // Наш рендер картин: рисует всё как ванильный + светящуюся гирлянду поверх картины "love"
        event.registerEntityRenderer(EntityType.PAINTING, LovePaintingRenderer::new);
    }
}
