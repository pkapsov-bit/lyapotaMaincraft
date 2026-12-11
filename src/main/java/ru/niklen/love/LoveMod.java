package ru.niklen.love;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(LoveMod.MOD_ID)
public class LoveMod {
    public static final String MOD_ID = "love";
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    private static final DeferredRegister<PaintingVariant> PAINTINGS = DeferredRegister.create(ForgeRegistries.PAINTING_VARIANTS, MOD_ID);

    public static final RegistryObject<PaintingVariant> LOVE_VARIANT = PAINTINGS.register("love", () -> new PaintingVariant(64, 64));
    public static final RegistryObject<Item> LOVE_PAINTING = ITEMS.register("love_painting", () -> new LovePaintingItem(new Item.Properties().stacksTo(16)));

    public LoveMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        PAINTINGS.register(bus);
        bus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) event.accept(LOVE_PAINTING);
    }
}
