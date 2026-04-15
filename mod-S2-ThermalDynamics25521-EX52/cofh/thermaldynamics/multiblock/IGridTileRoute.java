// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.multiblock;

import cofh.thermaldynamics.duct.ConnectionType;

public interface IGridTileRoute<T extends IGridTileRoute<T, G>, G extends MultiBlockGrid<T>> extends IGridTile<T, G>
{
    int getWeight();
    
    boolean canStuffItem();
    
    boolean isOutput();
    
    int getMaxRange();
    
    ConnectionType getConnectionType(final byte p0);
    
    T getCachedTile(final byte p0);
    
    byte getStuffedSide();
    
    boolean acceptingStuff();
}
