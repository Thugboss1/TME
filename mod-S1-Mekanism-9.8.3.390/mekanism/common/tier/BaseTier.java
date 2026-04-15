// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import java.util.Locale;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.util.IStringSerializable;

public enum BaseTier implements IStringSerializable
{
    BASIC("Basic", EnumColor.BRIGHT_GREEN), 
    ADVANCED("Advanced", EnumColor.DARK_RED), 
    ELITE("Elite", EnumColor.DARK_BLUE), 
    ULTIMATE("Ultimate", EnumColor.PURPLE), 
    CREATIVE("Creative", EnumColor.BLACK);
    
    private String name;
    private EnumColor color;
    
    private BaseTier(final String s, final EnumColor c) {
        this.name = s;
        this.color = c;
    }
    
    public String getSimpleName() {
        return this.name;
    }
    
    public String getLocalizedName() {
        return LangUtils.localize("tier." + this.getSimpleName());
    }
    
    public EnumColor getColor() {
        return this.color;
    }
    
    public boolean isObtainable() {
        return this != BaseTier.CREATIVE;
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
