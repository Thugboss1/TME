// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import cofh.core.gui.GuiContainerCore;

public class ElementTextFieldLimited extends ElementTextField
{
    protected boolean includeVanilla;
    protected String filter;
    
    public ElementTextFieldLimited(final GuiContainerCore gui, final int posX, final int posY, final int width, final int height) {
        super(gui, posX, posY, width, height);
        this.includeVanilla = true;
    }
    
    public ElementTextFieldLimited(final GuiContainerCore gui, final int posX, final int posY, final int width, final int height, final short limit) {
        super(gui, posX, posY, width, height, limit);
        this.includeVanilla = true;
    }
    
    public ElementTextFieldLimited setFilter(final String pattern, final boolean includeVanilla) {
        this.filter = pattern;
        this.includeVanilla = includeVanilla;
        return this;
    }
    
    @Override
    public boolean isAllowedCharacter(final char charTyped) {
        return (!this.includeVanilla || super.isAllowedCharacter(charTyped)) && (this.filter == null || this.filter.indexOf(charTyped) >= 0);
    }
}
