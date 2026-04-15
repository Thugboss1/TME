// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import net.minecraftforge.common.MinecraftForge;

public class ModelHandler
{
    public static ModelHandler instance;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)ModelHandler.instance);
    }
    
    static {
        ModelHandler.instance = new ModelHandler();
    }
}
