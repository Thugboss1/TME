// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore;

import com.zeitheron.hammercore.lib.zlib.database.SafeStore;
import java.util.function.Supplier;
import net.minecraft.util.text.TextFormatting;
import java.util.Arrays;
import net.minecraftforge.fml.common.ICrashCallable;
import org.apache.logging.log4j.LogManager;
import com.zeitheron.hammercore.utils.HammerCoreUtils;
import java.util.HashMap;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import java.util.Collections;
import com.zeitheron.hammercore.api.mhb.IRayCubeRegistry;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.internal.opts.PacketReqOpts;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.registries.IForgeRegistry;
import java.util.function.Consumer;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zeitheron.hammercore.world.WorldGenHelper;
import net.minecraftforge.fml.common.event.FMLServerStoppedEvent;
import org.xml.sax.SAXException;
import java.io.IOException;
import com.zeitheron.hammercore.internal.chunk.ChunkLoaderHC;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import com.zeitheron.hammercore.command.CommandReloadTickRates;
import com.zeitheron.hammercore.command.CommandLyingItem;
import com.zeitheron.hammercore.command.CommandExportStructure;
import com.zeitheron.hammercore.command.CommandSetLootTable;
import com.zeitheron.hammercore.command.CommandPosToLong;
import com.zeitheron.hammercore.command.CommandSetEnchantmentColor;
import com.zeitheron.hammercore.command.CommandLoadChunk;
import com.zeitheron.hammercore.command.CommandTimeToTicks;
import com.zeitheron.hammercore.command.CommandBuildStructure;
import net.minecraft.command.ICommand;
import com.zeitheron.hammercore.command.CommandTPX;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import com.zeitheron.hammercore.utils.structure.StructureAPI;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.zeitheron.hammercore.world.WorldGenHammerCore;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import com.zeitheron.hammercore.utils.recipes.BrewingRecipe;
import net.minecraftforge.fml.common.network.IGuiHandler;
import com.zeitheron.hammercore.internal.GuiManager;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.zeitheron.hammercore.internal.init.ManualHC;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.ModMetadata;
import java.util.Iterator;
import com.zeitheron.hammercore.api.GameRules;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.internal.init.ItemsHC;
import com.zeitheron.hammercore.internal.SimpleRegistration;
import com.zeitheron.hammercore.internal.init.BlocksHC;
import com.zeitheron.hammercore.api.ILog;
import com.zeitheron.hammercore.api.WrappedFMLLog;
import com.zeitheron.hammercore.api.RequiredDeps;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.zeitheron.hammercore.event.GetAllRequiredApisEvent;
import net.minecraftforge.common.MinecraftForge;
import com.zeitheron.hammercore.utils.recipes.helper.RegisterRecipes;
import com.zeitheron.hammercore.api.mhb.RaytracePlugin;
import net.minecraftforge.common.config.Configuration;
import java.util.ArrayList;
import com.zeitheron.hammercore.utils.charging.ItemChargeHelper;
import com.zeitheron.hammercore.world.data.PerChunkDataManager;
import net.minecraftforge.fml.common.ProgressManager;
import com.zeitheron.hammercore.cfg.tickslip.TickSlipConfig;
import java.io.File;
import com.zeitheron.hammercore.cfg.IConfigReloadListener;
import com.zeitheron.hammercore.cfg.HCModConfigurations;
import com.zeitheron.hammercore.annotations.MCFBus;
import com.zeitheron.hammercore.utils.AnnotatedInstanceUtil;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.zeitheron.hammercore.fluiddict.FluidDictionary;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import net.minecraftforge.fml.common.event.FMLFingerprintViolationEvent;
import com.zeitheron.hammercore.utils.recipes.helper.RecipeRegistry;
import com.zeitheron.hammercore.cfg.ConfigHolder;
import com.zeitheron.hammercore.api.mhb.IRayRegistry;
import org.apache.logging.log4j.Logger;
import com.zeitheron.hammercore.api.HammerCoreAPI;
import com.zeitheron.hammercore.api.IHammerCoreAPI;
import net.minecraft.creativetab.CreativeTabs;
import com.zeitheron.hammercore.proxy.NativeProxy_Common;
import com.zeitheron.hammercore.proxy.PipelineProxy_Common;
import com.zeitheron.hammercore.proxy.BookProxy_Common;
import com.zeitheron.hammercore.proxy.ParticleProxy_Common;
import com.zeitheron.hammercore.proxy.AudioProxy_Common;
import net.minecraftforge.fml.common.SidedProxy;
import com.zeitheron.hammercore.proxy.RenderProxy_Common;
import com.zeitheron.hammercore.api.IProcess;
import java.util.Map;
import com.zeitheron.hammercore.lib.zlib.weupnp.AttuneResult;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "hammercore", version = "2.0.6.28", name = "Hammer Core", guiFactory = "com.zeitheron.hammercore.cfg.gui.GuiConfigFactory", certificateFingerprint = "9f5e2a811a8332a842b34f6967b7db0ac4f24856", updateJSON = "http://dccg.herokuapp.com/api/fmluc/247401", acceptedMinecraftVersions = "[1.12.2]")
public class HammerCore
{
    public static final String CERTIFICATE_FINGERPRINT = "9f5e2a811a8332a842b34f6967b7db0ac4f24856";
    public static final List<AttuneResult> closeAfterLogoff;
    public static boolean invalidCertificate;
    public static final Map<String, String> invalidCertificates;
    public static final List<IProcess> updatables;
    @SidedProxy(modId = "hammercore", clientSide = "com.zeitheron.hammercore.proxy.RenderProxy_Client", serverSide = "com.zeitheron.hammercore.proxy.RenderProxy_Common")
    public static RenderProxy_Common renderProxy;
    @SidedProxy(modId = "hammercore", clientSide = "com.zeitheron.hammercore.proxy.AudioProxy_Client", serverSide = "com.zeitheron.hammercore.proxy.AudioProxy_Common")
    public static AudioProxy_Common audioProxy;
    @SidedProxy(modId = "hammercore", clientSide = "com.zeitheron.hammercore.proxy.ParticleProxy_Client", serverSide = "com.zeitheron.hammercore.proxy.ParticleProxy_Common")
    public static ParticleProxy_Common particleProxy;
    @SidedProxy(modId = "hammercore", clientSide = "com.zeitheron.hammercore.proxy.BookProxy_Client", serverSide = "com.zeitheron.hammercore.proxy.BookProxy_Common")
    public static BookProxy_Common bookProxy;
    @SidedProxy(modId = "hammercore", clientSide = "com.zeitheron.hammercore.proxy.PipelineProxy_Client", serverSide = "com.zeitheron.hammercore.proxy.PipelineProxy_Common")
    public static PipelineProxy_Common pipelineProxy;
    @SidedProxy(modId = "hammercore", clientSide = "com.zeitheron.hammercore.proxy.NativeProxy_Client", serverSide = "com.zeitheron.hammercore.proxy.NativeProxy_Common")
    public static NativeProxy_Common nativeProxy;
    @Mod.Instance("hammercore")
    public static HammerCore instance;
    public static final CreativeTabs tab;
    public static final Map<IHammerCoreAPI, HammerCoreAPI> APIS;
    public static final Logger LOG;
    private List<IRayRegistry> raytracePlugins;
    private List<ConfigHolder> configListeners;
    private List<RecipeRegistry> recipeRegistries;
    public List<Object> MCFBusObjects;
    public static int client_ticks;
    private static final byte[][] data;
    public static final List<String> DRAGONS;
    private static final HCAuthor[] HCAUTHORS;
    public static final List<String> AUTHORS;
    
