// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.state.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum AltarVariant implements IStringSerializable
{
    DEFAULT, 
    FOREST, 
    PLAINS, 
    MOUNTAIN, 
    FUNGAL, 
    SWAMP, 
    DESERT, 
    TAIGA, 
    MESA, 
    MOSSY;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
