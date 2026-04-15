// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraftforge.common.IPlantable;
import com.rwtema.extrautils2.backend.XUItemBlock;

public class ItemBlockPlantable extends XUItemBlock implements IPlantable
{
    IPlantable plantable;
    
    public ItemBlockPlantable(final Block block) {
        super(block);
        this.plantable = (IPlantable)block;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return this.plantable.getPlantType(world, pos);
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        return this.plantable.getPlant(world, pos);
    }
}
