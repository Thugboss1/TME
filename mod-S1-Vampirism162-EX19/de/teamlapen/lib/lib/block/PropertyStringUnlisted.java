// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.block;

import net.minecraftforge.common.property.IUnlistedProperty;

public class PropertyStringUnlisted implements IUnlistedProperty<String>
{
    private final String name;
    
    public PropertyStringUnlisted(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Class<String> getType() {
        return String.class;
    }
    
    public boolean isValid(final String value) {
        return value != null;
    }
    
    public String valueToString(final String value) {
        return value;
    }
}
