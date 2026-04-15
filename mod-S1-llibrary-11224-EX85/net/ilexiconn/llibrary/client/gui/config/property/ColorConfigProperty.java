// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config.property;

import net.ilexiconn.llibrary.client.gui.element.ColorElement;
import net.ilexiconn.llibrary.client.gui.element.Element;
import net.ilexiconn.llibrary.client.gui.config.ConfigGUI;
import net.minecraftforge.common.config.Property;
import net.ilexiconn.llibrary.server.property.IIntProperty;

public class ColorConfigProperty extends ForgeConfigProperty implements IIntProperty
{
    public ColorConfigProperty(final Property configProperty) {
        super(configProperty);
    }
    
    @Override
    public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
        return new ColorElement<ConfigGUI>(gui, x, y, 195, 149, this);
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
    public boolean isValidInt(final int value) {
        return true;
    }
}
