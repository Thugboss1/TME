// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config.property;

import net.ilexiconn.llibrary.client.gui.element.CheckboxElement;
import net.ilexiconn.llibrary.client.gui.element.Element;
import net.ilexiconn.llibrary.client.gui.config.ConfigGUI;
import net.minecraftforge.common.config.Property;
import net.ilexiconn.llibrary.server.property.IBooleanProperty;

public class BooleanConfigProperty extends ForgeConfigProperty implements IBooleanProperty
{
    public BooleanConfigProperty(final Property configProperty) {
        super(configProperty);
    }
    
    @Override
    public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
        return new CheckboxElement<ConfigGUI>(gui, x, y, this);
    }
    
    @Override
    public boolean getBoolean() {
        return this.property.getBoolean();
    }
    
    @Override
    public void setBoolean(final boolean value) {
        this.property.set(value);
    }
    
    @Override
    public boolean isValidBoolean(final boolean value) {
        return true;
    }
}
