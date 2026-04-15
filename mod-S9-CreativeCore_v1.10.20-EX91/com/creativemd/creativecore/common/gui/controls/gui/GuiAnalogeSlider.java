// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import net.minecraft.init.SoundEvents;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiAnalogeSlider extends GuiControl
{
    public double maxValue;
    public double minValue;
    public double value;
    public boolean grabbedSlider;
    public int sliderWidth;
    protected GuiTextfield textfield;
    
    public GuiAnalogeSlider(final String name, final int x, final int y, final int width, final int height, final double value, final double minValue, final double maxValue) {
        super(name, x, y, width, height);
        this.sliderWidth = 4;
        this.textfield = null;
        this.marginWidth = 0;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.setValue(value);
    }
    
    public String getTextByValue() {
        return Math.round(this.value * 100.0) / 100.0f + "";
    }
    
    public String getTextfieldValue() {
        return this.getTextByValue();
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        final double percent = this.getPercentage();
        final int posX = (int)((this.width - (this.borderWidth * 2 + this.sliderWidth)) * percent);
        style.getFace(this).renderStyle(posX, 0, helper, 4, height);
        if (this.textfield != null) {
            this.textfield.renderControl(helper, 1.0f, this.getRect());
        }
        else {
            helper.drawStringWithShadow(this.getTextByValue(), width, height, -1);
        }
    }
    
    public double getPercentage() {
        return (this.value - this.minValue) / (this.maxValue - this.minValue);
    }
    
    @Override
    public boolean mousePressed(final int x, final int y, final int button) {
        if (button == 0) {
            if (this.textfield != null) {
                return this.textfield.mousePressed(x, y, button);
            }
            GuiControl.playSound(SoundEvents.field_187909_gi);
            return this.grabbedSlider = true;
        }
        else {
            if (button == 1) {
                this.grabbedSlider = false;
                this.textfield = this.createTextfield();
                this.textfield.focused = true;
                this.textfield.setCursorPosition(this.textfield.text.length());
                this.textfield.parent = this.parent;
                return true;
            }
            return false;
        }
    }
    
    protected GuiTextfield createTextfield() {
        return new GuiTextfield(this.getTextfieldValue(), 0, 0, this.width - this.getContentOffset() * 8, this.height - this.getContentOffset() * 8).setFloatOnly();
    }
    
    public void closeTextField() {
        final double value = this.value;
        try {
            this.setValue(Float.parseFloat(this.textfield.text));
            GuiControl.playSound(SoundEvents.field_187909_gi);
        }
        catch (final NumberFormatException e) {
            this.setValue(value);
        }
        this.textfield = null;
    }
    
    @Override
    public boolean onKeyPressed(final char character, final int key) {
        if (this.textfield == null) {
            return super.onKeyPressed(character, key);
        }
        if (key == 28) {
            this.closeTextField();
            return true;
        }
        return this.textfield.onKeyPressed(character, key);
    }
    
    public void setValue(final double value) {
        this.value = Math.max(this.minValue, value);
        this.value = Math.min(this.maxValue, this.value);
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
    
    @Override
    public void mouseMove(final int posX, final int posY, final int button) {
        if (this.grabbedSlider) {
            final int width = this.width - this.getContentOffset() * 2 - this.sliderWidth;
            if (posX < this.posX + this.getContentOffset()) {
                this.value = this.minValue;
            }
            else if (posX > this.posX + this.getContentOffset() + width + this.sliderWidth / 2) {
                this.value = this.maxValue;
            }
            else {
                final int mouseOffsetX = posX - this.posX - this.getContentOffset() - this.sliderWidth / 2;
                this.value = (float)(this.minValue + (float)((this.maxValue - this.minValue) * (mouseOffsetX / (float)width)));
            }
            this.setValue(this.value);
        }
    }
    
    @Override
    public void onLoseFocus() {
        if (this.textfield != null) {
            this.closeTextField();
        }
        super.onLoseFocus();
    }
    
    @Override
    public void mouseReleased(final int posX, final int posY, final int button) {
        if (this.grabbedSlider) {
            this.grabbedSlider = false;
        }
    }
}
