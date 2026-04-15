// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemKitEnergy extends ItemKitBase
{
    public ItemKitEnergy() {
        super(0, "kit_energy");
    }
    
    @Override
    public ItemStack getSensorCard(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        return CrossModLoader.getEnergyCard(world, pos);
    }
}
