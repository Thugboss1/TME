// 
// Decompiled by Procyon v0.6.0
// 

package forestry.greenhouse.blocks;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum BlockClimatiserType implements IStringSerializable
{
    HYGRO, 
    HEATER, 
    FAN, 
    HUMIDIFIER, 
    DEHUMIDIFIER;
    
    public static final BlockClimatiserType[] VALUES;
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    static {
        VALUES = values();
    }
}
