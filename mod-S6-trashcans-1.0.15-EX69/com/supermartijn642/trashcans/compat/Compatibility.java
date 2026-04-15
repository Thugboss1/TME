// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.compat;

import com.supermartijn642.trashcans.compat.mekanism.MekanismCompatOn;
import net.minecraftforge.fml.common.Loader;
import com.supermartijn642.trashcans.compat.mekanism.MekanismCompatOff;

public class Compatibility
{
    public static MekanismCompatOff MEKANISM;
    
    public static void init() {
        Compatibility.MEKANISM = (Loader.isModLoaded("mekanism") ? new MekanismCompatOn() : new MekanismCompatOff());
    }
}
