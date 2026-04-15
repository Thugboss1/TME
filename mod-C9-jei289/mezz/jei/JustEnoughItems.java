// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei;

import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.NetworkCheckHandler;
import mezz.jei.config.ServerInfo;
import net.minecraftforge.fml.relauncher.Side;
import java.util.Map;
import net.minecraftforge.fml.common.SidedProxy;
import mezz.jei.startup.ProxyCommon;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "jei", name = "Just Enough Items", version = "4.15.0.289", guiFactory = "mezz.jei.config.JEIModGuiFactory", acceptedMinecraftVersions = "[1.12.2,1.13)", dependencies = "required-after:forge@[14.23.5.2816,);")
public class JustEnoughItems
{
    @SidedProxy(clientSide = "mezz.jei.startup.ProxyCommonClient", serverSide = "mezz.jei.startup.ProxyCommon")
    private static ProxyCommon proxy;
    
    public static ProxyCommon getProxy() {
        return JustEnoughItems.proxy;
    }
    
    @NetworkCheckHandler
    public boolean checkModLists(final Map<String, String> modList, final Side side) {
        if (side == Side.SERVER) {
            final boolean jeiOnServer = modList.containsKey("jei");
            ServerInfo.onConnectedToServer(jeiOnServer);
        }
        return true;
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        JustEnoughItems.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        JustEnoughItems.proxy.init(event);
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        JustEnoughItems.proxy.loadComplete(event);
    }
}
