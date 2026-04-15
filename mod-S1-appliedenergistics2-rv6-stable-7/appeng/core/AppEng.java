// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import net.minecraft.command.ICommand;
import appeng.server.AECommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import appeng.hooks.TickHandler;
import net.minecraftforge.fml.common.event.FMLServerStoppedEvent;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import appeng.core.worlddata.WorldData;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import appeng.core.sync.network.NetworkHandler;
import net.minecraftforge.fml.common.network.IGuiHandler;
import appeng.core.sync.GuiBridge;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import appeng.core.crash.IntegrationCrashEnhancement;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import appeng.services.export.ExportProcess;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.util.List;
import java.util.Collection;
import com.google.common.collect.Lists;
import appeng.api.AEApi;
import java.util.concurrent.TimeUnit;
import appeng.services.VersionChecker;
import appeng.util.Platform;
import appeng.integration.IntegrationRegistry;
import appeng.integration.IntegrationType;
import appeng.core.features.AEFeature;
import appeng.services.export.ForgeExportConfig;
import appeng.services.version.VersionCheckerConfig;
import net.minecraftforge.common.config.Configuration;
import com.google.common.base.Stopwatch;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import appeng.core.stats.AdvancementTriggers;
import net.minecraft.world.DimensionType;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.ICrashCallable;
import appeng.core.crash.ModCrashEnhancement;
import appeng.core.crash.CrashInfo;
import net.minecraftforge.fml.common.FMLCommonHandler;
import appeng.services.export.ExportConfig;
import java.io.File;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "appliedenergistics2", acceptedMinecraftVersions = "[1.12.2]", name = "Applied Energistics 2", version = "rv6-stable-7", dependencies = "required-after:forge@[14.23.5.2768,15.0.0.0);after:ctm@[MC1.12.2-0.3.1.16,);", guiFactory = "appeng.client.gui.config.AEConfigGuiFactory", certificateFingerprint = "dfa4d3ac143316c6f32aa1a1beda1e34d42132e5")
public final class AppEng
{
    @SidedProxy(clientSide = "appeng.client.ClientHelper", serverSide = "appeng.server.ServerHelper", modId = "appliedenergistics2")
    public static CommonHelper proxy;
    public static final String MOD_ID = "appliedenergistics2";
    public static final String MOD_NAME = "Applied Energistics 2";
    public static final String ASSETS = "appliedenergistics2:";
    private static final String FORGE_CURRENT_VERSION = "14.23.5.2768";
    private static final String FORGE_MAX_VERSION = "15.0.0.0";
    public static final String MOD_DEPENDENCIES = "required-after:forge@[14.23.5.2768,15.0.0.0);after:ctm@[MC1.12.2-0.3.1.16,);";
    @Nonnull
    private static final AppEng INSTANCE;
    private final Registration registration;
    private File configDirectory;
    private ExportConfig exportConfig;
    
    private AppEng() {
        FMLCommonHandler.instance().registerCrashCallable((ICrashCallable)new ModCrashEnhancement(CrashInfo.MOD_VERSION));
        this.registration = new Registration();
        MinecraftForge.EVENT_BUS.register((Object)this.registration);
    }
    
    @Nonnull
    @Mod.InstanceFactory
    public static AppEng instance() {
        return AppEng.INSTANCE;
    }
    
    public Biome getStorageBiome() {
        return this.registration.storageBiome;
    }
    
    public DimensionType getStorageDimensionType() {
        return this.registration.storageDimensionType;
    }
    
    public int getStorageDimensionID() {
        return this.registration.storageDimensionID;
    }
    
    public AdvancementTriggers getAdvancementTriggers() {
        return this.registration.advancementTriggers;
    }
    
