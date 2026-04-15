// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

public interface IGui
{
    int getID();
    
    void drawScreen(final int p0, final int p1);
    
    void updateScreen();
    
    boolean isActive();
}
