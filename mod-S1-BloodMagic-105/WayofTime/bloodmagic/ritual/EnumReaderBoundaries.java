// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum EnumReaderBoundaries implements IStringSerializable
{
    SUCCESS, 
    VOLUME_TOO_LARGE, 
    NOT_WITHIN_BOUNDARIES;
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ROOT);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
}
