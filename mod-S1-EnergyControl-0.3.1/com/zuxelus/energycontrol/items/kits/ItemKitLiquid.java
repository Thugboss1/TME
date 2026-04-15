// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import com.zuxelus.energycontrol.init.ModItems;
import com.zuxelus.energycontrol.utils.FluidInfo;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemKitLiquid extends ItemKitSimple
{
    public ItemKitLiquid() {
        super(2, "kit_liquid");
    }
    
    @Override
    protected BlockPos getTargetCoordinates(final World world, final BlockPos pos, final ItemStack stack) {
        final FluidInfo tank = CrossModLoader.getTankAt(world, pos);
        if (tank != null) {
            return pos;
        }
        return null;
    }
    
    @Override
    protected ItemStack getItemCard() {
        return new ItemStack(ModItems.itemCard, 1, 2);
    }
}
