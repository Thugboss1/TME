// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.enums;

import WayofTime.bloodmagic.soul.EnumDemonWillType;
import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum EnumSubWillType implements IStringSerializable
{
    RAW, 
    CORROSIVE, 
    DESTRUCTIVE, 
    VENGEFUL, 
    STEADFAST;
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
    
    public EnumDemonWillType getType() {
        String name = this.name();
        if (this == EnumSubWillType.RAW) {
            name = EnumDemonWillType.DEFAULT.name();
        }
        return EnumDemonWillType.valueOf(name);
    }
}
