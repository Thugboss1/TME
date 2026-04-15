// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.slider;

import org.apache.logging.log4j.LogManager;
import net.minecraft.util.math.MathHelper;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import java.util.List;
import org.apache.logging.log4j.Logger;

public class ListSliderButton extends AdvancedSliderButton
{
    private static final Logger LOGGER;
    public List<String> values;
    
    public ListSliderButton(final int x, final int y, final int width, final int height, final boolean handleClick, @Nonnull final List<String> values, final double selectedIndex, final Consumer<AdvancedSliderButton> applyValueCallback) {
        super(x, y, width, height, handleClick, 0.0, applyValueCallback);
        this.values = values;
        this.setSelectedIndex(selectedIndex);
        this.updateMessage();
    }
    
    @Override
    public String getSliderMessageWithoutPrefixSuffix() {
        return this.getSelectedListValue();
    }
    
    public String getSelectedListValue() {
        return this.values.get(this.getSelectedIndex());
    }
    
    public int getSelectedIndex() {
        if (!this.values.isEmpty()) {
            final double minValue = 0.0;
            final double maxValue = this.values.size() - 1;
            return (int)lerp(MathHelper.func_151237_a(this.value, 0.0, 1.0), minValue, maxValue);
        }
        return 0;
    }
    
    protected static double lerp(final double p_14140_, final double p_14141_, final double p_14142_) {
        return p_14141_ + p_14140_ * (p_14142_ - p_14141_);
    }
    
    public void setSelectedIndex(final double index) {
        if (this.values != null && !this.values.isEmpty()) {
            final double minValue = 0.0;
            final double maxValue = this.values.size() - 1;
            this.setValue((MathHelper.func_151237_a(index, minValue, maxValue) - minValue) / (maxValue - minValue));
        }
    }
    
    static {
        LOGGER = LogManager.getLogger("fancymenu/ListSliderButton");
    }
}
