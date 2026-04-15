// 
// Decompiled by Procyon v0.6.0
// 

package xaero.minimap;

import xaero.common.XaeroMinimapSession;
import xaero.common.patreon.PatreonMod;
import xaero.common.misc.Internet;
import xaero.common.server.level.LevelMapProperties;
import xaero.common.message.LevelMapPropertiesConsumer;
import xaero.common.events.FMLEventHandler;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import xaero.common.core.XaeroMinimapCore;
import xaero.common.interfaces.IInterfaceLoader;
import xaero.minimap.interfaces.MinimapInterfaceLoader;
import xaero.common.validator.WaypointCoordinateFieldValidator;
import xaero.common.validator.NumericFieldValidator;
import xaero.minimap.gui.MinimapGuiHelper;
import xaero.minimap.controls.MinimapControlsRegister;
import xaero.common.server.core.XaeroMinimapServerCore;
import xaero.common.XaeroMinimapCommonBase;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import xaero.common.patreon.Patreon;
import java.io.IOException;
import java.nio.file.Path;
import xaero.common.file.SimpleBackup;
import java.nio.file.LinkOption;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import net.minecraftforge.fml.relauncher.Side;
import xaero.common.events.RegistryEvents;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import xaero.common.server.XaeroMinimapServer;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import xaero.common.gui.widget.WidgetLoadingHandler;
import xaero.common.gui.widget.WidgetScreenHandler;
import xaero.common.mods.SupportMods;
import xaero.common.validator.FieldValidatorHolder;
import xaero.common.gui.GuiHelper;
import xaero.common.interfaces.InterfaceManager;
import xaero.common.interfaces.render.InterfaceRenderer;
import xaero.common.events.ForgeEventHandler;
import xaero.common.controls.ControlsRegister;
import xaero.common.settings.ModSettings;
import java.io.File;
import net.minecraftforge.fml.common.Mod;
import xaero.common.IXaeroMinimap;

@Mod(modid = "xaerominimap", name = "Xaero's Minimap", version = "21.15.0.1", guiFactory = "xaero.minimap.gui.ConfigGuiFactory", acceptedMinecraftVersions = "[1.12,1.12.2]", acceptableRemoteVersions = "*")
public class XaeroMinimap implements IXaeroMinimap
{
    @Mod.Instance("xaerominimap")
    public static XaeroMinimap instance;
    private static final String versionID_minecraft = "1.12";
    private static final String versionID_mod;
    private static final boolean versionID_fair;
    public static final String versionID;
    private int newestUpdateID;
    private boolean isOutdated;
    private String fileLayoutID;
    private String latestVersion;
    private String latestVersionMD5;
    private static final File old_optionsFile;
    private static final File oldConfigFile;
    private ModSettings settings;
    private String message;
    private ControlsRegister controlsRegister;
    private ForgeEventHandler events;
    protected InterfaceRenderer interfaceRenderer;
    protected InterfaceManager interfaces;
    private GuiHelper guiHelper;
    private FieldValidatorHolder fieldValidators;
    private SupportMods supportMods;
    private WidgetScreenHandler widgetScreenHandler;
    private WidgetLoadingHandler widgetLoader;
    private File modJAR;
    private File configFile;
    public File waypointsFile;
    public File waypointsFolder;
    private static SimpleNetworkWrapper network;
    private XaeroMinimapServer minimapServer;
    
