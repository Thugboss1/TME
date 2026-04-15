// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.state.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum QuartzVariant implements IStringSerializable
{
    NORMAL, 
    CHISELED, 
    PILLAR_Y, 
    PILLAR_X, 
    PILLAR_Z;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
