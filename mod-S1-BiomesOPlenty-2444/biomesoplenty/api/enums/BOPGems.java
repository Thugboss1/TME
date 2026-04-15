// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum BOPGems implements IStringSerializable
{
    AMETHYST, 
    RUBY, 
    PERIDOT, 
    TOPAZ, 
    TANZANITE, 
    MALACHITE, 
    SAPPHIRE, 
    AMBER;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
}
