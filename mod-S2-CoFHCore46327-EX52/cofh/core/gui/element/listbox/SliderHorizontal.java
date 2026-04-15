// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.listbox;

import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.element.ElementSlider;

public class SliderHorizontal extends ElementSlider
{
    public SliderHorizontal(final GuiContainerCore containerScreen, final int x, final int y, final int width, final int height, final int maxValue) {
        this(containerScreen, x, y, width, height, maxValue, 0);
    }
    
    public SliderHorizontal(final GuiContainerCore containerScreen, final int x, final int y, final int width, final int height, final int maxValue, final int minValue) {
        super(containerScreen, x, y, width, height, maxValue, minValue);
        int dist = maxValue - minValue;
        this.setSliderSize((dist <= 0) ? width : Math.max(width / ++dist, 9), height);
    }
    
    @Override
    public ElementSlider setLimits(final int min, final int max) {
        int dist = max - min;
        this.setSliderSize((dist <= 0) ? this.getWidth() : Math.max(this.getWidth() / ++dist, 9), this.getHeight());
        return super.setLimits(min, max);
    }
    
    @Override
    public int getSliderX() {
        final int dist = this._valueMax - this._valueMin;
        final int maxPos = this.sizeX - this._sliderWidth;
        return Math.min((dist == 0) ? 0 : (maxPos * (this._value - this._valueMin) / dist), maxPos);
    }
    
    public void dragSlider(int v, final int y) {
        v += Math.round(this._sliderWidth * (v / (float)this.sizeX) + this._sliderWidth * 0.25f);
        this.setValue(this._valueMin + (this._valueMax - this._valueMin) * v / this.sizeX);
    }
}
