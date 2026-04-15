// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client;

import net.minecraftforge.common.property.IUnlistedProperty;

public class UnlistedProperty<T> implements IUnlistedProperty<T>
{
    private final String name;
    private final Class<T> clazz;
    
    public UnlistedProperty(final String name, final Class<T> clazz) {
        this.name = name;
        this.clazz = clazz;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isValid(final T value) {
        return value != null;
    }
    
    public Class<T> getType() {
        return this.clazz;
    }
    
    public String valueToString(final T value) {
        return value.toString();
    }
}
