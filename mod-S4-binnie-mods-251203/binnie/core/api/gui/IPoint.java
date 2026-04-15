// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.gui;

public interface IPoint
{
    IPoint sub(final IPoint p0);
    
    IPoint sub(final int p0, final int p1);
    
    IPoint add(final IPoint p0);
    
    IPoint add(final int p0, final int p1);
    
    IPoint copy();
    
    int xPos();
    
    int yPos();
    
    boolean equals(final IPoint p0);
}
