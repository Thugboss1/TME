// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.tileentity;

public interface IReconfigurableSides
{
    boolean decrSide(final int p0);
    
    boolean incrSide(final int p0);
    
    boolean setSide(final int p0, final int p1);
    
    boolean resetSides();
    
    int getNumConfig(final int p0);
}
