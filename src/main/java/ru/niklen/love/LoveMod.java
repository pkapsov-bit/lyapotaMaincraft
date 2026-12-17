package ru.niklen.love;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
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
    private static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MOD_ID);

    public static final RegistryObject<PaintingVariant> LOVE_VARIANT = PAINTINGS.register("love", () -> new PaintingVariant(48, 48));
    public static final RegistryObject<EntityType<LovePainting>> LOVE_PAINTING_ENTITY = ENTITY_TYPES.register("love_painting",
            () -> EntityType.Builder.<LovePainting>of(LovePainting::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F).clientTrackingRange(10).updateInterval(Integer.MAX_VALUE)
                    .build("love:love_painting"));
    public static final RegistryObject<Item> LOVE_PAINTING = ITEMS.register("love_painting", () -> new LovePaintingItem(new Item.Properties().stacksTo(16)));

    public LoveMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        PAINTINGS.register(bus);
        ENTITY_TYPES.register(bus);
        bus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) event.accept(LOVE_PAINTING);
    }
}