    @Mod.EventHandler
    private void preInit(final FMLPreInitializationEvent event) {
        final Stopwatch watch = Stopwatch.createStarted();
        this.configDirectory = new File(event.getModConfigurationDirectory().getPath(), "AppliedEnergistics2");
        final File configFile = new File(this.configDirectory, "AppliedEnergistics2.cfg");
        final File facadeFile = new File(this.configDirectory, "Facades.cfg");
        final File versionFile = new File(this.configDirectory, "VersionChecker.cfg");
        final File recipeFile = new File(this.configDirectory, "CustomRecipes.cfg");
        final Configuration recipeConfiguration = new Configuration(recipeFile);
        AEConfig.init(configFile);
        FacadeConfig.init(facadeFile);
        final VersionCheckerConfig versionCheckerConfig = new VersionCheckerConfig(versionFile);
        this.exportConfig = new ForgeExportConfig(recipeConfiguration);
        AELog.info("Pre Initialization ( started )", new Object[0]);
        CreativeTab.init();
        if (AEConfig.instance().isFeatureEnabled(AEFeature.FACADES)) {
            CreativeTabFacade.init();
        }
        for (final IntegrationType type : IntegrationType.values()) {
            IntegrationRegistry.INSTANCE.add(type);
        }
        this.registration.preInitialize(event);
        if (Platform.isClient()) {
            AppEng.proxy.preinit();
        }
        IntegrationRegistry.INSTANCE.preInit();
        if (versionCheckerConfig.isVersionCheckingEnabled()) {
            final VersionChecker versionChecker = new VersionChecker(versionCheckerConfig);
            final Thread versionCheckerThread = new Thread(versionChecker);
            this.startService("AE2 VersionChecker", versionCheckerThread);
        }
        AELog.info("Pre Initialization ( ended after " + watch.elapsed(TimeUnit.MILLISECONDS) + "ms )", new Object[0]);
        final List<Object> injectables = Lists.newArrayList(new Object[] { AEApi.instance() });
        new PluginLoader().loadPlugins(injectables, event.getAsmData());
    }
    
    private void startService(final String serviceName, final Thread thread) {
        thread.setName(serviceName);
        thread.setPriority(1);
        AELog.info("Starting " + serviceName, new Object[0]);
        thread.start();
    }
    
    @Mod.EventHandler
    private void init(final FMLInitializationEvent event) {
        final Stopwatch start = Stopwatch.createStarted();
        AELog.info("Initialization ( started )", new Object[0]);
        AppEng.proxy.init();
        if (this.exportConfig.isExportingItemNamesEnabled()) {
            if (FMLCommonHandler.instance().getSide().isClient()) {
                final ExportProcess process = new ExportProcess(this.configDirectory, this.exportConfig);
                final Thread exportProcessThread = new Thread(process);
                this.startService("AE2 CSV Export", exportProcessThread);
            }
            else {
                AELog.info("Disabling item.csv export for custom recipes, since creative tab information is only available on the client.", new Object[0]);
            }
        }
        this.registration.initialize(event, this.configDirectory);
        IntegrationRegistry.INSTANCE.init();
        AELog.info("Initialization ( ended after " + start.elapsed(TimeUnit.MILLISECONDS) + "ms )", new Object[0]);
    }
    
    @Mod.EventHandler
    private void postInit(final FMLPostInitializationEvent event) {
        final Stopwatch start = Stopwatch.createStarted();
        AELog.info("Post Initialization ( started )", new Object[0]);
        this.registration.postInit(event);
        IntegrationRegistry.INSTANCE.postInit();
        FMLCommonHandler.instance().registerCrashCallable((ICrashCallable)new IntegrationCrashEnhancement());
        AppEng.proxy.postInit();
        AEConfig.instance().save();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)GuiBridge.GUI_Handler);
        NetworkHandler.init("AE2");
        AELog.info("Post Initialization ( ended after " + start.elapsed(TimeUnit.MILLISECONDS) + "ms )", new Object[0]);
    }
    
    @Mod.EventHandler
    private void handleIMCEvent(final FMLInterModComms.IMCEvent event) {
        final IMCHandler imcHandler = new IMCHandler();
        imcHandler.handleIMCEvent(event);
    }
    
    @Mod.EventHandler
    private void serverAboutToStart(final FMLServerAboutToStartEvent evt) {
        WorldData.onServerAboutToStart(evt.getServer());
    }
    
    @Mod.EventHandler
    private void serverStopping(final FMLServerStoppingEvent event) {
        WorldData.instance().onServerStopping();
    }
    
    @Mod.EventHandler
    private void serverStopped(final FMLServerStoppedEvent event) {
        WorldData.instance().onServerStoppped();
        TickHandler.INSTANCE.shutdown();
    }
    
    @Mod.EventHandler
    private void serverStarting(final FMLServerStartingEvent evt) {
        evt.registerServerCommand((ICommand)new AECommand(evt.getServer()));
    }
    
    static {
        INSTANCE = new AppEng();
    }
}
