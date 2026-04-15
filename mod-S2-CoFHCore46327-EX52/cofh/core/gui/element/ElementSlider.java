// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import net.minecraft.client.renderer.GlStateManager;
import cofh.core.gui.GuiColor;
import cofh.core.gui.GuiContainerCore;

public abstract class ElementSlider extends ElementBase
{
    protected int _value;
    protected int _valueMin;
    protected int _valueMax;
    protected int _sliderWidth;
    protected int _sliderHeight;
    protected boolean _isDragging;
    public int borderColor;
    public int backgroundColor;
    
    protected ElementSlider(final GuiContainerCore containerScreen, final int x, final int y, final int width, final int height, final int maxValue) {
        this(containerScreen, x, y, width, height, maxValue, 0);
    }
    
    protected ElementSlider(final GuiContainerCore containerScreen, final int x, final int y, final int width, final int height, final int maxValue, final int minValue) {
        super(containerScreen, x, y, width, height);
        this.borderColor = new GuiColor(120, 120, 120, 255).getColor();
        this.backgroundColor = new GuiColor(0, 0, 0, 255).getColor();
        this._valueMax = maxValue;
        this._valueMin = minValue;
    }
    
    public ElementSlider setColor(final int backgroundColor, final int borderColor) {
        this.borderColor = borderColor;
        this.backgroundColor = backgroundColor;
        return this;
    }
    
    public ElementSlider setSliderSize(final int width, final int height) {
        this._sliderWidth = width;
        this._sliderHeight = height;
        return this;
    }
    
    public ElementSlider setValue(int value) {
        value = Math.max(this._valueMin, Math.min(this._valueMax, value));
        if (value != this._value) {
            this.onValueChanged(this._value = value);
        }
        return this;
    }
    
    public ElementSlider setLimits(final int min, final int max) {
        this._valueMin = min;
        this._valueMax = max;
        this.setValue(this._value);
        return this;
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        this.drawModalRect(this.posX - 1, this.posY - 1, this.posX + this.sizeX + 1, this.posY + this.sizeY + 1, this.borderColor);
        this.drawModalRect(this.posX, this.posY, this.posX + this.sizeX, this.posY + this.sizeY, this.backgroundColor);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    protected void drawSlider(final int mouseX, final int mouseY, final int sliderX, final int sliderY) {
        final int sliderMidX = this._sliderWidth / 2;
        final int sliderMidY = this._sliderHeight / 2;
        final int sliderEndX = this._sliderWidth - sliderMidX;
        final int sliderEndY = this._sliderHeight - sliderMidY;
        if (!this.isEnabled()) {
            this.gui.bindTexture(ElementButtonBase.DISABLED);
        }
        else if (this.isHovering(mouseX, mouseY)) {
            this.gui.bindTexture(ElementButtonBase.HOVER);
        }
        else {
            this.gui.bindTexture(ElementButtonBase.ENABLED);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.drawTexturedModalRect(sliderX, sliderY, 0, 0, sliderMidX, sliderMidY);
        this.drawTexturedModalRect(sliderX, sliderY + sliderMidY, 0, 256 - sliderEndY, sliderMidX, sliderEndY);
        this.drawTexturedModalRect(sliderX + sliderMidX, sliderY, 256 - sliderEndX, 0, sliderEndX, sliderMidY);
        this.drawTexturedModalRect(sliderX + sliderMidX, sliderY + sliderMidY, 256 - sliderEndX, 256 - sliderEndY, sliderEndX, sliderEndY);
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
        final int sliderX = this.posX + this.getSliderX();
        final int sliderY = this.posY + this.getSliderY();
        this.drawSlider(mouseX, mouseY, sliderX, sliderY);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    protected boolean isHovering(final int x, final int y) {
        return this.intersectsWith(x, y);
    }
    
    public int getSliderX() {
        return 0;
    }
    
    public int getSliderY() {
        return 0;
    }
    
    @Override
    public boolean onMousePressed(final int mouseX, final int mouseY, final int mouseButton) {
        this._isDragging = (mouseButton == 0);
        this.update(mouseX, mouseY);
        return true;
    }
    
    @Override
    public void onMouseReleased(final int mouseX, final int mouseY) {
        if (this._isDragging) {
            this.onStopDragging();
        }
        this._isDragging = false;
    }
    
    @Override
    public void update(final int mouseX, final int mouseY) {
        if (this._isDragging) {
            this.dragSlider(mouseX - this.posX, mouseY - this.posY);
        }
    }
    
    protected abstract void dragSlider(final int p0, final int p1);
    
    @Override
    public boolean onMouseWheel(final int mouseX, final int mouseY, final int movement) {
        if (movement > 0) {
            this.setValue(this._value - 1);
        }
        else if (movement < 0) {
            this.setValue(this._value + 1);
        }
        return true;
    }
    
    public void onValueChanged(final int value) {
    }
    
    public void onStopDragging() {
    }
    
    public int getValue() {
        return this._value;
    }
}
