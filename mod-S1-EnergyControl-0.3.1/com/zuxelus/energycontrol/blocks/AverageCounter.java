// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import com.zuxelus.energycontrol.tileentities.TileEntityAverageCounter;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import com.zuxelus.zlib.blocks.FacingBlock;

public class AverageCounter extends FacingBlock
{
    @Override
    protected TileEntityFacing createTileEntity() {
        return new TileEntityAverageCounter();
    }
    
    @Override
    protected int getBlockGuiId() {
        return 7;
    }
}
