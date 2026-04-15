// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.gui;

public interface ITexturedButton extends IButton
{
    String getTexture();
    
    ITexturedButton setTexture(final String p0);
    
    int getTextureX();
    
    int getTextureY();
    
    ITexturedButton setTextureOffset(final int p0, final int p1);
}
