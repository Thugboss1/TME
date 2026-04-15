// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.state.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum LivingRockVariant implements IStringSerializable
{
    DEFAULT, 
    BRICK, 
    MOSSY_BRICK, 
    CRACKED_BRICK, 
    CHISELED_BRICK;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
