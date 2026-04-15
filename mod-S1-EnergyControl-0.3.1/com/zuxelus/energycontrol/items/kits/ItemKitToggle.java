// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.api.ItemStackHelper;
import com.zuxelus.energycontrol.init.ModItems;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemKitToggle extends ItemKitBase
{
    public ItemKitToggle() {
        super(6, "kit_toggle");
    }
    
    @Override
    public ItemStack getSensorCard(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (block == Blocks.field_150442_at || block == Blocks.field_150430_aB || block == Blocks.field_150471_bO) {
            final ItemStack newCard = new ItemStack(ModItems.itemCard, 1, 13);
            ItemStackHelper.setCoordinates(newCard, pos);
            return newCard;
        }
        return ItemStack.field_190927_a;
    }
}
