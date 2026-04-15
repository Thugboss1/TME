// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum EnumDemonBlock1 implements IStringSerializable
{
    BRICK1_RAW, 
    BRICK1_CORROSIVE, 
    BRICK1_DESTRUCTIVE, 
    BRICK1_VENGEFUL, 
    BRICK1_STEADFAST;
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
}
