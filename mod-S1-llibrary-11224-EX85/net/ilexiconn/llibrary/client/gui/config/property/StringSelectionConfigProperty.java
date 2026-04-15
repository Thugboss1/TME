// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config.property;

import net.ilexiconn.llibrary.client.gui.element.DropdownButtonElement;
import net.ilexiconn.llibrary.client.gui.element.Element;
import net.ilexiconn.llibrary.client.gui.config.ConfigGUI;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import net.minecraftforge.common.config.Property;
import java.util.Set;
import net.ilexiconn.llibrary.server.property.IStringSelectionProperty;

public class StringSelectionConfigProperty extends StringConfigPropertyBase implements IStringSelectionProperty
{
    private final Set<String> validStringValues;
    
    public StringSelectionConfigProperty(final Property property) {
        super(property);
        Collections.addAll(this.validStringValues = new HashSet<String>(), property.getValidValues());
    }
    
    @Override
    public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
        return new DropdownButtonElement<ConfigGUI>(gui, x, y, 192, 12, this);
    }
    
    @Override
    public Set<String> getValidStringValues() {
        return this.validStringValues;
    }
}
