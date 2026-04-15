// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.state.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum SpreaderVariant implements IStringSerializable
{
    MANA, 
    REDSTONE, 
    ELVEN, 
    GAIA;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
