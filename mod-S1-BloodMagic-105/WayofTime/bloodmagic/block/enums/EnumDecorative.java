// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum EnumDecorative implements IStringSerializable
{
    BLOODSTONE_TILE, 
    BLOODSTONE_BRICK, 
    CRYSTAL_TILE, 
    CRYSTAL_BRICK;
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ROOT);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
}
