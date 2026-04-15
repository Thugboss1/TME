// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.keyhandler;

import java.lang.reflect.Field;
import com.google.common.base.Throwables;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.settings.KeyBindingMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class KeyHandler
{
    private static KeyBindingMap hash;
    
    public static boolean getIsKeyPressed(final KeyBinding key) {
        final KeyBinding lookup = KeyHandler.hash.lookupActive(key.func_151463_i());
        return lookup != null && lookup.func_151470_d();
    }
    
    public void register() {
    }
    
    static {
        for (final Field field : KeyBinding.class.getDeclaredFields()) {
            if (field.getType() == KeyBindingMap.class) {
                field.setAccessible(true);
                try {
                    KeyHandler.hash = (KeyBindingMap)field.get(null);
                }
                catch (final IllegalAccessException e) {
                    throw Throwables.propagate((Throwable)e);
                }
            }
        }
    }
}
