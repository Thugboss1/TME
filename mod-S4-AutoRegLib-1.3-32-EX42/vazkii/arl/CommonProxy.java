// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import vazkii.arl.util.DropInHandler;
import vazkii.arl.network.NetworkHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        NetworkHandler.initARLMessages();
        DropInHandler.register();
    }
    
    public void init(final FMLInitializationEvent event) {
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
    }
}
