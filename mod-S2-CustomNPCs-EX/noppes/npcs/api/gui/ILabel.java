// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.gui;

public interface ILabel extends ICustomGuiComponent
{
    String getText();
    
    ILabel setText(final String p0);
    
    int getWidth();
    
    int getHeight();
    
    ILabel setSize(final int p0, final int p1);
    
    int getColor();
    
    ILabel setColor(final int p0);
    
    float getScale();
    
    ILabel setScale(final float p0);
}
