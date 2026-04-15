// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.listbox;

import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.element.ElementSlider;

public class SliderVertical extends ElementSlider
{
    public SliderVertical(final GuiContainerCore containerScreen, final int x, final int y, final int width, final int height, final int maxValue) {
        this(containerScreen, x, y, width, height, maxValue, 0);
    }
    
    public SliderVertical(final GuiContainerCore containerScreen, final int x, final int y, final int width, final int height, final int maxValue, final int minValue) {
        super(containerScreen, x, y, width, height, maxValue, minValue);
        int dist = maxValue - minValue;
        this.setSliderSize(width, (dist <= 0) ? height : Math.max(height / ++dist, 9));
    }
    
    @Override
    public ElementSlider setLimits(final int min, final int max) {
        int dist = max - min;
        this.setSliderSize(this.getWidth(), (dist <= 0) ? this.getHeight() : Math.max(this.getHeight() / ++dist, 9));
        return super.setLimits(min, max);
    }
    
    @Override
    public int getSliderY() {
        final int dist = this._valueMax - this._valueMin;
        final int maxPos = this.sizeY - this._sliderHeight;
        return Math.min((dist == 0) ? 0 : (maxPos * (this._value - this._valueMin) / dist), maxPos);
    }
    
    public void dragSlider(final int x, int v) {
        v += Math.round(this._sliderHeight * (v / (float)this.sizeY) + this._sliderHeight * 0.25f);
        this.setValue(this._valueMin + (this._valueMax - this._valueMin) * v / this.sizeY);
    }
}
