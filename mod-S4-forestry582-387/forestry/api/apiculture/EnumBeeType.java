// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import java.util.Locale;
import forestry.api.genetics.ISpeciesType;

public enum EnumBeeType implements ISpeciesType
{
    DRONE, 
    PRINCESS, 
    QUEEN, 
    LARVAE;
    
    public static final EnumBeeType[] VALUES;
    private final String name;
    
    private EnumBeeType() {
        this.name = this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public String getName() {
        return this.name;
    }
    
    static {
        VALUES = values();
    }
}
