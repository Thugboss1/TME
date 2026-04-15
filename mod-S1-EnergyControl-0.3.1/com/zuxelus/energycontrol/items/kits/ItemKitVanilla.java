// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.api.ItemStackHelper;
import com.zuxelus.energycontrol.init.ModItems;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityBrewingStand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemKitVanilla extends ItemKitBase
{
    public ItemKitVanilla() {
        super(7, "kit_vanilla");
    }
    
    @Override
    public ItemStack getSensorCard(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityBrewingStand || te instanceof TileEntityFurnace) {
            final ItemStack newCard = new ItemStack(ModItems.itemCard, 1, 14);
            ItemStackHelper.setCoordinates(newCard, pos);
            return newCard;
        }
        return ItemStack.field_190927_a;
    }
}
