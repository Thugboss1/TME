// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client;

import java.util.Locale;
import net.minecraft.util.ResourceLocation;

public class BCTextures
{
    public static final String RESOURCE_PREFIX;
    public static final ResourceLocation MODULAR_GUI;
    
    static {
        RESOURCE_PREFIX = "brandonscore".toLowerCase(Locale.ENGLISH) + ":";
        MODULAR_GUI = new ResourceLocation(BCTextures.RESOURCE_PREFIX + "textures/gui/modular_gui.png");
    }
}
