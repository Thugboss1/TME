// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.slider;

import org.apache.logging.log4j.LogManager;
import net.minecraft.util.math.MathHelper;
import java.util.function.Consumer;
import org.apache.logging.log4j.Logger;

public class RangeSliderButton extends AdvancedSliderButton
{
    private static final Logger LOGGER;
    public double minValue;
    public double maxValue;
    
    public RangeSliderButton(final int x, final int y, final int width, final int height, final boolean handleClick, final double minRangeValue, final double maxRangeValue, final double selectedRangeValue, final Consumer<AdvancedSliderButton> applyValueCallback) {
        super(x, y, width, height, handleClick, 0.0, applyValueCallback);
        this.minValue = minRangeValue;
        this.maxValue = maxRangeValue;
        this.setSelectedRangeValue(selectedRangeValue);
        this.updateMessage();
    }
    
    @Override
    public String getSliderMessageWithoutPrefixSuffix() {
        return "" + this.getSelectedRangeValue();
    }
    
    public int getSelectedRangeValue() {
        return (int)lerp(MathHelper.func_151237_a(this.value, 0.0, 1.0), this.minValue, this.maxValue);
    }
    
    protected static double lerp(final double p_14140_, final double p_14141_, final double p_14142_) {
        return p_14141_ + p_14140_ * (p_14142_ - p_14141_);
    }
    
    public void setSelectedRangeValue(final double rangeValue) {
        this.setValue((MathHelper.func_151237_a(rangeValue, this.minValue, this.maxValue) - this.minValue) / (this.maxValue - this.minValue));
    }
    
    static {
        LOGGER = LogManager.getLogger("fancymenu/RangeSliderButton");
    }
}
