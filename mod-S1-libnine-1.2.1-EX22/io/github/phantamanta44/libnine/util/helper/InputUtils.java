// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.helper;

import org.lwjgl.input.Keyboard;
import net.minecraft.client.settings.KeyBinding;

public class InputUtils
{
    public static String getKeybindKeyName(final KeyBinding binding) {
        return Keyboard.getKeyName(binding.func_151463_i());
    }
    
    public static boolean checkModsNonExclusive(final ModKey... mods) {
        for (final ModKey mod : mods) {
            if (!mod.isActive()) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean checkModsExclusive(final ModKey... mods) {
        return ModKey.calculateMask(mods) == ModKey.getMask();
    }
    
    public enum ModKey
    {
        CTRL(new int[] { 29, 157 }), 
        SHIFT(new int[] { 42, 54 }), 
        ALT(new int[] { 56, 184 });
        
        private final int[] codes;
        
        private ModKey(final int[] codes) {
            this.codes = codes;
        }
        
        public boolean isActive() {
            for (final int code : this.codes) {
                if (Keyboard.isKeyDown(code)) {
                    return true;
                }
            }
            return false;
        }
        
        public static int getMask() {
            int mask = 0;
            for (final ModKey mod : values()) {
                if (mod.isActive()) {
                    mask |= 1 << mod.ordinal();
                }
            }
            return mask;
        }
        
        public static int calculateMask(final ModKey... mods) {
            int mask = 0;
            for (final ModKey mod : mods) {
                mask |= 1 << mod.ordinal();
            }
            return mask;
        }
    }
}
