// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import com.zuxelus.energycontrol.init.ModItems;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.tileentities.TileEntityAverageCounter;
import com.zuxelus.energycontrol.tileentities.TileEntityEnergyCounter;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemKitCounter extends ItemKitSimple
{
    public ItemKitCounter() {
        super(1, "kit_counter");
    }
    
    @Override
    protected BlockPos getTargetCoordinates(final World world, final BlockPos pos, final ItemStack stack) {
        final TileEntity entity = world.func_175625_s(pos);
        if (entity instanceof TileEntityEnergyCounter || entity instanceof TileEntityAverageCounter) {
            return pos;
        }
        return null;
    }
    
    @Override
    protected ItemStack getItemCard() {
        return new ItemStack(ModItems.itemCard, 1, 1);
    }
}
