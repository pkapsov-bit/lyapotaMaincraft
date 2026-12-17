package ru.niklen.love;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.Painting;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class LovePainting extends Painting {
    public LovePainting(EntityType<? extends Painting> type, Level level) {
        super(type, level);
    }

    public LovePainting(Level level, BlockPos pos, Direction direction, Holder<PaintingVariant> variant) {
        this(LoveMod.LOVE_PAINTING_ENTITY.get(), level);
        setVariant(variant);
        setDirection(direction);
        setPos(pos.getX(), pos.getY(), pos.getZ());
    }

    @Override
    public void dropItem(Entity breaker) {
        if (level().getGameRules().getBoolean(net.minecraft.world.level.GameRules.RULE_DOENTITYDROPS)) {
            spawnAtLocation(new ItemStack(LoveMod.LOVE_PAINTING.get()));
        }
    }
}
