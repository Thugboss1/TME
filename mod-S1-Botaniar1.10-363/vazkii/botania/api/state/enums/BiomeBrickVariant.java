// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.state.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum BiomeBrickVariant implements IStringSerializable
{
    FOREST, 
    PLAINS, 
    MOUNTAIN, 
    FUNGAL, 
    SWAMP, 
    DESERT, 
    TAIGA, 
    MESA, 
    CHISELED_FOREST, 
    CHISELED_PLAINS, 
    CHISELED_MOUNTAIN, 
    CHISELED_FUNGAL, 
    CHISELED_SWAMP, 
    CHISELED_DESERT, 
    CHISELED_TAIGA, 
    CHISELED_MESA;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
