// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import com.zuxelus.energycontrol.tileentities.TileEntitySeedAnalyzer;
import com.zuxelus.zlib.tileentities.TileEntityFacing;

public class SeedAnalyzer extends FacingHorizontalActiveEC
{
    public TileEntityFacing createTileEntity(final int meta) {
        return new TileEntitySeedAnalyzer();
    }
    
    @Override
    protected int getBlockGuiId() {
        return 15;
    }
}
