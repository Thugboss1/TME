// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.content;

@Deprecated
public class PopupMenu extends ContextMenu
{
    public PopupMenu(final int width, final int buttonHeight, final int space) {
        super(width, buttonHeight, space);
    }
    
    public void addChild(final PopupMenu menu) {
        super.addChild(menu);
    }
    
    public void removeChild(final PopupMenu menu) {
        super.removeChild(menu);
    }
}
