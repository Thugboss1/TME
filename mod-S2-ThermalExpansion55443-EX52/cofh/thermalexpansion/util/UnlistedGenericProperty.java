// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util;

import codechicken.lib.block.property.unlisted.UnlistedPropertyBase;

public class UnlistedGenericProperty<T> extends UnlistedPropertyBase<T>
{
    private final Class<T> clazz;
    
    public UnlistedGenericProperty(final String name, final Class<T> clazz) {
        super(name);
        this.clazz = clazz;
    }
    
    public Class<T> getType() {
        return this.clazz;
    }
    
    public String valueToString(final T value) {
        return value.toString();
    }
}
