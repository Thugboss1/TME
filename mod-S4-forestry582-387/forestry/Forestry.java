// 
// Decompiled by Procyon v0.6.0
// 

package forestry;

import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import forestry.core.worldgen.WorldGenerator;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import forestry.core.advancements.AdvancementManager;
import net.minecraftforge.fml.common.network.IGuiHandler;
import forestry.core.gui.GuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import forestry.core.utils.MigrationHelper;
import forestry.core.config.GameMode;
import net.minecraftforge.fml.common.eventhandler.Event;
import forestry.api.core.ForestryEvent;
import forestry.core.proxy.Proxies;
import forestry.core.config.Config;
import forestry.core.multiblock.MultiblockEventHandler;
import forestry.core.EventHandlerCore;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.google.common.base.Preconditions;
import forestry.plugins.ForestryCompatPlugins;
import forestry.modules.ForestryModules;
import forestry.api.modules.IModuleContainer;
import forestry.modules.ModuleManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.core.errors.EnumErrorCode;
import forestry.core.climate.ClimateStateHelper;
import forestry.core.climate.ClimateFactory;
import forestry.api.climate.ClimateManager;
import forestry.core.climate.ClimateRoot;
import forestry.core.errors.ErrorStateRegistry;
import forestry.core.config.Constants;
import forestry.api.core.ForestryAPI;
import forestry.core.network.PacketHandler;
import javax.annotation.Nullable;
import java.io.File;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "forestry", name = "Forestry", version = "5.8.2.387", guiFactory = "forestry.core.config.ForestryGuiConfigFactory", acceptedMinecraftVersions = "[1.12.2,1.13.0)", dependencies = "required-after:forge@[14.23.4.2749,);after:jei@[4.12.0.0,);after:ic2;after:natura;after:toughasnails;after:techreborn;after:buildcraftenergy;before:binniecore@[2.5.1.184,)")
public class Forestry
{
    @Mod.Instance("forestry")
    public static Forestry instance;
    @Nullable
    private File configFolder;
    @Nullable
    private static PacketHandler packetHandler;
    
    public Forestry() {
        ForestryAPI.instance = this;
        ForestryAPI.forestryConstants = new Constants();
        ForestryAPI.errorStateRegistry = new ErrorStateRegistry();
        ClimateManager.climateRoot = (ForestryAPI.climateManager = ClimateRoot.getInstance());
        ClimateManager.climateFactory = ClimateFactory.INSTANCE;
        ClimateManager.stateHelper = ClimateStateHelper.INSTANCE;
        EnumErrorCode.init();
        FluidRegistry.enableUniversalBucket();
        MinecraftForge.EVENT_BUS.register((Object)this);
        final ModuleManager moduleManager = ModuleManager.getInstance();
        ((ModuleManager)(ForestryAPI.moduleManager = moduleManager)).registerContainers(new ForestryModules(), new ForestryCompatPlugins());
    }
    
    public static PacketHandler getPacketHandler() {
        Preconditions.checkNotNull((Object)Forestry.packetHandler);
        return Forestry.packetHandler;
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        Forestry.packetHandler = new PacketHandler();
        final EventHandlerCore eventHandlerCore = new EventHandlerCore();
        MinecraftForge.EVENT_BUS.register((Object)eventHandlerCore);
        MinecraftForge.EVENT_BUS.register((Object)new MultiblockEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)Config.class);
        Proxies.common.registerEventHandlers();
        this.configFolder = new File(event.getModConfigurationDirectory(), "forestry");
        Config.load(event.getSide());
        MinecraftForge.EVENT_BUS.post((Event)new ForestryEvent.PreInit(this, event));
        ModuleManager.runSetup(event);
        ModuleManager.getInternalHandler().runSetup();
        final String gameMode = Config.gameMode;
        Preconditions.checkNotNull((Object)gameMode);
        ForestryAPI.activeMode = new GameMode(gameMode);
        MigrationHelper.registerFixable();
        ModuleManager.getInternalHandler().runPreInit(event.getSide());
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void registerItems(final RegistryEvent.Register<Item> event) {
        ModuleManager.getInternalHandler().runRegisterBackpacksAndCrates();
    }
    
    @SubscribeEvent
    public void registerModels(final ModelRegistryEvent event) {
        Proxies.render.registerModels();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new GuiHandler());
        ModuleManager.getInternalHandler().runInit();
        Proxies.render.registerItemAndBlockColors();
        AdvancementManager.registerTriggers();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ModuleManager.getInternalHandler().runPostInit();
        final WorldGenerator worldGenerator = new WorldGenerator();
        GameRegistry.registerWorldGenerator((IWorldGenerator)worldGenerator, 0);
        Proxies.common.registerTickHandlers(worldGenerator);
        ModuleManager.getInternalHandler().processIMCMessages((ImmutableList<FMLInterModComms.IMCMessage>)FMLInterModComms.fetchRuntimeMessages(ForestryAPI.instance));
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        ModuleManager.serverStarting(event.getServer());
    }
    
    @Nullable
    public File getConfigFolder() {
        return this.configFolder;
    }
    
    @Mod.EventHandler
    public void processIMCMessages(final FMLInterModComms.IMCEvent event) {
        ModuleManager.getInternalHandler().processIMCMessages((ImmutableList<FMLInterModComms.IMCMessage>)event.getMessages());
    }
}
