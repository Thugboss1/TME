// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import forestry.api.genetics.ISpeciesType;

public enum EnumGermlingType implements ISpeciesType
{
    SAPLING("sapling"), 
    POLLEN("pollen");
    
    public static final EnumGermlingType[] VALUES;
    private final String name;
    
    private EnumGermlingType(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    static {
        VALUES = values();
    }
}
