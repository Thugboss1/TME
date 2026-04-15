// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import net.minecraft.client.gui.GuiScreen;

public class GuiSteppedSlider extends GuiAnalogeSlider
{
    public GuiSteppedSlider(final String name, final int x, final int y, final int width, final int height, final int value, final int min, final int max) {
        super(name, x, y, width, height, value, min, max);
    }
    
    @Override
    public String getTextByValue() {
        return (int)this.value + "";
    }
    
    @Override
    public String getTextfieldValue() {
        return (int)this.value + "";
    }
    
    @Override
    public boolean mouseScrolled(final int x, final int y, final int scrolled) {
        this.setValue(this.value + (GuiScreen.func_146271_m() ? 10 : 1) * ((scrolled > 0) ? 1 : -1));
        return true;
    }
    
    @Override
    public void mouseMove(final int posX, final int posY, final int button) {
        super.mouseMove(posX, posY, button);
        this.value = (int)this.value;
    }
    
    @Override
    public void setValue(final double value) {
        super.setValue((int)value);
    }
    
    @Override
    protected GuiTextfield createTextfield() {
        return super.createTextfield().setNumbersIncludingNegativeOnly();
    }
}
