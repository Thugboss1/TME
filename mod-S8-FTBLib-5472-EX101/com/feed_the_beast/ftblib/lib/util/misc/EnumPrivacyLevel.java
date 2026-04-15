// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.util.IStringSerializable;

public enum EnumPrivacyLevel implements IStringSerializable
{
    PUBLIC("public"), 
    PRIVATE("private"), 
    TEAM("team");
    
    public static final EnumPrivacyLevel[] VALUES;
    public static final NameMap<EnumPrivacyLevel> NAME_MAP;
    private final String name;
    
    private EnumPrivacyLevel(final String n) {
        this.name = n;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public Icon getIcon() {
        switch (this) {
            case PRIVATE: {
                return GuiIcons.SECURITY_PRIVATE;
            }
            case TEAM: {
                return GuiIcons.SECURITY_TEAM;
            }
            default: {
                return GuiIcons.SECURITY_PUBLIC;
            }
        }
    }
    
    public boolean isPublic() {
        return this == EnumPrivacyLevel.PUBLIC;
    }
    
    static {
        VALUES = values();
        NAME_MAP = NameMap.createWithBaseTranslationKey(EnumPrivacyLevel.PUBLIC, "ftblib.privacy", EnumPrivacyLevel.VALUES);
    }
}
