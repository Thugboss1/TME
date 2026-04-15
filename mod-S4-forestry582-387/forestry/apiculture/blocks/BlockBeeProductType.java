// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum BlockBeeProductType implements IStringSerializable
{
    BEE_COMBS, 
    BEESWAX;
    
    public static final BlockBeeProductType[] VALUES;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    static {
        VALUES = values();
    }
}
