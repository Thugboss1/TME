// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import com.zuxelus.zlib.tileentities.TileEntityFacing;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.tileentities.TileEntityIndustrialAlarm;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;

public class IndustrialAlarm extends HowlerAlarm
{
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityIndustrialAlarm)) {
            return 0;
        }
        return ((TileEntityIndustrialAlarm)te).lightLevel;
    }
    
    @Override
    protected TileEntityFacing createTileEntity() {
        return new TileEntityIndustrialAlarm();
    }
    
    @Override
    protected int getBlockGuiId() {
        return 1;
    }
}
