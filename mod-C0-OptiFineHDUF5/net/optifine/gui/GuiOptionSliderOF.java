// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

public class GuiOptionSliderOF extends bjs implements IOptionControl
{
    private bid.a option;
    
    public GuiOptionSliderOF(final int id, final int x, final int y, final bid.a option) {
        super(id, x, y, option);
        this.option = null;
        this.option = option;
    }
    
    public bid.a getOption() {
        return this.option;
    }
}
