// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import java.util.Locale;

public enum EnumContainerType
{
    GLASS, 
    JAR, 
    CAN, 
    CAPSULE, 
    REFRACTORY;
    
    private final String name;
    
    private EnumContainerType() {
        this.name = this.name().toLowerCase(Locale.ENGLISH).replace('_', '.');
    }
    
    public String getName() {
        return this.name;
    }
}