    public XaeroMinimap() {
        this.isOutdated = true;
        this.fileLayoutID = (XaeroMinimap.versionID_fair ? "minimapfair" : "minimap");
        this.message = "";
        this.modJAR = null;
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) throws IOException {
        SupportMods.checkForMinimapDuplicates();
        XaeroMinimap.network = NetworkRegistry.INSTANCE.newSimpleChannel("xaerominimap:main");
        MinecraftForge.EVENT_BUS.register((Object)new RegistryEvents());
        if (event.getSide() == Side.SERVER) {
            return;
        }
        if (event.getSourceFile().getName().endsWith(".jar")) {
            this.modJAR = event.getSourceFile();
        }
        final Path config = event.getModConfigurationDirectory().toPath();
        this.waypointsFile = config.resolve("xaerowaypoints.txt").toFile();
        final String modId = this.getClass().getAnnotation(Mod.class).modid();
        new XaeroMinimapClient().preInit(event, modId, this);
        final Path wrongWaypointsFolder3 = config.resolve("XaeroWaypoints");
        Path wrongWaypointsFolder4;
        if (this.modJAR != null) {
            wrongWaypointsFolder4 = this.modJAR.toPath().getParent().resolve("XaeroWaypoints");
        }
        else {
            wrongWaypointsFolder4 = config.getParent().resolve("mods").resolve("XaeroWaypoints");
        }
        final Path wrongWaypointsFolder5 = new File(config.toFile().getCanonicalPath()).toPath().getParent().resolve("XaeroWaypoints");
        final Path wrongWaypointsFolder6 = config.getParent().resolve("XaeroWaypoints");
        this.waypointsFolder = new File("XaeroWaypoints").toPath().toAbsolutePath().toFile();
        if (XaeroMinimap.wrongWaypointsFile.exists() && !this.waypointsFile.exists()) {
            Files.move(XaeroMinimap.wrongWaypointsFile.toPath(), this.waypointsFile.toPath(), new CopyOption[0]);
        }
        if (XaeroMinimap.wrongWaypointsFolder.exists() && !this.waypointsFolder.exists()) {
            Files.move(XaeroMinimap.wrongWaypointsFolder.toPath(), this.waypointsFolder.toPath(), new CopyOption[0]);
        }
        else if (wrongWaypointsFolder4.toFile().exists() && !this.waypointsFolder.exists()) {
            Files.move(wrongWaypointsFolder4, this.waypointsFolder.toPath(), new CopyOption[0]);
        }
        else if (wrongWaypointsFolder3.toFile().exists() && !this.waypointsFolder.exists()) {
            Files.move(wrongWaypointsFolder3, this.waypointsFolder.toPath(), new CopyOption[0]);
        }
        else if (wrongWaypointsFolder5.toFile().exists() && !this.waypointsFolder.exists()) {
            Files.move(wrongWaypointsFolder5, this.waypointsFolder.toPath(), new CopyOption[0]);
        }
        else if (wrongWaypointsFolder6.toFile().exists() && !this.waypointsFolder.exists()) {
            Files.move(wrongWaypointsFolder6, this.waypointsFolder.toPath(), new CopyOption[0]);
        }
        final Path waypointsFolderBackup062020 = this.waypointsFolder.toPath().resolveSibling(this.waypointsFolder.getName() + "_BACKUP032021");
        if (!Files.exists(waypointsFolderBackup062020, new LinkOption[0]) && this.waypointsFolder.exists()) {
            System.out.println("Backing up XaeroWaypoints...");
            SimpleBackup.copyDirectoryWithContents(this.waypointsFolder.toPath(), waypointsFolderBackup062020, 32, new CopyOption[0]);
            System.out.println("Done backing up XaeroWaypoints!");
        }
        this.configFile = config.resolve("xaerominimap.txt").toFile();
        if (XaeroMinimap.oldConfigFile.exists() && !this.configFile.getAbsolutePath().equals(XaeroMinimap.oldConfigFile.getAbsolutePath())) {
            Files.move(XaeroMinimap.oldConfigFile.toPath(), this.configFile.toPath(), new CopyOption[0]);
        }
    }
    
    @Override
    public String getVersionsURL() {
        return "http://data.chocolateminecraft.com/Versions_" + Patreon.getKEY_VERSION() + "/Minimap.txt";
    }
    
    @Override
    public String getUpdateLink() {
        return "http://chocolateminecraft.com/update/minimap.html";
    }
    
    @Mod.EventHandler
    public void load(final FMLInitializationEvent event) throws IOException {
        new XaeroMinimapCommonBase().setup(event);
        if (event.getSide() == Side.SERVER) {
            (this.minimapServer = new XaeroMinimapServer(this)).load(event);
            XaeroMinimapServerCore.minimapServer = this.minimapServer;
            return;
        }
        Patreon.checkPatreon();
        Patreon.setRendersCapes(this.fileLayoutID);
        this.widgetScreenHandler = new WidgetScreenHandler();
        this.widgetLoader = new WidgetLoadingHandler(this.widgetScreenHandler);
        this.settings = new ModSettings(this);
        this.controlsRegister = new MinimapControlsRegister();
        this.guiHelper = new MinimapGuiHelper(this);
        this.fieldValidators = new FieldValidatorHolder(new NumericFieldValidator(), new WaypointCoordinateFieldValidator());
        this.interfaceRenderer = new InterfaceRenderer(this);
        final MinimapInterfaceLoader interfaceLoader = new MinimapInterfaceLoader();
        this.interfaces = new InterfaceManager(this, interfaceLoader);
        XaeroMinimapCore.modMain = this;
        if (XaeroMinimap.old_optionsFile.exists() && !this.configFile.exists()) {
            this.configFile.getParentFile().mkdirs();
            Files.move(XaeroMinimap.old_optionsFile.toPath(), this.configFile.toPath(), new CopyOption[0]);
        }
        if (XaeroMinimap.old_waypointsFile.exists() && !this.waypointsFile.exists()) {
            this.waypointsFile.getParentFile().mkdirs();
            Files.move(XaeroMinimap.old_waypointsFile.toPath(), this.waypointsFile.toPath(), new CopyOption[0]);
        }
    }
    
