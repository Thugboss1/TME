// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config.property;

import net.ilexiconn.llibrary.server.property.IFloatRangeProperty;
import net.ilexiconn.llibrary.client.gui.element.IElementGUI;
import net.ilexiconn.llibrary.client.gui.element.SliderElement;
import net.ilexiconn.llibrary.server.property.wrapper.IntRangePropertyWrapper;
import java.text.NumberFormat;
import net.ilexiconn.llibrary.client.gui.element.Element;
import net.ilexiconn.llibrary.client.gui.config.ConfigGUI;
import net.minecraftforge.common.config.Property;
import net.ilexiconn.llibrary.server.property.IIntRangeProperty;

public class IntRangeConfigProperty extends ForgeConfigProperty implements IIntRangeProperty
{
    private final int minIntValue;
    private final int maxIntValue;
    
    public IntRangeConfigProperty(final Property property) {
        super(property);
        this.minIntValue = Integer.parseInt(property.getMinValue());
        this.maxIntValue = Integer.parseInt(property.getMaxValue());
    }
    
    @Override
    public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
        return (Element<ConfigGUI>)new SliderElement(gui, x, y, new IntRangePropertyWrapper(this, NumberFormat.getIntegerInstance()), 1.0f);
    }
    
    @Override
    public int getInt() {
        return this.property.getInt();
    }
    
    @Override
    public void setInt(final int value) {
        this.property.set(value);
    }
    
    @Override
    public int getMinIntValue() {
        return this.minIntValue;
    }
    
    @Override
    public int getMaxIntValue() {
        return this.maxIntValue;
    }
}
