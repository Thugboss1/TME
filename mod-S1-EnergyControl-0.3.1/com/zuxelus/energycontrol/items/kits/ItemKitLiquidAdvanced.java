// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import com.zuxelus.energycontrol.utils.FluidInfo;
import com.zuxelus.energycontrol.api.ItemStackHelper;
import com.zuxelus.energycontrol.init.ModItems;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemKitLiquidAdvanced extends ItemKitBase
{
    public ItemKitLiquidAdvanced() {
        super(3, "kit_liquid_advanced");
    }
    
    @Override
    public ItemStack getSensorCard(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final FluidInfo tank = CrossModLoader.getTankAt(world, pos);
        if (tank != null) {
            final ItemStack newCard = new ItemStack(ModItems.itemCard, 1, 3);
            ItemStackHelper.setCoordinates(newCard, pos);
            return newCard;
        }
        return ItemStack.field_190927_a;
    }
}
