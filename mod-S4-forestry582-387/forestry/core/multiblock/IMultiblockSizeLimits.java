// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

public interface IMultiblockSizeLimits
{
    int getMinimumNumberOfBlocksForAssembledMachine();
    
    int getMaximumXSize();
    
    int getMaximumZSize();
    
    int getMaximumYSize();
    
    int getMinimumXSize();
    
    int getMinimumYSize();
    
    int getMinimumZSize();
}
