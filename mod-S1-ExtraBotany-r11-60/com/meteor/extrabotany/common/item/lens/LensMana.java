// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.lens;

import vazkii.botania.api.recipe.RecipeManaInfusion;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import vazkii.botania.common.block.tile.mana.TilePool;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.lens.Lens;

public class LensMana extends Lens
{
    public void apply(final ItemStack stack, final BurstProperties props) {
        props.maxMana = 1000;
        props.motionModifier *= 0.5f;
        props.manaLossPerTick *= 2.0f;
    }
    
    public void updateBurst(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack) {
        if (entity.field_70170_p.field_72995_K) {
            return;
        }
        final World world = entity.field_70170_p;
        final int mana = burst.getMana();
        final IBlockState state = world.func_180495_p(burst.getBurstSourceBlockPos().func_177982_a(0, -1, 0));
        final AxisAlignedBB axis = new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70142_S, entity.field_70137_T, entity.field_70136_U).func_186662_g(1.0);
        final List<EntityItem> entities = entity.field_70170_p.func_72872_a((Class)EntityItem.class, axis);
        for (final EntityItem items : entities) {
            if (!items.func_174874_s()) {
                if (burst.isFake()) {
                    continue;
                }
                final ItemStack itemstack = items.func_92059_d();
                final RecipeManaInfusion recipe = TilePool.getMatchingRecipe(itemstack, state);
                if (recipe == null) {
                    continue;
                }
                final int manaToConsume = recipe.getManaToConsume();
                if (mana < manaToConsume) {
                    continue;
                }
                burst.setMana(mana - manaToConsume);
                itemstack.func_190918_g(1);
                final ItemStack output = recipe.getOutput().func_77946_l();
                final EntityItem outputItem = new EntityItem(world, items.field_70165_t + 0.5, items.field_70163_u + 0.5, items.field_70161_v + 0.5, output);
                outputItem.func_174867_a(30);
                world.func_72838_d((Entity)outputItem);
            }
        }
    }
}
