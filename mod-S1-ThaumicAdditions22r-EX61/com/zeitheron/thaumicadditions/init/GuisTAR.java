// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.init;

import com.zeitheron.thaumicadditions.init.guis.GuiCallbackCrystalBag;
import com.zeitheron.thaumicadditions.init.guis.GuiCallbackRepairVoid;
import com.zeitheron.thaumicadditions.init.guis.GuiCallbackEssentiaPistol;
import java.lang.reflect.Field;
import com.zeitheron.hammercore.internal.GuiManager;
import com.zeitheron.hammercore.client.gui.IGuiCallback;

public class GuisTAR
{
    public static final IGuiCallback ESSENTIA_PISTOL;
    public static final IGuiCallback VOID_ANVIL;
    public static final IGuiCallback CRYSTAL_BAG;
    
    public static void register() {
        for (final Field f : GuisTAR.class.getDeclaredFields()) {
            f.setAccessible(true);
            if (IGuiCallback.class.isAssignableFrom(f.getType())) {
                try {
                    GuiManager.registerGuiCallback((IGuiCallback)f.get(null));
                }
                catch (final Throwable t) {}
            }
        }
    }
    
    static {
        ESSENTIA_PISTOL = (IGuiCallback)new GuiCallbackEssentiaPistol();
        VOID_ANVIL = (IGuiCallback)new GuiCallbackRepairVoid();
        CRYSTAL_BAG = (IGuiCallback)new GuiCallbackCrystalBag();
    }
}
