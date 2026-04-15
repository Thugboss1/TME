// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.item;

public interface IItemScripted extends IItemStack
{
    boolean hasTexture(final int p0);
    
    String getTexture(final int p0);
    
    void setTexture(final int p0, final String p1);
    
    void setMaxStackSize(final int p0);
    
    double getDurabilityValue();
    
    void setDurabilityValue(final float p0);
    
    boolean getDurabilityShow();
    
    void setDurabilityShow(final boolean p0);
    
    int getDurabilityColor();
    
    void setDurabilityColor(final int p0);
    
    int getColor();
    
    void setColor(final int p0);
}
