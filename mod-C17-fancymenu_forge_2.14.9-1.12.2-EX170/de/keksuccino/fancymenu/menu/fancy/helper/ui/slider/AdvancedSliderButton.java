// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.slider;

import net.minecraft.util.math.MathHelper;
import java.util.function.Consumer;

public abstract class AdvancedSliderButton extends AbstractHandledSlider
{
    protected String messagePrefix;
    protected String messageSuffix;
    protected Consumer<AdvancedSliderButton> applyValueCallback;
    
    public AdvancedSliderButton(final int x, final int y, final int width, final int height, final boolean handleClick, final double value, final Consumer<AdvancedSliderButton> applyValueCallback) {
        super(x, y, width, height, "", value);
        this.messagePrefix = null;
        this.messageSuffix = null;
        this.applyValueCallback = applyValueCallback;
    }
    
    @Override
    protected void applyValue() {
        if (this.applyValueCallback != null) {
            this.applyValueCallback.accept(this);
        }
    }
    
    public void updateMessage() {
        String s = "";
        if (this.messagePrefix != null) {
            s += this.messagePrefix;
        }
        s += this.getSliderMessageWithoutPrefixSuffix();
        if (this.messageSuffix != null) {
            s += this.messageSuffix;
        }
        this.field_146126_j = s;
    }
    
    public abstract String getSliderMessageWithoutPrefixSuffix();
    
    public void setLabelPrefix(final String prefix) {
        this.messagePrefix = prefix;
        this.updateMessage();
    }
    
    public void setLabelSuffix(final String suffix) {
        this.messageSuffix = suffix;
        this.updateMessage();
    }
    
    public void setValue(final double value) {
        final double d0 = this.value;
        this.value = MathHelper.func_151237_a(value, 0.0, 1.0);
        if (d0 != this.value) {
            this.applyValue();
        }
        this.updateMessage();
    }
    
    public double getValue() {
        return this.value;
    }
}
