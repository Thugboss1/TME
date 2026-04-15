// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import org.apache.commons.lang3.ArrayUtils;

public class GuiArraySlider extends GuiSteppedSlider
{
    public String[] values;
    
    public GuiArraySlider(final String name, final int x, final int y, final int width, final int height, final String value, final String... values) {
        super(name, x, y, width, height, ArrayUtils.indexOf((Object[])values, (Object)value), 0, values.length - 1);
        this.values = values;
    }
    
    @Override
    public String getTextByValue() {
        if (this.value > this.values.length) {
            return "";
        }
        return this.values[(int)this.value] + "";
    }
    
    public void select(final String value) {
        this.setValue(ArrayUtils.indexOf((Object[])this.values, (Object)value));
    }
    
    public void setValues(final String[] values) {
        this.minValue = 0.0;
        this.maxValue = values.length - 1;
        this.values = values;
        this.setValue(0.0);
    }
    
    public String getValue() {
        return this.values[(int)this.value];
    }
}
