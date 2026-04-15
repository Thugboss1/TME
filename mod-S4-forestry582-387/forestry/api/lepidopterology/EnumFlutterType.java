// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import java.util.Locale;
import forestry.api.genetics.ISpeciesType;

public enum EnumFlutterType implements ISpeciesType
{
    BUTTERFLY, 
    SERUM, 
    CATERPILLAR, 
    COCOON;
    
    public static final EnumFlutterType[] VALUES;
    
    public String getName() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    static {
        VALUES = values();
    }
}
