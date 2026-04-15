// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config.property;

import net.ilexiconn.llibrary.server.property.IStringProperty;
import net.ilexiconn.llibrary.client.gui.element.PropertyInputElement;
import net.ilexiconn.llibrary.client.gui.element.Element;
import net.ilexiconn.llibrary.client.gui.config.ConfigGUI;
import net.minecraftforge.common.config.Property;

public class StringConfigProperty extends StringConfigPropertyBase
{
    public StringConfigProperty(final Property property) {
        super(property);
    }
    
    @Override
    public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
        return new PropertyInputElement<ConfigGUI>(gui, x, y, 192, this);
    }
    
    @Override
    public boolean isValidString(final String value) {
        return false;
    }
}
