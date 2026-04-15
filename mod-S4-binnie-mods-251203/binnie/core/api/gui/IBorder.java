// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.gui;

public interface IBorder
{
    int getTop();
    
    int getBottom();
    
    int getLeft();
    
    int getRight();
    
    void setTop(final int p0);
    
    void setBottom(final int p0);
    
    void setLeft(final int p0);
    
    void setRight(final int p0);
    
    boolean isNonZero();
    
    IBorder add(final IBorder p0);
}
