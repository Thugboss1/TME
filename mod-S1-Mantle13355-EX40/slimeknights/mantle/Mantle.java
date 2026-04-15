// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import slimeknights.mantle.common.CommonProxy;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "mantle", name = "Mantle", version = "1.12-1.3.3.55", dependencies = "required-after:forge@[14.21.1.2387,)", acceptedMinecraftVersions = "[1.12,1.13)")
public class Mantle
{
    public static final String modId = "mantle";
    public static final String modName = "Mantle";
    public static final String modVersion = "1.12-1.3.3.55";
    public static final Logger logger;
    @Mod.Instance("mantle")
    public static Mantle instance;
    @SidedProxy(clientSide = "slimeknights.mantle.client.ClientProxy", serverSide = "slimeknights.mantle.common.CommonProxy")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        Mantle.proxy.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        Mantle.proxy.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        Mantle.proxy.postInit();
    }
    
    static {
        logger = LogManager.getLogger("Mantle");
    }
}
