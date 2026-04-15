// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum EnumInversionCap implements IStringSerializable
{
    RAW_BOTTOM, 
    RAW_TOP, 
    CORROSIVE_BOTTOM, 
    CORROSIVE_TOP, 
    DESTRUCTIVE_BOTTOM, 
    DESTRUCTIVE_TOP, 
    VENGEFUL_BOTTOM, 
    VENGEFUL_TOP, 
    STEADFAST_BOTTOM, 
    STEADFAST_TOP;
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
}
