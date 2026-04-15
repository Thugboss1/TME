// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.gui;

public interface IScroll extends ICustomGuiComponent
{
    int getWidth();
    
    int getHeight();
    
    IScroll setSize(final int p0, final int p1);
    
    String[] getList();
    
    IScroll setList(final String[] p0);
    
    int getDefaultSelection();
    
    IScroll setDefaultSelection(final int p0);
    
    boolean isMultiSelect();
    
    IScroll setMultiSelect(final boolean p0);
}
