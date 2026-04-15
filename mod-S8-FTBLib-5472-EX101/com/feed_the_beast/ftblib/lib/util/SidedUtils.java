// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Collection;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.server.command.TextComponentHelper;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import java.util.UUID;
import java.util.Map;

public class SidedUtils
{
    private static final Map<String, String> SERVER_MODS_0;
    public static final Map<String, String> SERVER_MODS;
    public static UUID UNIVERSE_UUID_CLIENT;
    
    public static ITextComponent lang(@Nullable final ICommandSender sender, final String mod, final String key, final Object... args) {
        return (ITextComponent)TextComponentHelper.createComponentTranslation(sender, key, args);
    }
    
    public static void checkModLists(@Nullable final Side side, @Nullable final Map<String, String> map) {
        if (side == Side.SERVER) {
            SidedUtils.SERVER_MODS_0.clear();
            if (map != null && !map.isEmpty()) {
                SidedUtils.SERVER_MODS_0.putAll(map);
            }
        }
        else if (side == Side.CLIENT) {}
    }
    
    public static boolean isModLoadedOnServer(final String modid) {
        return !modid.isEmpty() && SidedUtils.SERVER_MODS_0.containsKey(modid);
    }
    
    public static boolean areAllModsLoadedOnServer(final Collection<String> modids) {
        if (!modids.isEmpty()) {
            for (final String modid : modids) {
                if (!isModLoadedOnServer(modid)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    static {
        SERVER_MODS_0 = new HashMap<String, String>();
        SERVER_MODS = Collections.unmodifiableMap((Map<? extends String, ? extends String>)SidedUtils.SERVER_MODS_0);
        SidedUtils.UNIVERSE_UUID_CLIENT = null;
    }
}
