package ru.niklen.love;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.decoration.Painting;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class LovePaintingItem extends Item {
    public LovePaintingItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide) return InteractionResult.SUCCESS;

        Direction direction = context.getClickedFace();
        BlockPos anchor = context.getClickedPos().relative(direction);
        Painting painting = new Painting(level, anchor, direction, LoveMod.LOVE_VARIANT.getHolder().orElseThrow());

        if (!painting.survives()) return InteractionResult.FAIL;
        level.addFreshEntity(painting);
        if (context.getPlayer() != null && !context.getPlayer().getAbilities().instabuild) {
            context.getItemInHand().shrink(1);
        }
        return InteractionResult.CONSUME;
    }
}
