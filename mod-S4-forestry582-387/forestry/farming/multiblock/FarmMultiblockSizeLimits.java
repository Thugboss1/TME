// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.multiblock;

import forestry.core.multiblock.IMultiblockSizeLimits;

class FarmMultiblockSizeLimits implements IMultiblockSizeLimits
{
    public static final FarmMultiblockSizeLimits instance;
    
    private FarmMultiblockSizeLimits() {
    }
    
    @Override
    public int getMinimumNumberOfBlocksForAssembledMachine() {
        return 36;
    }
    
    @Override
    public int getMaximumXSize() {
        return 5;
    }
    
    @Override
    public int getMaximumZSize() {
        return 5;
    }
    
    @Override
    public int getMaximumYSize() {
        return 4;
    }
    
    @Override
    public int getMinimumXSize() {
        return 3;
    }
    
    @Override
    public int getMinimumZSize() {
        return 3;
    }
    
    @Override
    public int getMinimumYSize() {
        return 4;
    }
    
    static {
        instance = new FarmMultiblockSizeLimits();
    }
}
