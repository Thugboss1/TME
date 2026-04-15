// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum EnumDemonBlock3 implements IStringSerializable
{
    STONE_RAW, 
    STONE_CORROSIVE, 
    STONE_DESTRUCTIVE, 
    STONE_VENGEFUL, 
    STONE_STEADFAST, 
    POLISHED_RAW, 
    POLISHED_CORROSIVE, 
    POLISHED_DESTRUCTIVE, 
    POLISHED_VENGEFUL, 
    POLISHED_STEADFAST, 
    METAL_RAW, 
    METAL_CORROSIVE, 
    METAL_DESTRUCTIVE, 
    METAL_VENGEFUL, 
    METAL_STEADFAST;
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
}
