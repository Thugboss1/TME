// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.core;

import org.apache.logging.log4j.LogManager;
import net.minecraft.command.ICommand;
import biomesoplenty.common.command.BOPCommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import biomesoplenty.common.init.ModCompatibility;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import biomesoplenty.common.init.ModCrafting;
import biomesoplenty.common.init.ModHandlers;
import biomesoplenty.common.init.ModVanillaCompat;
import biomesoplenty.common.init.ModBiomes;
import biomesoplenty.common.init.ModGenerators;
import biomesoplenty.common.init.ModBlockQueries;
import biomesoplenty.common.init.ModPotions;
import biomesoplenty.common.init.ModItems;
import biomesoplenty.common.init.ModEntities;
import biomesoplenty.common.init.ModSounds;
import biomesoplenty.common.init.ModBlocks;
import biomesoplenty.common.init.ModConfiguration;
import biomesoplenty.common.remote.TrailManager;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import java.io.File;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "biomesoplenty", version = "7.0.1.2444", name = "Biomes O' Plenty", dependencies = "required-after:forge@[14.23.5.2768,)", guiFactory = "biomesoplenty.client.gui.GuiBOPFactory", acceptedMinecraftVersions = "[1.12.2]")
public class BiomesOPlenty
{
    public static final String MOD_NAME = "Biomes O' Plenty";
    public static final String MOD_ID = "biomesoplenty";
    public static final String MOD_VERSION = "7.0.1.2444";
    public static final String GUI_FACTORY = "biomesoplenty.client.gui.GuiBOPFactory";
    @Mod.Instance("biomesoplenty")
    public static BiomesOPlenty instance;
    @SidedProxy(clientSide = "biomesoplenty.core.ClientProxy", serverSide = "biomesoplenty.core.CommonProxy")
    public static CommonProxy proxy;
    public static Logger logger;
    public static File configDirectory;
    
    @Mod.EventHandler
    public void construction(final FMLConstructionEvent event) {
        FluidRegistry.enableUniversalBucket();
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        BiomesOPlenty.configDirectory = new File(event.getModConfigurationDirectory(), "biomesoplenty");
        TrailManager.retrieveTrails();
        ModConfiguration.init(BiomesOPlenty.configDirectory);
        ModBlocks.init();
        ModSounds.init();
        ModEntities.init();
        ModItems.init();
        ModPotions.init();
        ModBlockQueries.init();
        ModGenerators.init();
        ModBiomes.init();
        ModVanillaCompat.init();
        ModHandlers.init();
        ModCrafting.init();
        BiomesOPlenty.proxy.registerRenderers();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        BiomesOPlenty.proxy.registerColouring();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ModCompatibility.postInit();
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new BOPCommand());
    }
    
    public File getConfigDirectory() {
        return BiomesOPlenty.configDirectory;
    }
    
    static {
        BiomesOPlenty.logger = LogManager.getLogger("biomesoplenty");
    }
}
