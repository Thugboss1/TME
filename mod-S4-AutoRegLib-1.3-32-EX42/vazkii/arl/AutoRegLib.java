// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "autoreglib", name = "AutoRegLib", version = "1.3-32", dependencies = "required-after:forge@[14.21.1.2387,)", acceptedMinecraftVersions = "[1.12.2]")
public class AutoRegLib
{
    public static final String MOD_ID = "autoreglib";
    public static final String MOD_NAME = "AutoRegLib";
    public static final String BUILD = "32";
    public static final String VERSION = "1.3-32";
    public static final String DEPENDENCIES = "required-after:forge@[14.21.1.2387,)";
    public static final String PROXY_COMMON = "vazkii.arl.CommonProxy";
    public static final String PROXY_CLIENT = "vazkii.arl.ClientProxy";
    @Mod.Instance("autoreglib")
    public static AutoRegLib instance;
    @SidedProxy(serverSide = "vazkii.arl.CommonProxy", clientSide = "vazkii.arl.ClientProxy")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        AutoRegLib.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        AutoRegLib.proxy.init(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        AutoRegLib.proxy.postInit(event);
    }
}
