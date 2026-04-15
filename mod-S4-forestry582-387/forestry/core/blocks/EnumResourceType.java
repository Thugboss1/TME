// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum EnumResourceType implements IStringSerializable
{
    APATITE(0, true), 
    COPPER(1, true), 
    TIN(2, true), 
    BRONZE(3, false);
    
    public static final EnumResourceType[] VALUES;
    private final int meta;
    private final boolean hasOre;
    
    private EnumResourceType(final int meta, final boolean hasOre) {
        this.meta = meta;
        this.hasOre = hasOre;
    }
    
    public int getMeta() {
        return this.meta;
    }
    
    public boolean hasOre() {
        return this.hasOre;
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    static {
        VALUES = values();
    }
}
