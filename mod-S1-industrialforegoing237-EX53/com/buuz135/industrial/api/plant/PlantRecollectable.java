// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.plant;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.registries.IForgeRegistryEntry;

public abstract class PlantRecollectable extends IForgeRegistryEntry.Impl<PlantRecollectable>
{
    public PlantRecollectable(final String name) {
        this.setRegistryName(name);
    }
    
    public abstract boolean canBeHarvested(final World p0, final BlockPos p1, final IBlockState p2);
    
    public abstract List<ItemStack> doHarvestOperation(final World p0, final BlockPos p1, final IBlockState p2);
    
    public List<ItemStack> doHarvestOperation(final World world, final BlockPos pos, final IBlockState blockState, final Object... extras) {
        return this.doHarvestOperation(world, pos, blockState);
    }
    
    public abstract boolean shouldCheckNextPlant(final World p0, final BlockPos p1, final IBlockState p2);
    
    public int getPriority() {
        return -1;
    }
    
    public List<String> getRecollectablesNames() {
        return new ArrayList<String>();
    }
    
    public Type getRecollectableType() {
        return Type.PLANT;
    }
    
    public enum Type
    {
        TREE, 
        PLANT, 
        ANY;
    }
}
