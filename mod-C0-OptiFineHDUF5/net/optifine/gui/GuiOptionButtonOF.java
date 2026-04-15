// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

public class GuiOptionButtonOF extends bjn implements IOptionControl
{
    private bid.a option;
    
    public GuiOptionButtonOF(final int id, final int x, final int y, final bid.a option, final String text) {
        super(id, x, y, option, text);
        this.option = null;
        this.option = option;
    }
    
    public bid.a getOption() {
        return this.option;
    }
}
