// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.gui;

public interface ITextField extends ICustomGuiComponent
{
    int getWidth();
    
    int getHeight();
    
    ITextField setSize(final int p0, final int p1);
    
    String getText();
    
    ITextField setText(final String p0);
}
