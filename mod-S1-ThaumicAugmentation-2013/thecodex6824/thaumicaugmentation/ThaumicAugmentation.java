// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLFingerprintViolationEvent;
import net.minecraft.world.WorldServer;
import thecodex6824.thaumicaugmentation.server.command.TACommands;
import thecodex6824.thaumicaugmentation.common.world.feature.FractureUtils;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.world.WorldDataCache;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import thecodex6824.thaumicaugmentation.init.ResearchHandler;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import thecodex6824.thaumicaugmentation.common.event.WardEventHandlerNoCoremodFallback;
import thecodex6824.thaumicaugmentation.common.event.WardEventHandler;
import net.minecraftforge.common.MinecraftForge;
import thecodex6824.thaumicaugmentation.api.ThaumicAugmentationAPI;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thecodex6824.thaumicaugmentation.common.integration.IntegrationHandler;
import thecodex6824.thaumicaugmentation.init.LootHandler;
import thecodex6824.thaumicaugmentation.init.MiscHandler;
import thecodex6824.thaumicaugmentation.api.internal.IInternalMethodProvider;
import thecodex6824.thaumicaugmentation.api.internal.TAInternals;
import thecodex6824.thaumicaugmentation.common.internal.InternalMethodProvider;
import net.minecraftforge.fml.common.network.IGuiHandler;
import thecodex6824.thaumicaugmentation.init.GUIHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.init.WorldHandler;
import thecodex6824.thaumicaugmentation.init.CapabilityHandler;
import thecodex6824.thaumicaugmentation.common.TAConfigHolder;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import thecodex6824.thaumicaugmentation.init.proxy.ISidedProxy;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thaumicaugmentation", name = "Thaumic Augmentation", version = "1.12.2-2.0.13", useMetadata = true, certificateFingerprint = "8f678591ba6f78d579e553a8aa94b4c4766cb13d", acceptedMinecraftVersions = "[1.12.2]")
public class ThaumicAugmentation
{
    public static final String VERSION = "1.12.2-2.0.13";
    @Mod.Instance("thaumicaugmentation")
    public static ThaumicAugmentation instance;
    private static Logger logger;
    @SidedProxy(serverSide = "thecodex6824.thaumicaugmentation.init.proxy.ServerProxy", clientSide = "thecodex6824.thaumicaugmentation.init.proxy.ClientProxy")
    public static ISidedProxy proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ThaumicAugmentation.logger = event.getModLog();
        TAConfigHolder.preInit();
        CapabilityHandler.preInit();
        WorldHandler.preInit();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ThaumicAugmentation.instance, (IGuiHandler)new GUIHandler());
        TAInternals.setInternalMethodProvider(new InternalMethodProvider());
        MiscHandler.preInit();
        LootHandler.preInit();
        IntegrationHandler.preInit();
        if (!TAConfig.disableWardFocus.getValue()) {
            if (ThaumicAugmentationAPI.isCoremodAvailable()) {
                MinecraftForge.EVENT_BUS.register((Object)new WardEventHandler());
            }
            else {
                MinecraftForge.EVENT_BUS.register((Object)new WardEventHandlerNoCoremodFallback());
            }
        }
        ThaumicAugmentation.proxy.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        TANetwork.init();
        WorldHandler.init();
        ResearchHandler.init();
        MiscHandler.init();
        IntegrationHandler.init();
        ThaumicAugmentation.proxy.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        WorldHandler.postInit();
        IntegrationHandler.postInit();
        ThaumicAugmentation.proxy.postInit();
    }
    
    @Mod.EventHandler
    public static void onServerStarting(final FMLServerStartingEvent event) {
        for (final WorldServer world : event.getServer().field_71305_c) {
            WorldDataCache.addOrUpdateData((World)world);
        }
        FractureUtils.initDimensionCache();
        WorldDataCache.setInitialized();
        TACommands.registerCommands(event);
    }
    
    @Mod.EventHandler
    public static void onFingerPrintViolation(final FMLFingerprintViolationEvent event) {
        if (!event.isDirectory()) {
            final Logger tempLogger = LogManager.getLogger("thaumicaugmentation");
            tempLogger.warn("A file failed to match with the signing key.");
            tempLogger.warn("If you *know* this is a homebrew/custom build then this is expected, carry on.");
            tempLogger.warn("Otherwise, you might want to redownload this mod from the *official* CurseForge page.");
        }
    }
    
    public static Logger getLogger() {
        return ThaumicAugmentation.logger;
    }
    
    static {
        ThaumicAugmentation.proxy = null;
    }
}
