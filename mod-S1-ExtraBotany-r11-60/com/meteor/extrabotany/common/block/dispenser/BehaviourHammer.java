// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.dispenser;

import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import com.meteor.extrabotany.common.block.tile.TilePedestal;
import com.meteor.extrabotany.api.item.IHammer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class BehaviourHammer extends BehaviorDefaultDispenseItem
{
    @Nonnull
    public ItemStack func_82487_b(final IBlockSource par1IBlockSource, final ItemStack stack) {
        final EnumFacing facing = (EnumFacing)par1IBlockSource.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
        final BlockPos pos = par1IBlockSource.func_180699_d().func_177972_a(facing);
        final World world = par1IBlockSource.func_82618_k();
        if (stack.func_77973_b() instanceof IHammer && world.func_175625_s(pos) instanceof TilePedestal) {
            final TilePedestal te = (TilePedestal)world.func_175625_s(pos);
            te.setStrikes(te.getStrikes() + Math.min(5, stack.func_77958_k() - stack.func_77952_i()));
            stack.func_77964_b(stack.func_77952_i() + 5);
            if (stack.func_77952_i() >= stack.func_77958_k()) {
                stack.func_190918_g(1);
            }
            world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187686_e, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat() * 0.2f + 1.0f, false);
            return stack;
        }
        return super.func_82487_b(par1IBlockSource, stack);
    }
}
