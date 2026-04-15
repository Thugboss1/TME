// 
// Decompiled by Procyon v0.6.0
// 

package assets.minecraft.optifine;

import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import assets.minecraft.optifine.proxy.ProxyNetworkHandler;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "optifineapi", name = "Optifine API", version = "3.4")
public class OptifineAPI
{
    public static final String MODID = "optifineapi";
    public static OptifineAPI instance;
    @SidedProxy(clientSide = "assets.minecraft.optifine.client.NetworkHandler", serverSide = "assets.minecraft.optifine.server.NetworkHandler")
    public static ProxyNetworkHandler nethandler;
    
    public OptifineAPI() {
        OptifineAPI.instance = this;
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        OptifineAPI.nethandler.initialize();
    }
}
