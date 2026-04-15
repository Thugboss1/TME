// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config.property;

import net.minecraftforge.common.config.Property;
import net.ilexiconn.llibrary.server.property.IStringProperty;

public abstract class StringConfigPropertyBase extends ForgeConfigProperty implements IStringProperty
{
    public StringConfigPropertyBase(final Property property) {
        super(property);
    }
    
    @Override
    public String getString() {
        return this.property.getString();
    }
    
    @Override
    public void setString(final String value) {
        this.property.set(value);
    }
    
    public static StringConfigPropertyBase factory(final Property property) {
        if (property.getValidValues().length > 0) {
            return new StringSelectionConfigProperty(property);
        }
        return new StringConfigProperty(property);
    }
}
