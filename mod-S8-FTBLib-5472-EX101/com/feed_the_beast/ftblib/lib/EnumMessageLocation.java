// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib;

import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;

public enum EnumMessageLocation
{
    OFF("options.narrator.off"), 
    CHAT("options.chat.visibility"), 
    ACTION_BAR("action_bar");
    
    public static final NameMap<EnumMessageLocation> NAME_MAP;
    public final String translationKey;
    
    private EnumMessageLocation(final String k) {
        this.translationKey = k;
    }
    
    static {
        NAME_MAP = NameMap.createWithTranslation(EnumMessageLocation.CHAT, (sender, value) -> value.translationKey, values());
    }
}
