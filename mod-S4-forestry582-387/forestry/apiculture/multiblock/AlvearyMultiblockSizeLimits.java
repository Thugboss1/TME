// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import forestry.core.multiblock.IMultiblockSizeLimits;

class AlvearyMultiblockSizeLimits implements IMultiblockSizeLimits
{
    public static final AlvearyMultiblockSizeLimits instance;
    
    private AlvearyMultiblockSizeLimits() {
    }
    
    @Override
    public int getMinimumNumberOfBlocksForAssembledMachine() {
        return 27;
    }
    
    @Override
    public int getMaximumXSize() {
        return 3;
    }
    
    @Override
    public int getMaximumZSize() {
        return 3;
    }
    
    @Override
    public int getMaximumYSize() {
        return 3;
    }
    
    @Override
    public int getMinimumXSize() {
        return 3;
    }
    
    @Override
    public int getMinimumYSize() {
        return 3;
    }
    
    @Override
    public int getMinimumZSize() {
        return 3;
    }
    
    static {
        instance = new AlvearyMultiblockSizeLimits();
    }
}
