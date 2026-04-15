// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config.property;

import net.minecraftforge.common.config.Property;
import net.ilexiconn.llibrary.client.gui.config.ConfigProperty;

public abstract class ForgeConfigProperty extends ConfigProperty
{
    protected final Property property;
    
    public ForgeConfigProperty(final Property property) {
        super(property.getName(), property.getComment());
        this.property = property;
    }
    
    public static ForgeConfigProperty factory(final Property property) {
        if (!property.isList()) {
            switch (property.getType()) {
                case BOOLEAN: {
                    return new BooleanConfigProperty(property);
                }
                case COLOR: {
                    return new ColorConfigProperty(property);
                }
                case STRING: {
                    return StringConfigPropertyBase.factory(property);
                }
                case DOUBLE: {
                    return new DoubleRangeConfigProperty(property);
                }
                case INTEGER: {
                    return new IntRangeConfigProperty(property);
                }
            }
        }
        return null;
    }
}
