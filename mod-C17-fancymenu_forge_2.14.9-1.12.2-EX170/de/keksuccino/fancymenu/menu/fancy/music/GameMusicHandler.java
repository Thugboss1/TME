// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.music;

import java.lang.reflect.Field;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.client.Minecraft;

public class GameMusicHandler
{
    public static void init() {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)Minecraft.class, "field_147126_aw");
            f.set(Minecraft.func_71410_x(), new AdvancedMusicTicker(Minecraft.func_71410_x()));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
