// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum EnumWillWall implements IStringSerializable
{
    BRICK_RAW, 
    BRICK_CORROSIVE, 
    BRICK_DESTRUCTIVE, 
    BRICK_VENGEFUL, 
    BRICK_STEADFAST, 
    SMALLBRICK_RAW, 
    SMALLBRICK_CORROSIVE, 
    SMALLBRICK_DESTRUCTIVE, 
    SMALLBRICK_VENGEFUL, 
    SMALLBRICK_STEADFAST, 
    LARGE_RAW, 
    LARGE_CORROSIVE, 
    LARGE_DESTRUCTIVE, 
    LARGE_VENGEFUL, 
    LARGE_STEADFAST;
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
}
