// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.gui;

public interface ITexturedRect extends ICustomGuiComponent
{
    String getTexture();
    
    ITexturedRect setTexture(final String p0);
    
    int getWidth();
    
    int getHeight();
    
    ITexturedRect setSize(final int p0, final int p1);
    
    float getScale();
    
    ITexturedRect setScale(final float p0);
    
    int getTextureX();
    
    int getTextureY();
    
    ITexturedRect setTextureOffset(final int p0, final int p1);
}
