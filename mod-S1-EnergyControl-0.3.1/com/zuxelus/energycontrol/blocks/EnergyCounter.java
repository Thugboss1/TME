// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import com.zuxelus.energycontrol.tileentities.TileEntityEnergyCounter;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import com.zuxelus.zlib.blocks.FacingBlock;

public class EnergyCounter extends FacingBlock
{
    @Override
    protected TileEntityFacing createTileEntity() {
        return new TileEntityEnergyCounter();
    }
    
    @Override
    protected int getBlockGuiId() {
        return 6;
    }
}
