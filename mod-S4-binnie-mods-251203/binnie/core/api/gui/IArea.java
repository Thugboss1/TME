// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.gui;

public interface IArea
{
    IPoint pos();
    
    IPoint getPosition();
    
    void setPosition(final IPoint p0);
    
    IPoint size();
    
    IPoint getSize();
    
    void setSize(final IPoint p0);
    
    boolean contains(final IPoint p0);
    
    int xPos();
    
    int yPos();
    
    int width();
    
    int height();
    
    void setXPos(final int p0);
    
    void setYPos(final int p0);
    
    void setWidth(final int p0);
    
    void setHeight(final int p0);
    
    IArea inset(final IBorder p0);
    
    IArea outset(final int p0);
    
    IArea outset(final IBorder p0);
    
    IArea inset(final int p0);
    
    IArea shift(final int p0, final int p1);
}
