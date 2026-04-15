// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.tileentity;

public interface IReconfigurableFacing
{
    int getFacing();
    
    boolean allowYAxisFacing();
    
    boolean rotateBlock();
    
    boolean setFacing(final int p0, final boolean p1);
}
