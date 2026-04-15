// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering;

import com.google.gson.JsonElement;
import blusunrize.immersiveengineering.common.items.ItemRevolver;
import java.io.Reader;
import com.google.gson.JsonStreamParser;
import java.io.InputStreamReader;
import java.net.URL;
import com.google.gson.Gson;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;
import blusunrize.immersiveengineering.common.IESaveData;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraft.command.ICommand;
import blusunrize.immersiveengineering.common.util.commands.CommandHandler;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLFingerprintViolationEvent;
import net.minecraftforge.fml.common.event.FMLModIdMappingEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import blusunrize.immersiveengineering.common.util.IEIMCHandler;
import blusunrize.immersiveengineering.common.util.network.MessageRevolverRotate;
import blusunrize.immersiveengineering.common.util.network.MessageMaintenanceKit;
import blusunrize.immersiveengineering.common.util.network.MessageSetGhostSlots;
import blusunrize.immersiveengineering.common.util.network.MessageObstructedConnection;
import blusunrize.immersiveengineering.common.util.network.MessageChemthrowerSwitch;
import blusunrize.immersiveengineering.common.util.network.MessageMagnetEquip;
import blusunrize.immersiveengineering.common.util.network.MessageBirthdayParty;
import blusunrize.immersiveengineering.common.util.network.MessageShaderManual;
import blusunrize.immersiveengineering.common.util.network.MessageNoSpamChatComponents;
import blusunrize.immersiveengineering.common.util.network.MessageRequestBlockUpdate;
import blusunrize.immersiveengineering.common.util.network.MessageMinecartShaderSync;
import blusunrize.immersiveengineering.common.util.network.MessageSkyhookSync;
import blusunrize.immersiveengineering.common.util.network.MessageSpeedloaderSync;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import net.minecraftforge.fml.relauncher.Side;
import blusunrize.immersiveengineering.common.util.network.MessageMineralListSync;
import blusunrize.immersiveengineering.common.util.IESounds;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import blusunrize.immersiveengineering.common.EventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import blusunrize.immersiveengineering.common.util.compat.IECompatModule;
import blusunrize.immersiveengineering.api.IEApi;
import java.util.Arrays;
import blusunrize.immersiveengineering.common.world.IEWorldGen;
import blusunrize.immersiveengineering.common.util.advancements.IEAdvancements;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.common.Config;
import blusunrize.immersiveengineering.common.util.IELogger;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.SidedProxy;
import blusunrize.immersiveengineering.common.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "immersiveengineering", name = "Immersive Engineering", version = "0.12-98", dependencies = "required-after:forge@[14.23.5.2820,);after:jei@[4.8,);after:railcraft;after:tconstruct@[1.12-2.7.1,);after:theoneprobe@[1.4.4,)", certificateFingerprint = "4cb49fcde3b43048c9889e0a3d083225da926334", acceptedMinecraftVersions = "[1.12,1.12.2]", updateJSON = "https://raw.githubusercontent.com/BluSunrize/ImmersiveEngineering/master/changelog.json")
public class ImmersiveEngineering
{
    public static final String MODID = "immersiveengineering";
    public static final String MODNAME = "Immersive Engineering";
    public static final String VERSION = "0.12-98";
    public static final int DATA_FIXER_VERSION = 1;
    @Mod.Instance("immersiveengineering")
    public static ImmersiveEngineering instance;
    @SidedProxy(clientSide = "blusunrize.immersiveengineering.client.ClientProxy", serverSide = "blusunrize.immersiveengineering.common.CommonProxy")
    public static CommonProxy proxy;
    public static final SimpleNetworkWrapper packetHandler;
    private static final String[] alternativeCerts;
    public static CreativeTabs creativeTab;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        IELogger.logger = event.getModLog();
        Config.preInit(event);
        IEContent.preInit();
        ImmersiveEngineering.proxy.preInit();
        IEAdvancements.preInit();
        for (final int b : Config.IEConfig.Ores.oreDimBlacklist) {
            IEWorldGen.oreDimBlacklist.add(b);
        }
        IEApi.modPreference = Arrays.asList(Config.IEConfig.preferredOres);
        IEApi.prefixToIngotMap.put("ingot", new Integer[] { 1, 1 });
        IEApi.prefixToIngotMap.put("nugget", new Integer[] { 1, 9 });
        IEApi.prefixToIngotMap.put("block", new Integer[] { 9, 1 });
        IEApi.prefixToIngotMap.put("plate", new Integer[] { 1, 1 });
        IEApi.prefixToIngotMap.put("wire", new Integer[] { 1, 2 });
        IEApi.prefixToIngotMap.put("gear", new Integer[] { 4, 1 });
        IEApi.prefixToIngotMap.put("rod", new Integer[] { 2, 1 });
        IEApi.prefixToIngotMap.put("fence", new Integer[] { 5, 3 });
        IECompatModule.doModulesPreInit();
        new ThreadContributorSpecialsDownloader();
        IEContent.preInitEnd();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        ImmersiveEngineering.proxy.preInitEnd();
        IEContent.init();
        final IEWorldGen ieWorldGen = new IEWorldGen();
        GameRegistry.registerWorldGenerator((IWorldGenerator)ieWorldGen, 0);
        MinecraftForge.EVENT_BUS.register((Object)ieWorldGen);
        MinecraftForge.EVENT_BUS.register((Object)new EventHandler());
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ImmersiveEngineering.instance, (IGuiHandler)ImmersiveEngineering.proxy);
        ImmersiveEngineering.proxy.init();
        IESounds.init();
        IECompatModule.doModulesInit();
        ImmersiveEngineering.proxy.initEnd();
        int messageId = 0;
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageMineralListSync.Handler.class, (Class)MessageMineralListSync.class, messageId++, Side.CLIENT);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageTileSync.HandlerServer.class, (Class)MessageTileSync.class, messageId++, Side.SERVER);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageTileSync.HandlerClient.class, (Class)MessageTileSync.class, messageId++, Side.CLIENT);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageSpeedloaderSync.Handler.class, (Class)MessageSpeedloaderSync.class, messageId++, Side.CLIENT);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageSkyhookSync.Handler.class, (Class)MessageSkyhookSync.class, messageId++, Side.CLIENT);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageMinecartShaderSync.HandlerServer.class, (Class)MessageMinecartShaderSync.class, messageId++, Side.SERVER);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageMinecartShaderSync.HandlerClient.class, (Class)MessageMinecartShaderSync.class, messageId++, Side.CLIENT);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageRequestBlockUpdate.Handler.class, (Class)MessageRequestBlockUpdate.class, messageId++, Side.SERVER);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageNoSpamChatComponents.Handler.class, (Class)MessageNoSpamChatComponents.class, messageId++, Side.CLIENT);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageShaderManual.HandlerServer.class, (Class)MessageShaderManual.class, messageId++, Side.SERVER);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageShaderManual.HandlerClient.class, (Class)MessageShaderManual.class, messageId++, Side.CLIENT);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageBirthdayParty.HandlerClient.class, (Class)MessageBirthdayParty.class, messageId++, Side.CLIENT);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageMagnetEquip.Handler.class, (Class)MessageMagnetEquip.class, messageId++, Side.SERVER);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageChemthrowerSwitch.Handler.class, (Class)MessageChemthrowerSwitch.class, messageId++, Side.SERVER);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageObstructedConnection.Handler.class, (Class)MessageObstructedConnection.class, messageId++, Side.CLIENT);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageSetGhostSlots.Handler.class, (Class)MessageSetGhostSlots.class, messageId++, Side.SERVER);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageMaintenanceKit.Handler.class, (Class)MessageMaintenanceKit.class, messageId++, Side.SERVER);
        ImmersiveEngineering.packetHandler.registerMessage((Class)MessageRevolverRotate.Handler.class, (Class)MessageRevolverRotate.class, messageId++, Side.SERVER);
        IEIMCHandler.init();
        IEIMCHandler.handleIMCMessages((ImmutableList<FMLInterModComms.IMCMessage>)FMLInterModComms.fetchRuntimeMessages((Object)ImmersiveEngineering.instance));
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        IEContent.postInit();
        ExcavatorHandler.recalculateChances(true);
        ImmersiveEngineering.proxy.postInit();
        IECompatModule.doModulesPostInit();
        ImmersiveEngineering.proxy.postInitEnd();
        ShaderRegistry.compileWeight();
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        IECompatModule.doModulesLoadComplete();
    }
    
    @Mod.EventHandler
    public void modIDMapping(final FMLModIdMappingEvent event) {
    }
    
    @Mod.EventHandler
    public void wrongSignature(final FMLFingerprintViolationEvent event) {
        System.out.println("[Immersive Engineering/Error] THIS IS NOT AN OFFICIAL BUILD OF IMMERSIVE ENGINEERING! Found these fingerprints: " + event.getFingerprints());
        for (final String altCert : ImmersiveEngineering.alternativeCerts) {
            if (event.getFingerprints().contains(altCert)) {
                System.out.println("[Immersive Engineering/Error] " + altCert + " is considered an alternative certificate (which may be ok to use in some cases). If you thought this was an official build you probably shouldn't use it.");
                break;
            }
        }
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        ImmersiveEngineering.proxy.serverStarting();
        event.registerServerCommand((ICommand)new CommandHandler(false));
    }
    
    @Mod.EventHandler
    public void serverStarted(final FMLServerStartedEvent event) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            final World world = FMLCommonHandler.instance().getMinecraftServerInstance().func_130014_f_();
            if (!world.field_72995_K) {
                IELogger.info((Object)"WorldData loading");
                for (final int dim : ImmersiveNetHandler.INSTANCE.getRelevantDimensions()) {
                    ImmersiveNetHandler.INSTANCE.clearAllConnections(dim);
                }
                IESaveData worldData = (IESaveData)world.func_72943_a((Class)IESaveData.class, "ImmersiveEngineering-SaveData");
                if (worldData == null) {
                    IELogger.info((Object)"WorldData not found");
                    worldData = new IESaveData("ImmersiveEngineering-SaveData");
                    world.func_72823_a("ImmersiveEngineering-SaveData", (WorldSavedData)worldData);
                }
                else {
                    IELogger.info((Object)"WorldData retrieved");
                }
                IESaveData.setInstance(world.field_73011_w.getDimension(), worldData);
            }
        }
        IEContent.refreshFluidReferences();
    }
    
    static {
        ImmersiveEngineering.instance = new ImmersiveEngineering();
        packetHandler = NetworkRegistry.INSTANCE.newSimpleChannel("immersiveengineering");
        FluidRegistry.enableUniversalBucket();
        alternativeCerts = new String[] { "7e11c175d1e24007afec7498a1616bef0000027d", "MavenKeyHere" };
        ImmersiveEngineering.creativeTab = new CreativeTabs("immersiveengineering") {
            public ItemStack func_78016_d() {
                return ItemStack.field_190927_a;
            }
            
            public ItemStack func_151244_d() {
                return new ItemStack((Block)IEContent.blockMetalDecoration0, 1, 0);
            }
        };
    }
    
    public static class ThreadContributorSpecialsDownloader extends Thread
    {
        public static ThreadContributorSpecialsDownloader activeThread;
        
        public ThreadContributorSpecialsDownloader() {
            this.setName("Immersive Engineering Contributors Thread");
            this.setDaemon(true);
            this.start();
            ThreadContributorSpecialsDownloader.activeThread = this;
        }
        
        @Override
        public void run() {
            final Gson gson = new Gson();
            try {
                IELogger.info((Object)"Attempting to download special revolvers from GitHub");
                final URL url = new URL("https://raw.githubusercontent.com/BluSunrize/ImmersiveEngineering/gh-pages/contributorRevolvers.json");
                final JsonStreamParser parser = new JsonStreamParser((Reader)new InputStreamReader(url.openStream()));
                while (parser.hasNext()) {
                    try {
                        final JsonElement je = parser.next();
                        final ItemRevolver.SpecialRevolver revolver = (ItemRevolver.SpecialRevolver)gson.fromJson(je, (Class)ItemRevolver.SpecialRevolver.class);
                        if (revolver == null) {
                            continue;
                        }
                        if (revolver.uuid != null) {
                            for (final String uuid : revolver.uuid) {
                                ItemRevolver.specialRevolvers.put((Object)uuid, (Object)revolver);
                            }
                        }
                        ItemRevolver.specialRevolversByTag.put(revolver.tag.isEmpty() ? revolver.flavour : revolver.tag, revolver);
                    }
                    catch (final Exception excepParse) {
                        IELogger.warn((Object)"Error on parsing a SpecialRevolver");
                    }
                }
            }
            catch (final Exception e) {
                IELogger.info((Object)"Could not load contributor+special revolver list.");
                e.printStackTrace();
            }
        }
    }
}