    @Mod.EventHandler
    public void load(final FMLPostInitializationEvent event) throws IOException {
        if (event.getSide() == Side.SERVER) {
            this.minimapServer.loadLater();
            this.minimapServer = null;
            return;
        }
        this.events = new ForgeEventHandler(this);
        MinecraftForge.EVENT_BUS.register((Object)this.events);
        MinecraftForge.EVENT_BUS.register((Object)new FMLEventHandler(this));
        XaeroMinimap.network.registerMessage((Class)LevelMapPropertiesConsumer.class, (Class)LevelMapProperties.class, 0, Side.CLIENT);
        this.settings.loadSettings();
        Internet.checkModVersion(this);
        if (this.isOutdated) {
            final PatreonMod patreonEntry = this.getPatreon();
            if (patreonEntry != null) {
                patreonEntry.modJar = this.modJAR;
                patreonEntry.currentVersion = XaeroMinimap.versionID;
                patreonEntry.latestVersion = this.latestVersion;
                patreonEntry.md5 = this.latestVersionMD5;
                patreonEntry.onVersionIgnore = new Runnable() {
                    @Override
                    public void run() {
                        ModSettings.ignoreUpdate = XaeroMinimap.this.newestUpdateID;
                        try {
                            XaeroMinimap.this.getSettings().saveSettings();
                        }
                        catch (final IOException e) {
                            e.printStackTrace();
                        }
                    }
                };
                Patreon.addOutdatedMod(patreonEntry);
            }
        }
        this.supportMods = new SupportMods(this);
    }
    
    @Override
    public SimpleNetworkWrapper getNetwork() {
        return XaeroMinimap.network;
    }
    
    @Override
    public File getOldOptionsFile() {
        return XaeroMinimap.old_optionsFile;
    }
    
    @Override
    public File getOldConfigFile() {
        return XaeroMinimap.oldConfigFile;
    }
    
    @Override
    public String getFileLayoutID() {
        return this.fileLayoutID;
    }
    
    @Override
    public File getConfigFile() {
        return this.configFile;
    }
    
    @Override
    public File getModJAR() {
        return this.modJAR;
    }
    
    @Override
    public ModSettings getSettings() {
        return this.settings;
    }
    
    @Override
    public void setSettings(final ModSettings minimapSettings) {
        this.settings = minimapSettings;
    }
    
    @Override
    public void resetSettings() throws IOException {
        (this.settings = new ModSettings(this)).loadDefaultSettings();
    }
    
    @Override
    public boolean isOutdated() {
        return this.isOutdated;
    }
    
    @Override
    public void setOutdated(final boolean value) {
        this.isOutdated = value;
    }
    
    @Override
    public String getMessage() {
        return this.message;
    }
    
    @Override
    public void setMessage(final String string) {
        this.message = string;
    }
    
    @Override
    public String getLatestVersion() {
        return this.latestVersion;
    }
    
    @Override
    public void setLatestVersion(final String string) {
        this.latestVersion = string;
    }
    
    @Override
    public int getNewestUpdateID() {
        return this.newestUpdateID;
    }
    
    @Override
    public void setNewestUpdateID(final int parseInt) {
        this.newestUpdateID = parseInt;
    }
    
    @Override
    public PatreonMod getPatreon() {
        return Patreon.getMods().get(this.fileLayoutID);
    }
    
    @Override
    public String getVersionID() {
        return XaeroMinimap.versionID;
    }
    
    @Override
    public Object getSettingsKey() {
        return MinimapControlsRegister.keyBindSettings;
    }
    
    @Override
    public File getWaypointsFile() {
        return this.waypointsFile;
    }
    
    @Override
    public File getWaypointsFolder() {
        return this.waypointsFolder;
    }
    
    @Override
    public WidgetScreenHandler getWidgetScreenHandler() {
        return this.widgetScreenHandler;
    }
    
    @Override
    public WidgetLoadingHandler getWidgetLoader() {
        return this.widgetLoader;
    }
    
    @Override
    public XaeroMinimapSession createSession() {
        return new XaeroMinimapStandaloneSession(this);
    }
    
    @Override
    public SupportMods getSupportMods() {
        return this.supportMods;
    }
    
    @Override
    public GuiHelper getGuiHelper() {
        return this.guiHelper;
    }
    
    @Override
    public FieldValidatorHolder getFieldValidators() {
        return this.fieldValidators;
    }
    
    @Override
    public ControlsRegister getControlsRegister() {
        return this.controlsRegister;
    }
    
    @Override
    public ForgeEventHandler getEvents() {
        return this.events;
    }
    
    @Override
    public InterfaceManager getInterfaces() {
        return this.interfaces;
    }
    
    @Override
    public InterfaceRenderer getInterfaceRenderer() {
        return this.interfaceRenderer;
    }
    
    @Override
    public void setLatestVersionMD5(final String string) {
        this.latestVersionMD5 = string;
    }
    
    @Override
    public String getLatestVersionMD5() {
        return this.latestVersionMD5;
    }
    
    @Override
    public boolean isStandalone() {
        return true;
    }
    
    static {
        versionID_mod = ((XaeroMinimap.class.getAnnotation(Mod.class) == null) ? null : XaeroMinimap.class.getAnnotation(Mod.class).version());
        versionID_fair = (XaeroMinimap.class.getAnnotation(Mod.class) != null && XaeroMinimap.class.getAnnotation(Mod.class).modid().endsWith("fair"));
        versionID = "1.12_" + XaeroMinimap.versionID_mod + (XaeroMinimap.versionID_fair ? "_fair" : "");
        old_optionsFile = new File("xaerominimap.txt");
        oldConfigFile = new File("config/xaerominimap.txt");
    }
}
