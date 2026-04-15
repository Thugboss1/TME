// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.listbox;

import cofh.core.gui.element.ElementListBox;

public interface IListBoxElement
{
    int getHeight();
    
    int getWidth();
    
    Object getValue();
    
    void draw(final ElementListBox p0, final int p1, final int p2, final int p3, final int p4);
}
