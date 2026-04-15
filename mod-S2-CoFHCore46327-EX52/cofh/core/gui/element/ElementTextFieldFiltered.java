// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import java.util.regex.Pattern;
import cofh.core.gui.GuiContainerCore;
import java.util.regex.Matcher;
import cofh.core.util.CharacterSingleton;

public class ElementTextFieldFiltered extends ElementTextField
{
    protected boolean includeVanilla;
    protected CharacterSingleton seq;
    protected Matcher filter;
    
    public ElementTextFieldFiltered(final GuiContainerCore gui, final int posX, final int posY, final int width, final int height) {
        super(gui, posX, posY, width, height);
        this.includeVanilla = true;
        this.seq = new CharacterSingleton();
    }
    
    public ElementTextFieldFiltered(final GuiContainerCore gui, final int posX, final int posY, final int width, final int height, final short limit) {
        super(gui, posX, posY, width, height, limit);
        this.includeVanilla = true;
        this.seq = new CharacterSingleton();
    }
    
    public ElementTextFieldFiltered setFilter(final Pattern pattern, final boolean includeVanilla) {
        this.filter = pattern.matcher(this.seq);
        this.includeVanilla = includeVanilla;
        return this;
    }
    
    @Override
    public boolean isAllowedCharacter(final char charTyped) {
        this.seq.character = charTyped;
        return (!this.includeVanilla || super.isAllowedCharacter(charTyped)) && (this.filter == null || this.filter.reset().matches());
    }
}
