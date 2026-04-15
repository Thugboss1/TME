// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.util.IStringSerializable;

public enum EnumRedstoneMode implements IStringSerializable
{
    DISABLED("disabled"), 
    ACTIVE_HIGH("active_high"), 
    ACTIVE_LOW("active_low"), 
    PULSE("pulse");
    
    public static final NameMap<EnumRedstoneMode> NAME_MAP;
    public static final NameMap<EnumRedstoneMode> NAME_MAP_WITH_PULSE;
    private final String name;
    
    private EnumRedstoneMode(final String n) {
        this.name = n;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public boolean isActive(final boolean prevValue, final boolean value) {
        switch (this) {
            case DISABLED: {
                return false;
            }
            case ACTIVE_HIGH: {
                return value;
            }
            case ACTIVE_LOW: {
                return !value;
            }
            default: {
                return false;
            }
        }
    }
    
    public Icon getIcon() {
        switch (this) {
            case ACTIVE_HIGH: {
                return GuiIcons.RS_HIGH;
            }
            case ACTIVE_LOW: {
                return GuiIcons.RS_LOW;
            }
            case PULSE: {
                return GuiIcons.RS_PULSE;
            }
            default: {
                return GuiIcons.RS_NONE;
            }
        }
    }
    
    static {
        NAME_MAP = NameMap.createWithBaseTranslationKey(EnumRedstoneMode.DISABLED, "redstone_mode", EnumRedstoneMode.DISABLED, EnumRedstoneMode.ACTIVE_HIGH, EnumRedstoneMode.ACTIVE_LOW);
        NAME_MAP_WITH_PULSE = NameMap.createWithBaseTranslationKey(EnumRedstoneMode.DISABLED, "redstone_mode", EnumRedstoneMode.DISABLED, EnumRedstoneMode.ACTIVE_HIGH, EnumRedstoneMode.ACTIVE_LOW, EnumRedstoneMode.PULSE);
    }
}
