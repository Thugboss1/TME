// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.property;

import net.minecraftforge.common.property.IUnlistedProperty;

public class PropertyString implements IUnlistedProperty<String>
{
    private final String name;
    
    public PropertyString(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isValid(final String value) {
        return !value.isEmpty();
    }
    
    public Class<String> getType() {
        return String.class;
    }
    
    public String valueToString(final String value) {
        return value;
    }
}
