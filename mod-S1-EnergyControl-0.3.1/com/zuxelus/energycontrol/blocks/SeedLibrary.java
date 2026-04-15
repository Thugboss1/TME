// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import com.zuxelus.energycontrol.tileentities.TileEntitySeedLibrary;
import com.zuxelus.zlib.tileentities.TileEntityFacing;

public class SeedLibrary extends FacingHorizontalActiveEC
{
    public TileEntityFacing createTileEntity(final int meta) {
        return new TileEntitySeedLibrary();
    }
    
    @Override
    protected int getBlockGuiId() {
        return 16;
    }
}
