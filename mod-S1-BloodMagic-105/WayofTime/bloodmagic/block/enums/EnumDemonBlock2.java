// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum EnumDemonBlock2 implements IStringSerializable
{
    SMALLBRICK_RAW, 
    SMALLBRICK_CORROSIVE, 
    SMALLBRICK_DESTRUCTIVE, 
    SMALLBRICK_VENGEFUL, 
    SMALLBRICK_STEADFAST, 
    TILE_RAW, 
    TILE_CORROSIVE, 
    TILE_DESTRUCTIVE, 
    TILE_VENGEFUL, 
    TILE_STEADFAST, 
    TILESPECIAL_RAW, 
    TILESPECIAL_CORROSIVE, 
    TILESPECIAL_DESTRUCTIVE, 
    TILESPECIAL_VENGEFUL, 
    TILESPECIAL_STEADFAST;
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
}
