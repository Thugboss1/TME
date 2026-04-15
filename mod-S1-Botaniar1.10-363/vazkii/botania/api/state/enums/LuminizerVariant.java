// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.state.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum LuminizerVariant implements IStringSerializable
{
    DEFAULT, 
    DETECTOR, 
    FORK, 
    TOGGLE;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
