// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.proxies;

import crafttweaker.mc1120.events.CommonEventHandler;
import net.minecraftforge.common.MinecraftForge;

public class CommonProxy
{
    public void registerEvents() {
        MinecraftForge.EVENT_BUS.register((Object)new CommonEventHandler());
    }
    
    public void registerReloadListener() {
    }
    
    public void fixRecipeBook() {
    }
}
