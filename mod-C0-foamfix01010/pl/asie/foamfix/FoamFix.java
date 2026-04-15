// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix;

import java.util.HashMap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import pl.asie.foamfix.common.WorldNuller;
import pl.asie.foamfix.ghostbuster.GhostBusterEventHandler;
import pl.asie.foamfix.common.PropertyValueDeduplicator;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import org.apache.logging.log4j.LogManager;
import pl.asie.foamfix.api.FoamFixAPI;
import pl.asie.foamfix.common.FoamFixHelper;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.command.ICommand;
import pl.asie.foamfix.ghostbuster.CommandGhostBuster;
import pl.asie.foamfix.shared.FoamFixShared;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraft.init.Blocks;
import java.text.DecimalFormat;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraft.util.ResourceLocation;
import net.minecraft.tileentity.TileEntity;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "foamfix", name = "FoamFix", version = "0.10.10-1.12.2", acceptableRemoteVersions = "*", acceptedMinecraftVersions = "[1.12.2,1.13)", dependencies = "required:forge@[14.23.3.2673,);", guiFactory = "pl.asie.foamfix.client.gui.FoamFixGuiFactory")
public class FoamFix
{
    private static Item AIR;
    public static Map<Class<? extends TileEntity>, ResourceLocation> TILE_OVERRIDES;
    @SidedProxy(clientSide = "pl.asie.foamfix.ProxyClient", serverSide = "pl.asie.foamfix.ProxyCommon", modId = "foamfix")
    public static ProxyCommon proxy;
    public static Logger logger;
    public static int stage;
    public static boolean shouldFasterAnimation;
    private static final DecimalFormat RAM_SAVED_DF;
    
    public static Item getItemAir() {
        return (FoamFix.AIR == null) ? (FoamFix.AIR = Item.func_150898_a(Blocks.field_150350_a)) : FoamFix.AIR;
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        FoamFix.AIR = Item.func_150898_a(Blocks.field_150350_a);
        if (FoamFixShared.config.gbEnableWrapper) {
            event.registerServerCommand((ICommand)new CommandGhostBuster());
        }
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        FoamFixAPI.HELPER = new FoamFixHelper();
        FoamFix.logger = LogManager.getLogger("foamfix");
        FoamFix.stage = 0;
        FoamFixShared.config.init(event.getSuggestedConfigurationFile(), false);
        MinecraftForge.EVENT_BUS.register((Object)FoamFix.proxy);
        FoamFix.proxy.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        FoamFix.stage = 1;
        if (FoamFixShared.config.geDeduplicate) {
            final PropertyValueDeduplicator deduplicator = new PropertyValueDeduplicator();
            deduplicator.deduplicate();
            FoamFix.logger.info("Deduplicated " + deduplicator.successfuls + " property sets.");
        }
        if (FoamFixShared.config.gbEnableWrapper) {
            MinecraftForge.EVENT_BUS.register((Object)new GhostBusterEventHandler());
        }
        if (FoamFixShared.config.gbNotifyNonUnloadedWorlds) {
            WorldNuller.init();
        }
        MinecraftForge.EVENT_BUS.register((Object)FoamFix.proxy);
        FoamFix.proxy.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        FoamFix.stage = 2;
        FoamFix.proxy.postInit();
        if (FoamFixShared.config.twDisableRedstoneLight) {
            Blocks.field_150429_aA.func_149715_a(0.0f);
            Blocks.field_150416_aS.func_149715_a(0.0f);
            Blocks.field_150455_bV.func_149715_a(0.0f);
        }
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Mod.EventHandler
    public void serverStopping(final FMLServerStoppingEvent event) {
    }
    
    @SubscribeEvent
    public void configChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if ("foamfix".equals(event.getModID())) {
            FoamFixShared.config.reload();
            if (FoamFixShared.config.resourceDirty) {
                FoamFix.proxy.refreshResources();
                FoamFixShared.config.resourceDirty = false;
            }
        }
    }
    
    public static void updateRamSaved() {
    }
    
    static {
        FoamFix.TILE_OVERRIDES = new HashMap<Class<? extends TileEntity>, ResourceLocation>();
        FoamFix.shouldFasterAnimation = false;
        RAM_SAVED_DF = new DecimalFormat("0.#");
    }
}
