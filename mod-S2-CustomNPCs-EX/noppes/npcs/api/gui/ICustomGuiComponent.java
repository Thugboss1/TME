// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.gui;

public interface ICustomGuiComponent
{
    int getID();
    
    ICustomGuiComponent setID(final int p0);
    
    int getPosX();
    
    int getPosY();
    
    ICustomGuiComponent setPos(final int p0, final int p1);
    
    boolean hasHoverText();
    
    String[] getHoverText();
    
    ICustomGuiComponent setHoverText(final String p0);
    
    ICustomGuiComponent setHoverText(final String[] p0);
}
