// 
// Decompiled by Procyon v0.6.0
// 

package net.blay09.mods.tcinventoryscan;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

public class CommonProxy
{
    public void init(final FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
    }
}