    @Mod.EventHandler
    public void certificateViolation(final FMLFingerprintViolationEvent e) {
        HammerCore.LOG.warn("*****************************");
        HammerCore.LOG.warn("WARNING: Somebody has been tampering with HammerCore jar!");
        HammerCore.LOG.warn("It is highly recommended that you redownload mod from https://www.curseforge.com/projects/247401 !");
        HammerCore.LOG.warn("*****************************");
        HammerCore.invalidCertificate = true;
        HammerCore.invalidCertificates.put("hammercore", "https://www.curseforge.com/projects/247401");
    }
    
    @Mod.EventHandler
    public void construct(final FMLConstructionEvent e) {
        HammerCore.renderProxy.construct();
        HammerCore.audioProxy.construct();
        if (!FluidRegistry.isUniversalBucketEnabled()) {
            FluidRegistry.enableUniversalBucket();
        }
        new FluidDictionary();
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent e) {
        final List<IHammerCoreAPI> apis = AnnotatedInstanceUtil.getInstances(e.getAsmData(), HammerCoreAPI.class, IHammerCoreAPI.class);
        final List<Object> instances = AnnotatedInstanceUtil.getInstances(e.getAsmData(), MCFBus.class, Object.class);
        this.MCFBusObjects = instances;
        final List<Object> toRegister = instances;
        final List<IConfigReloadListener> listeners = AnnotatedInstanceUtil.getInstances(e.getAsmData(), HCModConfigurations.class, IConfigReloadListener.class);
        HammerCore.renderProxy.preInit(e.getAsmData());
        TickSlipConfig.reload(new File(e.getModConfigurationDirectory(), "hammercore" + File.separator + "tile_entity_tick_slip.json"));
        toRegister.add(this);
        final ProgressManager.ProgressBar bar = ProgressManager.push("Loading", 6 + apis.size() + toRegister.size() + listeners.size());
        bar.step("Registering Chunk Storage");
        PerChunkDataManager.register();
        bar.step("Loading ItemChargeHelper modules");
        ItemChargeHelper.preInit(e.getAsmData());
        this.configListeners = new ArrayList<ConfigHolder>();
        int i = 0;
        for (final IConfigReloadListener listener : listeners) {
            ++i;
            bar.step("Registering Custom Configs (" + i + "/" + listeners.size() + ")");
            final ConfigHolder h = new ConfigHolder(listener, new Configuration(listener.getSuggestedConfigurationFile()));
            h.reload();
            this.configListeners.add(h);
            HammerCore.LOG.info("Added \"" + h.listener.getClass().getName() + "\" to Hammer Core Simple Configs.");
        }
        this.raytracePlugins = AnnotatedInstanceUtil.getInstances(e.getAsmData(), RaytracePlugin.class, IRayRegistry.class);
        this.recipeRegistries = AnnotatedInstanceUtil.getInstances(e.getAsmData(), RegisterRecipes.class, RecipeRegistry.class);
        i = 0;
        for (final Object o : toRegister) {
            ++i;
            bar.step("Registering Objects to Event Bus (" + i + "/" + toRegister.size() + ")");
            MinecraftForge.EVENT_BUS.register(o);
            final MCFBus bus = toRegister.getClass().getDeclaredAnnotation(MCFBus.class);
            if (bus == null || bus.log()) {
                HammerCore.LOG.info("Added \"" + o + "\" to MCF Event Bus.");
            }
        }
        HammerCore.LOG.info("Added " + toRegister.size() + " object to MCF Event Bus.");
        final GetAllRequiredApisEvent evt = new GetAllRequiredApisEvent();
        MinecraftForge.EVENT_BUS.post((Event)evt);
        RequiredDeps.addRequests(evt);
        i = 0;
        for (final IHammerCoreAPI api : apis) {
            ++i;
            bar.step("Registering external libraries (" + i + "/" + apis.size() + ")");
            final HammerCoreAPI apia = api.getClass().getAnnotation(HammerCoreAPI.class);
            if (apia != null) {
                final WrappedFMLLog log = new WrappedFMLLog(apia.name());
                api.init(log, apia.version());
                HammerCore.APIS.put(api, apia);
            }
        }
        bar.step("Registering Blocks");
        SimpleRegistration.registerFieldBlocksFrom(BlocksHC.class, "hammercore", HammerCore.tab);
        bar.step("Registering Items");
        SimpleRegistration.registerFieldItemsFrom(ItemsHC.class, "hammercore", HammerCore.tab);
        bar.step("Setting up Network");
        HCNet.INSTANCE.init();
        bar.step("Registering GameRules");
        GameRules.registerGameRule(new GameRules.GameRuleEntry("hc_rainfall", true, "gamerules.hc_rainfall", GameRules.ValueType.BOOLEAN_VALUE));
        GameRules.registerGameRule(new GameRules.GameRuleEntry("hc_falldamagemult", 1.0f, "gamerules.hc_falldamagemult", GameRules.ValueType.DECIMAL_VALUE));
        final ModMetadata meta = e.getModMetadata();
        meta.autogenerated = false;
        meta.version = "2.0.6.28";
        meta.description = "Core used by most of Zeitheron's Mods. ";
        meta.authorList = getHCAuthorsArray();
        ProgressManager.pop(bar);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent e) {
        HammerCore.renderProxy.init();
        HammerCore.bookProxy.init();
        ManualHC.register();
        for (final RecipeRegistry r : this.recipeRegistries) {
            r.oredict();
        }
        for (final RecipeRegistry r : this.recipeRegistries) {
            r.smelting();
        }
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)HammerCore.instance, (IGuiHandler)new GuiManager());
        BrewingRecipeRegistry.addRecipe((IBrewingRecipe)BrewingRecipe.INSTANCE);
        GameRegistry.registerWorldGenerator((IWorldGenerator)new WorldGenHammerCore(), 0);
        StructureAPI.registerSpawnableStructure(new ResourceLocation("hammercore", "well"));
        FMLInterModComms.sendFunctionMessage("theoneprobe", "getTheOneProbe", "com.zeitheron.hammercore.compat.top.GetTOP");
        FMLInterModComms.sendMessage("waila", "register", "com.zeitheron.hammercore.compat.waila.GetWaila.register");
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent e) {
        HammerCore.renderProxy.postInit();
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent e) {
        HammerCore.renderProxy.loadComplete();
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent e) {
        e.registerServerCommand((ICommand)new CommandTPX());
        e.registerServerCommand((ICommand)new CommandBuildStructure());
        e.registerServerCommand((ICommand)new CommandTimeToTicks());
        e.registerServerCommand((ICommand)new CommandLoadChunk());
        e.registerServerCommand((ICommand)new CommandSetEnchantmentColor());
        e.registerServerCommand((ICommand)new CommandPosToLong());
        e.registerServerCommand((ICommand)new CommandSetLootTable());
        e.registerServerCommand((ICommand)new CommandExportStructure());
        e.registerServerCommand((ICommand)new CommandLyingItem());
        e.registerServerCommand((ICommand)new CommandReloadTickRates());
        this.reloadPlugins();
    }
    
    @Mod.EventHandler
    public void serverStarted(final FMLServerStartedEvent e) {
        GameRules.load(FMLCommonHandler.instance().getMinecraftServerInstance());
    }
    
    @Mod.EventHandler
    public void serverStop(final FMLServerStoppingEvent evt) {
        ChunkLoaderHC.INSTANCE.isAlive();
        GameRules.cleanup();
        HammerCore.closeAfterLogoff.forEach(r -> {
            try {
                HammerCore.LOG.info("Closing port " + r.getInternalPort() + " on " + r.getProtocol());
                r.undo();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            catch (final SAXException e2) {
                e2.printStackTrace();
            }
            return;
        });
        HammerCore.closeAfterLogoff.clear();
    }
    
    @Mod.EventHandler
    public void serverStopped(final FMLServerStoppedEvent e) {
        WorldGenHelper.CHUNKLOADERS.clear();
    }
    
    @SubscribeEvent
    public void getApis(final GetAllRequiredApisEvent evt) {
    }
    
    @SubscribeEvent
    public void recipesEvent(final RegistryEvent.Register<IRecipe> reg) {
        final IForgeRegistry<IRecipe> fr = (IForgeRegistry<IRecipe>)reg.getRegistry();
        fr.register(SimpleRegistration.parseShapelessRecipe(new ItemStack((Item)ItemsHC.MANUAL), new ItemStack(Items.field_151099_bA), OreDictionary.doesOreNameExist("gearIron") ? "gearIron" : "ingotIron").setRegistryName("hammercore", "manual"));
        if (ItemsHC.WRENCH != null) {
            fr.register(SimpleRegistration.parseShapedRecipe(new ItemStack((Item)ItemsHC.WRENCH), " i ", " gi", "i  ", 'i', OreDictionary.doesOreNameExist("stickIron") ? "stickIron" : "ingotIron", 'g', OreDictionary.doesOreNameExist("gearIron") ? "gearIron" : "ingotIron").setRegistryName("hammercore", "wrench"));
        }
        for (final RecipeRegistry rr : this.recipeRegistries) {
            rr.collect().stream().filter(r -> r != null && r.getRegistryName() != null).forEach((Consumer<? super IRecipe>)fr::register);
        }
        SimpleRegistration.$addRegisterRecipes((Consumer<IRecipe>)fr::register);
    }
    
    @SubscribeEvent
    public void playerConnected(final PlayerEvent.PlayerLoggedInEvent evt) {
        if (evt.player instanceof EntityPlayerMP) {
            HCNet.INSTANCE.sendTo(new PacketReqOpts(), (EntityPlayerMP)evt.player);
        }
        final EntityPlayer client = HammerCore.renderProxy.getClientPlayer();
        if (client != null && client.func_146103_bH().getId().equals(evt.player.func_146103_bH().getId())) {
            return;
        }
    }
    
    @SubscribeEvent
    public void serverTick(final TickEvent.ServerTickEvent evt) {
        if (evt.side == Side.SERVER) {
            if (evt.phase == TickEvent.Phase.START) {
                ChunkLoaderHC.INSTANCE.update();
            }
            for (int i = 0; evt.phase == TickEvent.Phase.START && i < HammerCore.updatables.size(); ++i) {
                try {
                    final IProcess upd = HammerCore.updatables.get(i);
                    upd.update();
                    if (!upd.isAlive()) {
                        upd.onKill();
                        HammerCore.updatables.remove(i);
                    }
                }
                catch (final Throwable t) {}
            }
        }
    }
    
    @Override
    public int hashCode() {
        return 6710886;
    }
    
    @SubscribeEvent
    public void configReloaded(final ConfigChangedEvent evt) {
        final String mid = evt.getModID();
        for (final ConfigHolder holder : this.configListeners) {
            if (holder.listener.getModid().equals(mid)) {
                holder.reload();
            }
        }
    }
    
    public void reloadPlugins() {
        RayCubeRegistry.instance.cubes.clear();
        RayCubeRegistry.instance.mgrs.clear();
        for (final IRayRegistry reg : this.raytracePlugins) {
            HammerCore.LOG.info("Registering raytrace plugin: " + reg.getClass().getName() + " ...");
            final long start = System.currentTimeMillis();
            reg.registerCubes(RayCubeRegistry.instance);
            HammerCore.LOG.info("Registered raytrace  plugin: " + reg.getClass().getName() + " in " + (System.currentTimeMillis() - start) + " ms");
        }
    }
    
    public static HCAuthor[] getHCAuthors() {
        return HammerCore.HCAUTHORS.clone();
    }
    
    public static List<String> getHCAuthorsArray() {
        final List<String> a = new ArrayList<String>();
        for (final HCAuthor h : HammerCore.HCAUTHORS) {
            if (h.isAuthor()) {
                a.add(h.getUsername());
            }
        }
        return Collections.unmodifiableList((List<? extends String>)a);
    }
    
    public static String getHCMainDev() {
        return HammerCore.HCAUTHORS[0].getUsername();
    }
    
    static {
        closeAfterLogoff = new ArrayList<AttuneResult>();
        HammerCore.invalidCertificate = false;
        invalidCertificates = new HashMap<String, String>();
        updatables = new ArrayList<IProcess>(16);
        tab = HammerCoreUtils.createDynamicCreativeTab("hammercore", 60);
        APIS = new HashMap<IHammerCoreAPI, HammerCoreAPI>();
        LOG = LogManager.getLogger("HammerCore");
        FMLCommonHandler.instance().registerCrashCallable((ICrashCallable)new CrashUtil());
        HammerCore.client_ticks = 0;
        data = new byte[][] { { -109, -99, 124, -113, -102, 6, -25, -55, 55, 52, 30, 111, 71, 124, 80, -4, -112, 87, 60, -106, -11, 17, -115, 106, -46, -101, 21, 83, -55, -68, 92, -101, -41, 121, -96, 23, 8, 7, 77, 96, -37, 22, -60, -63, -127, 80, -66, -70 } };
        DRAGONS = Arrays.asList(new String[0]);
        HCAUTHORS = new HCAuthor[] { new HCAuthor("Zeitheron", TextFormatting.DARK_PURPLE + "" + TextFormatting.ITALIC + "         " + TextFormatting.RESET + "   ", () -> {
                final float sine = 0.5f * ((float)Math.sin(Math.toRadians(16 * HammerCore.client_ticks)) + 1.0f);
                final int r = 16;
                final int g = 180;
                final int b = 205 + (int)(sine * 50.0f);
                return Integer.valueOf(ColorHelper.packRGB(r / 255.0f, g / 255.0f, b / 255.0f));
            }, true, HammerCore.data[0]) };
        AUTHORS = getHCAuthorsArray();
    }
    
    public static class HCAuthor
    {
        private final String username;
        private final String dname;
        private final Supplier<Integer> color;
        private final boolean isAuthor;
        private final SafeStore store;
        
        private HCAuthor(final String username, final String dname, final Supplier<Integer> color, final boolean isAuthor, final byte... passcode) {
            this.username = username;
            this.dname = dname;
            this.color = color;
            this.isAuthor = isAuthor;
            if (passcode.length > 0) {
                this.store = new SafeStore(passcode);
            }
            else {
                this.store = null;
            }
        }
        
        public SafeStore getStore() {
            return this.store;
        }
        
        public boolean isAuthor() {
            return this.isAuthor;
        }
        
        public String getUsername() {
            return this.username;
        }
        
        public String getDisplayName() {
            return this.dname;
        }
        
        public Supplier<Integer> getColor() {
            return this.color;
        }
    }
}
