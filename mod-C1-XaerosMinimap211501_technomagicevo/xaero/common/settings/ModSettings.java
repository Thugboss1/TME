// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.settings;

import net.minecraft.client.gui.GuiScreen;
import xaero.common.gui.ScreenBase;
import xaero.common.patreon.Patreon;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import xaero.common.events.ForgeEventHandler;
import net.minecraft.util.ResourceLocation;
import xaero.common.interfaces.Interface;
import java.io.Writer;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.FileReader;
import java.util.Arrays;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.util.Collection;
import java.util.Map;
import xaero.common.minimap.waypoints.Waypoint;
import xaero.common.minimap.waypoints.WaypointSet;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.FileOutputStream;
import java.util.ArrayList;
import xaero.common.minimap.waypoints.WaypointWorld;
import xaero.common.minimap.waypoints.WaypointWorldContainer;
import java.io.File;
import java.util.Iterator;
import xaero.common.file.SimpleBackup;
import xaero.common.misc.Misc;
import java.nio.file.LinkOption;
import java.util.stream.Stream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.CopyOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import xaero.common.minimap.waypoints.WaypointWorldRootContainer;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.common.gui.GuiSlimeSeed;
import xaero.common.XaeroMinimapSession;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.player.EntityPlayer;
import xaero.common.minimap.MinimapProcessor;
import net.minecraft.client.Minecraft;
import java.io.IOException;
import java.util.HashMap;
import net.minecraft.item.Item;
import net.minecraft.client.settings.KeyBinding;
import xaero.common.IXaeroMinimap;

public class ModSettings
{
    public static int defaultSettings;
    public static int ignoreUpdate;
    public static final String format = "§";
    private IXaeroMinimap modMain;
    public static final String[] ENCHANT_COLORS;
    public static final String[] ENCHANT_COLOR_NAMES;
    public static final int[] COLORS;
    public static int serverSettings;
    public static KeyBinding keyBindZoom;
    public static KeyBinding keyBindZoom1;
    public static KeyBinding newWaypoint;
    public static KeyBinding keyWaypoints;
    public static KeyBinding keyLargeMap;
    public static KeyBinding keyToggleMap;
    public static KeyBinding keyToggleWaypoints;
    public static KeyBinding keyToggleMapWaypoints;
    public static KeyBinding keyToggleSlimes;
    public static KeyBinding keyToggleGrid;
    public static KeyBinding keyInstantWaypoint;
    public static KeyBinding keySwitchSet;
    public static KeyBinding keyAllSets;
    public static KeyBinding keyLightOverlay;
    private boolean minimap;
    public static String minimapItemId;
    public static Item minimapItem;
    public int zoom;
    public float[] zooms;
    public int entityAmount;
    private boolean showPlayers;
    private boolean showMobs;
    private boolean showHostile;
    private boolean showItems;
    private boolean showOther;
    private boolean showTamed;
    public int caveMaps;
    public int caveZoom;
    private boolean showOtherTeam;
    private boolean showWaypoints;
    private boolean deathpoints;
    private boolean oldDeathpoints;
    public int chunkGrid;
    public boolean slimeChunks;
    private static HashMap<String, Long> serverSlimeSeeds;
    private boolean showIngameWaypoints;
    private boolean showCoords;
    private boolean lockNorth;
    private boolean antiAliasing;
    private boolean displayRedstone;
    public boolean mapSafeMode;
    public int distance;
    public static final String[] distanceTypes;
    private int blockColours;
    public static final String[] blockColourTypes;
    private boolean lighting;
    public boolean compassOverWaypoints;
    private int minimapSize;
    public int playersColor;
    public int mobsColor;
    public int hostileColor;
    public int itemsColor;
    public int otherColor;
    public int otherTeamColor;
    public int tamedMobsColor;
    public double minimapOpacity;
    public double waypointsIngameScale;
    public double waypointsDistanceScale;
    public double waypointsNameScale;
    private double waypointsClampDepth;
    private static final double DEFAULT_WAYPOINT_CLAMP_DEPTH = 6.0;
    private static final int MIN_WAYPOINT_ICON_HEIGHT = 20;
    private static final double WAYPOINT_ICON_WORLD_SIZE = 0.19200003147125244;
    public int dotsSize;
    public double headsScale;
    private double dotNameScale;
    public static boolean settingsButton;
    public boolean showBiome;
    public static boolean updateNotification;
    public boolean showEntityHeight;
    private boolean showFlowers;
    public boolean keepWaypointNames;
    private int waypointsDistanceExp;
    public double waypointsDistanceMin;
    public String waypointTPCommand;
    public double arrowScale;
    public int arrowColour;
    public String[] arrowColourNames;
    public float[][] arrowColours;
    public boolean smoothDots;
    public static final String[] ENTITY_ICONS_OPTIONS;
    public int playerIcons;
    public int mobIcons;
    public int hostileIcons;
    public int tamedIcons;
    public int heightLimit;
    private boolean worldMap;
    private boolean terrainDepth;
    private static final String[] SLOPES_MODES;
    private int terrainSlopes;
    public int mainEntityAs;
    public boolean blockTransparency;
    public int waypointOpacityIngame;
    public int waypointOpacityMap;
    public boolean allowWrongWorldTeleportation;
    public int hideWorldNames;
    public boolean openSlimeSettings;
    public boolean alwaysShowDistance;
    public static final String[] ENTITY_NAMES_OPTIONS;
    public int playerNames;
    public int otherTeamsNames;
    public int friendlyMobNames;
    public int hostileMobNames;
    public int itemNames;
    public int otherNames;
    public int tamedMobNames;
    public int showLightLevel;
    private static final String[] SHOW_LIGHT_LEVEL_NAMES;
    public int renderLayerIndex;
    public int showTime;
    public boolean differentiateByServerAddress;
    private boolean biomeColorsVanillaMode;
    public int lookingAtAngle;
    public int lookingAtAngleVertical;
    public boolean centeredEnlarged;
    public boolean zoomedOutEnlarged;
    public boolean alwaysEntityNametags;
    public int minimapTextAlign;
    public boolean showAngles;
    public boolean waypointsMutualEdit;
    public int caveMapsDepth;
    public boolean hideWaypointCoordinates;
    public boolean renderAllSets;
    public int playerArrowOpacity;
    public boolean waypointsBottom;
    private static final String[] MINIMAP_SHAPES;
    public int minimapShape;
    public int lightOverlayType;
    public int lightOverlayMaxLight;
    public int lightOverlayMinLight;
    public int lightOverlayColor;
    private static final String[] DOTS_STYLES;
    private int dotsStyle;
    public boolean debugEntityIcons;
    private int uiScale;
    private static final String[] PUSHBOX_OPTIONS;
    public int bossHealthPushBox;
    public int potionEffectPushBox;
    public static final String[] FRAME_OPTIONS;
    public int minimapFrame;
    public int minimapFrameColor;
    public static final String[] COMPASS_OPTIONS;
    public int compassLocation;
    private int compassScale;
    public int compassColor;
    public boolean itemFramesOnRadar;
    public boolean showDimensionName;
    public boolean debugEntityVariantIds;
    public boolean displayNameWhenIconFails;
    private static int[] OLD_MINIMAP_SIZES;
    
    public ModSettings(final IXaeroMinimap modMain) throws IOException {
        this.minimap = true;
        this.zoom = 0;
        this.zooms = new float[] { 1.0f, 2.0f, 3.0f, 4.0f, 5.0f };
        this.entityAmount = 10;
        this.showPlayers = true;
        this.showMobs = true;
        this.showHostile = true;
        this.showItems = true;
        this.showOther = true;
        this.showTamed = true;
        this.caveMaps = 2;
        this.caveZoom = 1;
        this.showOtherTeam = true;
        this.showWaypoints = true;
        this.deathpoints = true;
        this.oldDeathpoints = true;
        this.chunkGrid = -1;
        this.slimeChunks = false;
        this.showIngameWaypoints = true;
        this.showCoords = true;
        this.lockNorth = false;
        this.antiAliasing = true;
        this.displayRedstone = true;
        this.mapSafeMode = false;
        this.distance = 1;
        this.blockColours = 0;
        this.lighting = true;
        this.compassOverWaypoints = false;
        this.minimapSize = 0;
        this.playersColor = 15;
        this.mobsColor = 14;
        this.hostileColor = 14;
        this.itemsColor = 12;
        this.otherColor = 5;
        this.otherTeamColor = -1;
        this.tamedMobsColor = -1;
        this.minimapOpacity = 100.0;
        this.waypointsIngameScale = 1.0;
        this.waypointsDistanceScale = 1.0;
        this.waypointsNameScale = 0.800000011920929;
        this.waypointsClampDepth = 0.0;
        this.dotsSize = 2;
        this.headsScale = 1.0;
        this.dotNameScale = 1.0;
        this.showBiome = false;
        this.showEntityHeight = true;
        this.showFlowers = true;
        this.keepWaypointNames = false;
        this.waypointsDistanceExp = 0;
        this.waypointsDistanceMin = 0.0;
        this.waypointTPCommand = "/tp @s";
        this.arrowScale = 1.5;
        this.arrowColour = 0;
        this.arrowColourNames = new String[] { "gui.xaero_red", "gui.xaero_green", "gui.xaero_blue", "gui.xaero_yellow", "gui.xaero_purple", "gui.xaero_white", "gui.xaero_black", "gui.xaero_preset_classic" };
        this.arrowColours = new float[][] { { 0.8f, 0.1f, 0.1f, 1.0f }, { 0.09f, 0.57f, 0.0f, 1.0f }, { 0.0f, 0.55f, 1.0f, 1.0f }, { 1.0f, 0.93f, 0.0f, 1.0f }, { 0.73f, 0.33f, 0.83f, 1.0f }, { 1.0f, 1.0f, 1.0f, 1.0f }, { 0.0f, 0.0f, 0.0f, 1.0f }, { 0.4588f, 0.0f, 0.0f, 1.0f } };
        this.smoothDots = true;
        this.playerIcons = 1;
        this.mobIcons = 1;
        this.hostileIcons = 1;
        this.tamedIcons = 3;
        this.heightLimit = 20;
        this.worldMap = true;
        this.terrainDepth = true;
        this.terrainSlopes = 2;
        this.mainEntityAs = 0;
        this.blockTransparency = true;
        this.waypointOpacityIngame = 80;
        this.waypointOpacityMap = 90;
        this.allowWrongWorldTeleportation = false;
        this.hideWorldNames = 1;
        this.openSlimeSettings = true;
        this.alwaysShowDistance = false;
        this.playerNames = 0;
        this.otherTeamsNames = 3;
        this.friendlyMobNames = 0;
        this.hostileMobNames = 0;
        this.itemNames = 0;
        this.otherNames = 0;
        this.tamedMobNames = 3;
        this.showLightLevel = 0;
        this.renderLayerIndex = 1;
        this.showTime = 0;
        this.differentiateByServerAddress = true;
        this.biomeColorsVanillaMode = false;
        this.lookingAtAngle = 10;
        this.lookingAtAngleVertical = 180;
        this.centeredEnlarged = false;
        this.zoomedOutEnlarged = false;
        this.alwaysEntityNametags = false;
        this.minimapTextAlign = 0;
        this.waypointsMutualEdit = true;
        this.caveMapsDepth = 30;
        this.hideWaypointCoordinates = false;
        this.renderAllSets = false;
        this.playerArrowOpacity = 100;
        this.lightOverlayMaxLight = 7;
        this.lightOverlayMinLight = 0;
        this.lightOverlayColor = 13;
        this.dotsStyle = 0;
        this.uiScale = 0;
        this.bossHealthPushBox = 1;
        this.potionEffectPushBox = 1;
        this.minimapFrame = 0;
        this.minimapFrameColor = 9;
        this.compassLocation = 1;
        this.compassScale = 1;
        this.compassColor = 9;
        this.displayNameWhenIconFails = true;
        this.modMain = modMain;
        ModSettings.defaultSettings = (modMain.getVersionID().endsWith("fair") ? 16188159 : Integer.MAX_VALUE);
        if (ModSettings.serverSettings == 0) {
            ModSettings.serverSettings = ModSettings.defaultSettings;
        }
    }
    
    public boolean isKeyRepeat(final KeyBinding kb) {
        return kb != this.modMain.getSettingsKey() && kb != ModSettings.keyWaypoints && kb != ModSettings.newWaypoint && kb != ModSettings.keyLargeMap && kb != ModSettings.keyToggleMap && kb != ModSettings.keyToggleWaypoints && kb != ModSettings.keyToggleMapWaypoints && kb != ModSettings.keyToggleSlimes && kb != ModSettings.keyToggleGrid && kb != ModSettings.keyInstantWaypoint && kb != ModSettings.keySwitchSet && kb != ModSettings.keyAllSets && kb != ModSettings.keyLightOverlay && kb != ModSettings.keyBindZoom && kb != ModSettings.keyBindZoom1;
    }
    
    public boolean getMinimap() {
        return this.minimap && !this.minimapDisabled() && (ModSettings.minimapItem == null || Minecraft.func_71410_x().field_71439_g == null || MinimapProcessor.hasMinimapItem((EntityPlayer)Minecraft.func_71410_x().field_71439_g));
    }
    
    public boolean getShowPlayers() {
        return this.showPlayers && !this.minimapDisplayPlayersDisabled();
    }
    
    public boolean getShowMobs() {
        return this.showMobs && !this.minimapDisplayMobsDisabled();
    }
    
    public boolean getShowHostile() {
        return this.showHostile && !this.minimapDisplayMobsDisabled();
    }
    
    public boolean getShowItems() {
        return this.showItems && !this.minimapDisplayItemsDisabled();
    }
    
    public boolean getShowOther() {
        return this.showOther && !this.minimapDisplayOtherDisabled();
    }
    
    public boolean getShowTamedMobs() {
        return this.showTamed && !this.minimapDisplayTamedMobsDisabled();
    }
    
    public boolean getCaveMaps() {
        return this.caveMaps > 0 && !this.caveMapsDisabled();
    }
    
    public boolean getShowOtherTeam() {
        return this.showOtherTeam && !this.showOtherTeamDisabled();
    }
    
    public boolean getShowWaypoints() {
        return this.showWaypoints && !this.showWaypointsDisabled();
    }
    
    public boolean getDeathpoints() {
        return this.deathpoints && !this.deathpointsDisabled();
    }
    
    public boolean getOldDeathpoints() {
        return this.oldDeathpoints;
    }
    
    public void setSlimeChunksSeed(final long seed, final String fullWorldID) {
        ModSettings.serverSlimeSeeds.put(fullWorldID, seed);
    }
    
    public Long getSlimeChunksSeed(final String fullWorldID) {
        final MinecraftServer sp = (MinecraftServer)Minecraft.func_71410_x().func_71401_C();
        if (sp == null) {
            return ModSettings.serverSlimeSeeds.get(fullWorldID);
        }
        try {
            if (sp.func_130014_f_().field_73011_w.getDimension() != 0) {
                return null;
            }
        }
        catch (final ArrayIndexOutOfBoundsException e) {
            return null;
        }
        final long seed = sp.func_130014_f_().func_72905_C();
        return seed;
    }
    
    public boolean customSlimeSeedNeeded(final XaeroMinimapSession minimapSession) {
        return !(Minecraft.func_71410_x().field_71462_r instanceof GuiSlimeSeed) && Minecraft.func_71410_x().func_71401_C() == null && minimapSession != null;
    }
    
    public boolean getSlimeChunks(final WaypointsManager waypointsManager) {
        return this.slimeChunks && (Minecraft.func_71410_x().func_71401_C() != null || this.getSlimeChunksSeed(waypointsManager.getCurrentContainerAndWorldID()) != null);
    }
    
    public boolean getShowIngameWaypoints() {
        return this.showIngameWaypoints && !this.showWaypointsDisabled() && (ModSettings.minimapItem == null || Minecraft.func_71410_x().field_71439_g == null || MinimapProcessor.hasMinimapItem((EntityPlayer)Minecraft.func_71410_x().field_71439_g));
    }
    
    public boolean waypointsGUI(final WaypointsManager waypointsManager) {
        return Minecraft.func_71410_x().field_71439_g != null && waypointsManager.getWaypoints() != null && (ModSettings.minimapItem == null || Minecraft.func_71410_x().field_71439_g == null || MinimapProcessor.hasMinimapItem((EntityPlayer)Minecraft.func_71410_x().field_71439_g));
    }
    
    public boolean getShowCoords() {
        return this.showCoords;
    }
    
    public boolean getLockNorth(final int mapSize, final int shape) {
        if (mapSize > 180 && shape == 0) {
            return true;
        }
        final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
        if (minimapSession == null) {
            return this.lockNorth;
        }
        return this.lockNorth || minimapSession.getMinimapProcessor().isEnlargedMap();
    }
    
    public boolean getAntiAliasing() {
        return this.antiAliasing && ((!this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().isTriedFBO() && !this.mapSafeMode) || this.modMain.getInterfaces().getMinimapInterface().usingFBO());
    }
    
    public boolean getDisplayRedstone() {
        if (this.modMain.getSupportMods().shouldUseWorldMapChunks()) {
            return this.displayRedstone;
        }
        return this.displayRedstone;
    }
    
    public int getBlockColours() {
        if (this.modMain.getSupportMods().shouldUseWorldMapChunks()) {
            return this.modMain.getSupportMods().worldmapSupport.getWorldMapColours();
        }
        return this.blockColours;
    }
    
    private boolean separateLighting() {
        return !this.modMain.getSupportMods().shouldUseWorldMapChunks() || this.modMain.getSupportMods().worldmapSupport.compatibilityVersion >= 4;
    }
    
    public boolean getLighting() {
        if (this.separateLighting()) {
            return this.lighting;
        }
        return this.modMain.getSupportMods().worldmapSupport.getWorldMapLighting();
    }
    
    public int getMinimapSize(final double scale) {
        if (this.minimapSize > 0) {
            return this.minimapSize;
        }
        final int height = Minecraft.func_71410_x().field_71440_d;
        final int width = Minecraft.func_71410_x().field_71443_c;
        final int size = (int)(((height <= width) ? height : width) / this.getMinimapScale(scale));
        return Math.min(Math.max((int)(ModOptions.SIZE.getValueMin() + ModOptions.SIZE.getValueStep()), 2 * size * 130 / 1080), (int)ModOptions.SIZE.getValueMax());
    }
    
    public float getMinimapScale(final double scale) {
        if (this.uiScale <= 1) {
            return (float)this.getAutoMinimapScale();
        }
        if (this.uiScale == 11) {
            return (float)scale;
        }
        return (float)this.uiScale;
    }
    
    public int getAutoMinimapScale() {
        final int height = Minecraft.func_71410_x().field_71440_d;
        final int width = Minecraft.func_71410_x().field_71443_c;
        final int size = (height <= width) ? height : width;
        if (size >= 1500) {
            final int steps = size / 500;
            return steps;
        }
        return 2;
    }
    
    public double getWaypointsClampDepth(final double fov, final int height) {
        if (this.waypointsClampDepth != 0.0) {
            return this.waypointsClampDepth;
        }
        final double maxWorldSizeAtClampDepth = Math.min(10.368001699447632, 0.19200003147125244 * height / 20.0);
        final double fovMultiplier = 2.0 * Math.tan(Math.toRadians(fov / 2.0));
        final double maxClampDepth = maxWorldSizeAtClampDepth / fovMultiplier;
        if (6.0 < maxClampDepth) {
            return 6.0;
        }
        return maxClampDepth;
    }
    
    public double getDotNameScale() {
        return this.dotNameScale * (Minecraft.func_71410_x().func_152349_b() ? 2.0 : 1.0);
    }
    
    public boolean getShowFlowers() {
        if (this.modMain.getSupportMods().shouldUseWorldMapChunks()) {
            return this.modMain.getSupportMods().worldmapSupport.getWorldMapFlowers();
        }
        return this.showFlowers;
    }
    
    public double getMaxWaypointsDistance() {
        if (this.waypointsDistanceExp <= 0) {
            return 0.0;
        }
        return Math.pow(2.0, 2 + this.waypointsDistanceExp);
    }
    
    public boolean getSmoothDots() {
        return this.smoothDots && ((!this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().isTriedFBO() && !this.mapSafeMode) || this.modMain.getInterfaces().getMinimapInterface().usingFBO());
    }
    
    public boolean getUseWorldMap() {
        return this.worldMap && ((!this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().isTriedFBO() && !this.mapSafeMode) || this.modMain.getInterfaces().getMinimapInterface().usingFBO());
    }
    
    public boolean getTerrainDepth() {
        if (this.modMain.getSupportMods().shouldUseWorldMapChunks()) {
            return this.modMain.getSupportMods().worldmapSupport.getWorldMapTerrainDepth();
        }
        return this.terrainDepth;
    }
    
    public int getTerrainSlopes() {
        if (this.modMain.getSupportMods().shouldUseWorldMapChunks()) {
            return this.modMain.getSupportMods().worldmapSupport.getWorldMapTerrainSlopes();
        }
        return this.terrainSlopes;
    }
    
    public boolean getBiomeColorsVanillaMode() {
        if (this.modMain.getSupportMods().shouldUseWorldMapChunks()) {
            return this.modMain.getSupportMods().worldmapSupport.getWorldMapBiomeColorsVanillaMode();
        }
        return this.biomeColorsVanillaMode;
    }
    
    public int getCompassScale() {
        return this.compassScale * (Minecraft.func_71410_x().func_152349_b() ? 2 : 1);
    }
    
    public int getDotsStyle() {
        if ((!this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().isTriedFBO() && !this.mapSafeMode) || this.modMain.getInterfaces().getMinimapInterface().usingFBO()) {
            return this.dotsStyle;
        }
        return 1;
    }
    
    public boolean isIgnoreHeightmaps() {
        if (this.modMain.getSupportMods().shouldUseWorldMapChunks()) {
            return this.modMain.getSupportMods().worldmapSupport.getWorldMapIgnoreHeightmaps();
        }
        final WaypointWorldRootContainer currentRootContainer = XaeroMinimapSession.getCurrentSession().getWaypointsManager().getAutoWorld().getContainer().getRootContainer();
        return currentRootContainer.isIgnoreHeightmaps();
    }
    
    public void convertWaypointFilesToFolders() throws IOException {
        final Stream<Path> files = Files.list(this.modMain.getWaypointsFolder().toPath());
        final Path backupFolder = this.modMain.getWaypointsFolder().toPath().resolve("backup");
        Files.createDirectories(backupFolder, (FileAttribute<?>[])new FileAttribute[0]);
        if (files != null) {
            final Object[] fileArray = files.toArray();
            for (int i = 0; i < fileArray.length; ++i) {
                final Path filePath = (Path)fileArray[i];
                if (!filePath.toFile().isDirectory()) {
                    String fileName = filePath.getFileName().toString();
                    if (fileName.endsWith(".txt")) {
                        if (fileName.contains("_")) {
                            final int lastUnderscore = fileName.lastIndexOf("_");
                            if (!fileName.startsWith("Multiplayer_") && !fileName.startsWith("Realms_")) {
                                fileName = fileName.substring(0, lastUnderscore).replace("_", "%us%") + fileName.substring(lastUnderscore);
                            }
                            final String noExtension = fileName.substring(0, fileName.lastIndexOf("."));
                            final Path folderPath = filePath.getParent().resolve(noExtension);
                            final Path fixedFilePath = folderPath.resolve("waypoints.txt");
                            final Path backupFilePath = backupFolder.resolve(fileName);
                            Files.createDirectories(folderPath, (FileAttribute<?>[])new FileAttribute[0]);
                            if (!backupFilePath.toFile().exists()) {
                                Files.copy(filePath, backupFilePath, new CopyOption[0]);
                            }
                            try {
                                Files.move(filePath, fixedFilePath, new CopyOption[0]);
                            }
                            catch (final FileAlreadyExistsException e) {
                                if (backupFilePath.toFile().exists()) {
                                    Files.deleteIfExists(filePath);
                                }
                            }
                        }
                    }
                }
            }
            files.close();
        }
    }
    
    public void convertWaypointFoldersToSingleFolder(final WaypointsManager waypointsManager) throws IOException {
        final Stream<Path> folders = Files.list(this.modMain.getWaypointsFolder().toPath());
        if (folders != null) {
            final Object[] folderArray = folders.toArray();
            for (int i = 0; i < folderArray.length; ++i) {
                final Path folderPath = (Path)folderArray[i];
                if (folderPath.toFile().isDirectory()) {
                    final String folderName = folderPath.getFileName().toString();
                    final String[] folderArgs = folderName.split("_");
                    if (folderArgs.length > 1) {
                        final String lastArg = folderArgs[folderArgs.length - 1];
                        if (lastArg.equals("null") || (lastArg.startsWith("DIM") && lastArg.length() > 3)) {
                            final int dimensionId = lastArg.equals("null") ? 0 : Integer.parseInt(lastArg.substring(3));
                            String dimensionName;
                            try {
                                dimensionName = waypointsManager.getDimensionDirectoryName(dimensionId);
                            }
                            catch (final IllegalArgumentException iae) {
                                continue;
                            }
                            final Path correctFolder = folderPath.getParent().resolve(folderName.substring(0, folderName.lastIndexOf("_"))).resolve(dimensionName);
                            if (!Files.exists(correctFolder, new LinkOption[0])) {
                                Files.createDirectories(correctFolder, (FileAttribute<?>[])new FileAttribute[0]);
                            }
                            final Stream<Path> files = Files.list(folderPath);
                            if (files != null) {
                                final Object[] filesArray = files.toArray();
                                for (int j = 0; j < filesArray.length; ++j) {
                                    final Path filePath = (Path)filesArray[j];
                                    if (!filePath.toFile().isDirectory()) {
                                        final Path correctFilePath = correctFolder.resolve(filePath.getFileName());
                                        Files.move(filePath, correctFilePath, new CopyOption[0]);
                                    }
                                }
                                files.close();
                            }
                            final Stream<Path> deleteCheck = Files.list(folderPath);
                            if (deleteCheck.count() == 0L) {
                                Files.deleteIfExists(folderPath);
                            }
                            deleteCheck.close();
                        }
                    }
                }
            }
            folders.close();
        }
    }
    
    public static void copyTempFilesBack(final Path folder) throws IOException {
        final Stream<Path> tempFiles = Files.list(folder);
        if (tempFiles != null) {
            for (final Path tempFile : tempFiles) {
                final Path newLocation = folder.getParent().resolve(tempFile.getFileName());
                if (!Files.exists(newLocation, new LinkOption[0]) || (!Files.isDirectory(newLocation, new LinkOption[0]) && Files.size(newLocation) == 0L)) {
                    Misc.safeMoveAndReplace(tempFile, newLocation, false);
                }
                else {
                    SimpleBackup.moveToBackup(folder.getParent(), tempFile);
                }
            }
            tempFiles.close();
        }
        Files.delete(folder);
    }
    
    public void loadAllWaypoints(final WaypointsManager waypointsManager) throws IOException {
        final Path waypointsFolderPath = this.modMain.getWaypointsFolder().toPath();
        if (!Files.exists(waypointsFolderPath, new LinkOption[0])) {
            Files.createDirectories(waypointsFolderPath, (FileAttribute<?>[])new FileAttribute[0]);
        }
        final Path waypointTempToAddFolder = waypointsFolderPath.resolve("temp_to_add");
        if (Files.exists(waypointTempToAddFolder, new LinkOption[0])) {
            copyTempFilesBack(waypointTempToAddFolder);
        }
        this.convertWaypointFilesToFolders();
        this.convertWaypointFoldersToSingleFolder(waypointsManager);
        final Stream<Path> folders = Files.list(this.modMain.getWaypointsFolder().toPath());
        if (folders != null) {
            final Object[] paths = folders.toArray();
            for (int i = 0; i < paths.length; ++i) {
                final Path folderPath = (Path)paths[i];
                final Path tempToAdd = folderPath.resolve("temp_to_add");
                if (Files.exists(tempToAdd, new LinkOption[0])) {
                    copyTempFilesBack(tempToAdd);
                }
                if (folderPath.toFile().isDirectory()) {
                    final String folderName = folderPath.getFileName().toString();
                    if (!folderName.equals("backup")) {
                        final Stream<Path> filesOrFolders = Files.list(folderPath);
                        if (filesOrFolders != null) {
                            final Object[] fileArray = filesOrFolders.toArray();
                            for (int j = 0; j < fileArray.length; ++j) {
                                final Path fileOrFolderPath = (Path)fileArray[j];
                                final Path tempToAdd2 = fileOrFolderPath.resolve("temp_to_add");
                                if (Files.exists(tempToAdd2, new LinkOption[0])) {
                                    copyTempFilesBack(tempToAdd2);
                                }
                                final String fileOrFolderName = fileOrFolderPath.getFileName().toString();
                                if (!fileOrFolderName.startsWith("backup")) {
                                    if (fileOrFolderPath.toFile().isDirectory()) {
                                        final String dimensionName = fileOrFolderName;
                                        final String fixedDimensionName = this.fixDimensionName(dimensionName);
                                        final boolean toDeleteOld = !fixedDimensionName.equals(dimensionName);
                                        final String containerKey = folderName + "/" + fixedDimensionName;
                                        final WaypointWorldContainer wc = waypointsManager.addWorldContainer(containerKey);
                                        final Stream<Path> files = Files.list(fileOrFolderPath);
                                        if (files != null) {
                                            final Object[] filesArray = files.toArray();
                                            if (filesArray.length == 0) {
                                                waypointsManager.removeContainer(containerKey);
                                            }
                                            else {
                                                for (int k = 0; k < filesArray.length; ++k) {
                                                    final Path filePath = (Path)filesArray[k];
                                                    final String fileName = filePath.getFileName().toString();
                                                    this.loadWaypointsFile(wc, fileName, filePath.toFile());
                                                }
                                            }
                                            files.close();
                                        }
                                        if (waypointsManager.getWorldContainer(folderName).isEmpty()) {
                                            waypointsManager.removeContainer(folderName);
                                        }
                                        if (toDeleteOld) {
                                            SimpleBackup.moveToBackup(fileOrFolderPath);
                                            this.saveWorlds(wc.getAllWorlds());
                                        }
                                    }
                                    else if (fileOrFolderName.contains("_")) {
                                        final WaypointWorldContainer wc2 = waypointsManager.addWorldContainer(folderName);
                                        this.loadWaypointsFile(wc2, fileOrFolderName, null);
                                    }
                                }
                            }
                            filesOrFolders.close();
                        }
                    }
                }
            }
            folders.close();
        }
    }
    
    private String fixDimensionName(final String savedDimName) {
        if (savedDimName.equals("Overworld")) {
            return "dim%0";
        }
        if (savedDimName.equals("Nether")) {
            return "dim%-1";
        }
        if (savedDimName.equals("The End")) {
            return "dim%1";
        }
        return savedDimName;
    }
    
    private boolean loadWaypointsFile(final WaypointWorldContainer wc, final String fileName, final File file) throws IOException {
        if (!fileName.endsWith(".txt")) {
            return false;
        }
        String multiworldId;
        final String noExtension = multiworldId = fileName.substring(0, fileName.lastIndexOf("."));
        if (!noExtension.equals("waypoints")) {
            final String[] multiworld = noExtension.split("_");
            multiworldId = multiworld[0];
            final String multiworldName = multiworld[1].replace("%us%", "_");
            wc.addName(multiworldId, multiworldName);
        }
        final WaypointWorld w = wc.addWorld(multiworldId);
        if (w != null) {
            this.loadWaypoints(w, file);
        }
        return true;
    }
    
    public void saveAllWaypoints(final WaypointsManager waypointsManager) throws IOException {
        final String[] keys = waypointsManager.getWaypointMap().keySet().toArray(new String[0]);
        for (int i = 0; i < keys.length; ++i) {
            final String key = keys[i];
            final WaypointWorldContainer wc = waypointsManager.getWaypointMap().get(key);
            this.saveWorlds(wc.getAllWorlds());
        }
    }
    
    public void saveWorlds(final ArrayList<WaypointWorld> worlds) throws IOException {
        for (int j = 0; j < worlds.size(); ++j) {
            final WaypointWorld w = worlds.get(j);
            if (w != null) {
                this.saveWaypoints(w);
            }
        }
    }
    
    public void saveWaypoints(final WaypointWorld wpw) throws IOException {
        this.saveWaypoints(wpw, true);
    }
    
    public File getWaypointsFile(final WaypointWorld w) throws IOException {
        final File containerFolder = w.getContainer().getDirectory();
        final Path containerFolderPath = containerFolder.toPath();
        if (!Files.exists(containerFolderPath, new LinkOption[0])) {
            Files.createDirectories(containerFolderPath, (FileAttribute<?>[])new FileAttribute[0]);
        }
        String filePath = containerFolder.getPath() + "/" + w.getId();
        final String name = w.getContainer().getName(w.getId());
        if (name != null) {
            filePath = filePath + "_" + name.replace("_", "%us%").replace(":", "§§");
        }
        return new File(filePath + ".txt");
    }
    
    public void saveWaypoints(final WaypointWorld wpw, final boolean overwrite) throws IOException {
        if (wpw == null) {
            return;
        }
        final File worldFile = this.getWaypointsFile(wpw);
        if (worldFile.exists() && !overwrite) {
            return;
        }
        final File worldFileTemp = new File(worldFile.getParentFile(), worldFile.getName() + ".temp");
        OutputStreamWriter output = null;
        try {
            output = new OutputStreamWriter(new FileOutputStream(worldFileTemp), StandardCharsets.UTF_8);
            final Object[] keys = wpw.getSets().keySet().toArray();
            if (keys.length > 1) {
                output.write("sets:" + wpw.getCurrent());
                for (int i = 0; i < keys.length; ++i) {
                    final String name = (String)keys[i];
                    if (!name.equals(wpw.getCurrent())) {
                        output.write(":" + (String)keys[i]);
                    }
                }
                output.write("\n");
            }
            output.write("#\n");
            output.write("#waypoint:name:initials:x:y:z:color:disabled:type:set:rotate_on_tp:tp_yaw:global\n");
            output.write("#\n");
            for (int i = 0; i < keys.length; ++i) {
                final String name = (String)keys[i];
                final WaypointSet set = wpw.getSets().get(name);
                if (set != null) {
                    final ArrayList<Waypoint> list = set.getList();
                    for (int j = 0; j < list.size(); ++j) {
                        final Waypoint w = list.get(j);
                        if (!w.isTemporary()) {
                            output.write("waypoint:" + w.getNameSafe("§§") + ":" + w.getSymbolSafe("§§") + ":" + w.getX() + ":" + (w.isYIncluded() ? Integer.valueOf(w.getY()) : "~") + ":" + w.getZ() + ":" + w.getColor() + ":" + w.isDisabled() + ":" + w.getType() + ":" + name + ":" + w.isRotation() + ":" + w.getYaw() + ":" + w.isGlobal() + "\n");
                        }
                    }
                }
            }
            final ArrayList<Map.Entry<String, Boolean>> serverWaypointsDisabled = new ArrayList<Map.Entry<String, Boolean>>(wpw.getServerWaypointsDisabled().entrySet());
            for (int k = 0; k < serverWaypointsDisabled.size(); ++k) {
                final Map.Entry<String, Boolean> e = serverWaypointsDisabled.get(k);
                output.write("server_waypoint:" + e.getKey() + ":" + e.getValue() + "\n");
            }
        }
        finally {
            if (output != null) {
                output.close();
            }
        }
        Misc.safeMoveAndReplace(worldFileTemp.toPath(), worldFile.toPath(), true);
        if (wpw.hasSomethingToRemoveOnSave()) {
            wpw.onSaveCleanup(worldFile);
        }
    }
    
    public boolean checkWaypointsLine(final String[] args, final WaypointWorld wpw) {
        if (args[0].equalsIgnoreCase("sets")) {
            wpw.setCurrent(args[1]);
            for (int i = 1; i < args.length; ++i) {
                if (wpw.getSets().get(args[i]) == null) {
                    wpw.getSets().put(args[i], new WaypointSet(args[i]));
                }
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("waypoint")) {
            final String setName = args[9];
            WaypointSet waypoints = wpw.getSets().get(setName);
            if (waypoints == null) {
                wpw.getSets().put(setName, waypoints = new WaypointSet(setName));
            }
            final boolean yIncluded = !args[4].equals("~");
            int yCoord = 0;
            if (yIncluded) {
                yCoord = Integer.parseInt(args[4]);
            }
            final Waypoint loadWaypoint = new Waypoint(Integer.parseInt(args[3]), yCoord, Integer.parseInt(args[5]), Waypoint.getStringFromStringSafe(args[1], "§§"), Waypoint.getStringFromStringSafe(args[2], "§§"), Integer.parseInt(args[6]), 0, false, yIncluded);
            if (args.length > 7) {
                loadWaypoint.setDisabled(args[7].equals("true"));
            }
            if (args.length > 8) {
                loadWaypoint.setType(Integer.parseInt(args[8]));
            }
            if (args.length > 10) {
                loadWaypoint.setRotation(args[10].equals("true"));
            }
            if (args.length > 11) {
                loadWaypoint.setYaw(Integer.parseInt(args[11]));
            }
            if (args.length > 12) {
                loadWaypoint.setGlobal(args[12].equals("true"));
            }
            waypoints.getList().add(loadWaypoint);
            return true;
        }
        if (args[0].equalsIgnoreCase("server_waypoint")) {
            wpw.getServerWaypointsDisabled().put(args[1], args[2].equals("true"));
        }
        return false;
    }
    
    public void loadWaypoints(final WaypointWorld wpw, File file) throws IOException {
        if (file == null) {
            file = this.getWaypointsFile(wpw);
        }
        if (!file.exists()) {
            return;
        }
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF8"));
            String s;
            while ((s = reader.readLine()) != null) {
                final String[] args = s.split(":");
                try {
                    this.checkWaypointsLine(args, wpw);
                }
                catch (final Exception e) {
                    System.out.println("Skipping:" + Arrays.toString(args));
                    e.printStackTrace();
                }
            }
        }
        finally {
            if (reader != null) {
                reader.close();
            }
        }
    }
    
    public String convertToNewConteinerID(final String oldID, final WaypointsManager waypointsManager) {
        final String parentContainer = oldID.substring(0, oldID.lastIndexOf("_"));
        String dimension = oldID.substring(oldID.lastIndexOf("_") + 1);
        if (dimension.equals("null")) {
            dimension = "Overworld";
        }
        else if (dimension.startsWith("DIM")) {
            dimension = waypointsManager.getDimensionDirectoryName(Integer.parseInt(dimension.substring(3)));
        }
        return parentContainer + "/" + this.fixDimensionName(dimension);
    }
    
    public boolean checkWaypointsLineOLD(final String[] args, final WaypointsManager waypointsManager) {
        if (args[0].equalsIgnoreCase("world")) {
            if (!args[1].contains("_")) {
                args[1] += "_null";
            }
            final WaypointWorldContainer wc = waypointsManager.addWorldContainer(this.convertToNewConteinerID(args[1], waypointsManager));
            final WaypointWorld map = wc.addWorld("waypoints");
            map.setCurrent(args[2]);
            for (int i = 2; i < args.length; ++i) {
                if (map.getSets().get(args[i]) == null) {
                    map.getSets().put(args[i], new WaypointSet(args[i]));
                }
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("waypoint")) {
            if (!args[1].contains("_")) {
                args[1] += "_null";
            }
            final WaypointWorldContainer wc = waypointsManager.addWorldContainer(this.convertToNewConteinerID(args[1], waypointsManager));
            final WaypointWorld map = wc.addWorld("waypoints");
            String setName = "gui.xaero_default";
            if (args.length > 10) {
                setName = args[10];
            }
            WaypointSet waypoints = map.getSets().get(setName);
            if (waypoints == null) {
                map.getSets().put(setName, waypoints = new WaypointSet(setName));
            }
            final Waypoint loadWaypoint = new Waypoint(Integer.parseInt(args[4]), Integer.parseInt(args[5]), Integer.parseInt(args[6]), args[2].replace("§§", ":"), args[3].replace("§§", ":"), Integer.parseInt(args[7]));
            if (args.length > 8) {
                loadWaypoint.setDisabled(args[8].equals("true"));
            }
            if (args.length > 9) {
                loadWaypoint.setType(Integer.parseInt(args[9]));
            }
            if (args.length > 11) {
                loadWaypoint.setRotation(args[11].equals("true"));
            }
            if (args.length > 12) {
                loadWaypoint.setYaw(Integer.parseInt(args[12]));
            }
            waypoints.getList().add(loadWaypoint);
            return true;
        }
        return false;
    }
    
    public void loadOldWaypoints(final File file, final WaypointsManager waypointsManager) throws IOException {
        if (!file.exists()) {
            return;
        }
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(file));
            String s;
            while ((s = reader.readLine()) != null) {
                final String[] args = s.split(":");
                try {
                    this.checkWaypointsLineOLD(args, waypointsManager);
                }
                catch (final Exception e) {
                    System.out.println("Skipping setting:" + args[0]);
                }
            }
        }
        finally {
            if (reader != null) {
                reader.close();
            }
        }
        final File backupFile = new File(file.getAbsolutePath() + ".backup");
        if (backupFile.exists()) {
            System.out.println("Waypoints old file backup already exists!");
            return;
        }
        Files.move(file.toPath(), backupFile.toPath(), new CopyOption[0]);
    }
    
    public void writeSettings(final PrintWriter writer) {
        writer.println("#CONFIG ONLY OPTIONS");
        writer.println("ignoreUpdate:" + ModSettings.ignoreUpdate);
        writer.println("updateNotification:" + ModSettings.updateNotification);
        writer.println("settingsButton:" + ModSettings.settingsButton);
        if (ModSettings.minimapItemId != null) {
            writer.println("minimapItemId:" + ModSettings.minimapItemId);
        }
        writer.println("allowWrongWorldTeleportation:" + this.allowWrongWorldTeleportation);
        writer.println("differentiateByServerAddress:" + this.differentiateByServerAddress);
        writer.println("debugEntityIcons:" + this.debugEntityIcons);
        writer.println("debugEntityVariantIds:" + this.debugEntityVariantIds);
        writer.println("#INGAME SETTINGS (DO NOT EDIT!)");
        writer.println("minimap:" + this.minimap);
        writer.println("caveMaps:" + this.caveMaps);
        writer.println("caveZoom:" + this.caveZoom);
        writer.println("showPlayers:" + this.showPlayers);
        writer.println("showHostile:" + this.showHostile);
        writer.println("showMobs:" + this.showMobs);
        writer.println("showItems:" + this.showItems);
        writer.println("showOther:" + this.showOther);
        writer.println("showOtherTeam:" + this.showOtherTeam);
        writer.println("showTamed:" + this.showTamed);
        writer.println("showWaypoints:" + this.showWaypoints);
        writer.println("showIngameWaypoints:" + this.showIngameWaypoints);
        writer.println("displayRedstone:" + this.displayRedstone);
        writer.println("deathpoints:" + this.deathpoints);
        writer.println("oldDeathpoints:" + this.oldDeathpoints);
        writer.println("distance:" + this.distance);
        writer.println("showCoords:" + this.showCoords);
        writer.println("lockNorth:" + this.lockNorth);
        writer.println("zoom:" + this.zoom);
        writer.println("minimapSize:" + this.minimapSize);
        writer.println("entityAmount:" + this.entityAmount);
        writer.println("chunkGrid:" + this.chunkGrid);
        writer.println("slimeChunks:" + this.slimeChunks);
        writer.println("playersColor:" + this.playersColor);
        writer.println("mobsColor:" + this.mobsColor);
        writer.println("hostileColor:" + this.hostileColor);
        writer.println("itemsColor:" + this.itemsColor);
        writer.println("otherColor:" + this.otherColor);
        writer.println("otherTeamColor:" + this.otherTeamColor);
        writer.println("tamedMobsColor:" + this.tamedMobsColor);
        writer.println("mapSafeMode:" + this.mapSafeMode);
        writer.println("minimapOpacity:" + this.minimapOpacity);
        writer.println("waypointsIngameScale:" + this.waypointsIngameScale);
        writer.println("waypointsDistanceScale:" + this.waypointsDistanceScale);
        writer.println("waypointsNameScale:" + this.waypointsNameScale);
        writer.println("waypointsClampDepth:" + this.waypointsClampDepth);
        writer.println("antiAliasing:" + this.antiAliasing);
        writer.println("blockColours:" + this.blockColours);
        writer.println("lighting:" + this.lighting);
        writer.println("dotsSize:" + this.dotsSize);
        writer.println("dotsStyle:" + this.dotsStyle);
        writer.println("headsScale:" + this.headsScale);
        writer.println("dotNameScale:" + this.dotNameScale);
        writer.println("compassOverWaypoints:" + this.compassOverWaypoints);
        writer.println("showBiome:" + this.showBiome);
        writer.println("showEntityHeight:" + this.showEntityHeight);
        writer.println("showFlowers:" + this.showFlowers);
        writer.println("keepWaypointNames:" + this.keepWaypointNames);
        writer.println("waypointsDistanceExp:" + this.waypointsDistanceExp);
        writer.println("waypointsDistanceMin:" + this.waypointsDistanceMin);
        writer.println("waypointTPCommand:" + this.waypointTPCommand.replace(":", "^col^"));
        writer.println("arrowScale:" + this.arrowScale);
        writer.println("arrowColour:" + this.arrowColour);
        writer.println("smoothDots:" + this.smoothDots);
        writer.println("playerIcons:" + this.playerIcons);
        writer.println("mobIcons:" + this.mobIcons);
        writer.println("hostileIcons:" + this.hostileIcons);
        writer.println("tamedIcons:" + this.tamedIcons);
        writer.println("heightLimit:" + this.heightLimit);
        writer.println("worldMap:" + this.worldMap);
        writer.println("terrainDepth:" + this.terrainDepth);
        writer.println("terrainSlopes:" + this.terrainSlopes);
        writer.println("mainEntityAs:" + this.mainEntityAs);
        writer.println("blockTransparency:" + this.blockTransparency);
        writer.println("waypointOpacityIngame:" + this.waypointOpacityIngame);
        writer.println("waypointOpacityMap:" + this.waypointOpacityMap);
        writer.println("hideWorldNames:" + this.hideWorldNames);
        writer.println("openSlimeSettings:" + this.openSlimeSettings);
        writer.println("alwaysShowDistance:" + this.alwaysShowDistance);
        writer.println("playerNames:" + this.playerNames);
        writer.println("otherTeamsNames:" + this.otherTeamsNames);
        writer.println("friendlyMobNames:" + this.friendlyMobNames);
        writer.println("hostileMobNames:" + this.hostileMobNames);
        writer.println("itemNames:" + this.itemNames);
        writer.println("otherNames:" + this.otherNames);
        writer.println("tamedMobNames:" + this.tamedMobNames);
        writer.println("showLightLevel:" + this.showLightLevel);
        writer.println("renderLayerIndex:" + this.renderLayerIndex);
        writer.println("showTime:" + this.showTime);
        writer.println("biomeColorsVanillaMode:" + this.biomeColorsVanillaMode);
        writer.println("lookingAtAngle:" + this.lookingAtAngle);
        writer.println("lookingAtAngleVertical:" + this.lookingAtAngleVertical);
        writer.println("centeredEnlarged:" + this.centeredEnlarged);
        writer.println("zoomedOutEnlarged:" + this.zoomedOutEnlarged);
        writer.println("alwaysEntityNametags:" + this.alwaysEntityNametags);
        writer.println("minimapTextAlign:" + this.minimapTextAlign);
        writer.println("showAngles:" + this.showAngles);
        writer.println("waypointsMutualEdit:" + this.waypointsMutualEdit);
        writer.println("compassLocation:" + this.compassLocation);
        writer.println("compassScale:" + this.compassScale);
        writer.println("caveMapsDepth:" + this.caveMapsDepth);
        writer.println("hideWaypointCoordinates:" + this.hideWaypointCoordinates);
        writer.println("renderAllSets:" + this.renderAllSets);
        writer.println("playerArrowOpacity:" + this.playerArrowOpacity);
        writer.println("waypointsBottom:" + this.waypointsBottom);
        writer.println("minimapShape:" + this.minimapShape);
        writer.println("lightOverlayType:" + this.lightOverlayType);
        writer.println("lightOverlayMaxLight:" + this.lightOverlayMaxLight);
        writer.println("lightOverlayMinLight:" + this.lightOverlayMinLight);
        writer.println("lightOverlayColor:" + this.lightOverlayColor);
        writer.println("uiScale:" + this.uiScale);
        writer.println("bossHealthPushBox:" + this.bossHealthPushBox);
        writer.println("potionEffectPushBox:" + this.potionEffectPushBox);
        writer.println("minimapFrame:" + this.minimapFrame);
        writer.println("minimapFrameColor:" + this.minimapFrameColor);
        writer.println("compassColor:" + this.compassColor);
        writer.println("itemFramesOnRadar:" + this.itemFramesOnRadar);
        writer.println("showDimensionName:" + this.showDimensionName);
        writer.println("displayNameWhenIconFails:" + this.displayNameWhenIconFails);
    }
    
    public void saveSettings() throws IOException {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter(this.modMain.getConfigFile()));
            this.writeSettings(writer);
            final Object[] keys = ModSettings.serverSlimeSeeds.keySet().toArray();
            final Object[] values = ModSettings.serverSlimeSeeds.values().toArray();
            for (int i = 0; i < keys.length; ++i) {
                writer.println("seed:" + keys[i] + ":" + values[i]);
            }
            final Iterator<Interface> iter = this.modMain.getInterfaces().getInterfaceIterator();
            while (iter.hasNext()) {
                final Interface l = iter.next();
                writer.println("interface:" + l.getIname() + ":" + l.getActualx() + ":" + l.getActualy() + ":" + l.isCentered() + ":" + l.isFlipped() + ":" + l.isFromRight() + ":" + l.isFromBottom());
            }
            writer.println("#WAYPOINTS HAVE BEEN MOVED TO /XaeroWaypoints");
        }
        finally {
            if (writer != null) {
                writer.close();
            }
        }
    }
    
    public void readSetting(final String[] args) {
        if (args[0].equalsIgnoreCase("ignoreUpdate")) {
            ModSettings.ignoreUpdate = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("updateNotification")) {
            ModSettings.updateNotification = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("settingsButton")) {
            ModSettings.settingsButton = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("minimapItemId")) {
            ModSettings.minimapItemId = args[1] + ":" + args[2];
            ModSettings.minimapItem = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(args[1], args[2]));
        }
        else if (args[0].equalsIgnoreCase("allowWrongWorldTeleportation")) {
            this.allowWrongWorldTeleportation = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("differentiateByServerAddress")) {
            this.differentiateByServerAddress = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("debugEntityIcons")) {
            this.debugEntityIcons = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("debugEntityVariantIds")) {
            this.debugEntityVariantIds = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("minimap")) {
            this.minimap = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("caveMaps")) {
            this.caveMaps = (args[1].equals("true") ? 1 : (args[1].equals("false") ? 0 : Integer.parseInt(args[1])));
        }
        else if (args[0].equalsIgnoreCase("caveZoom")) {
            this.caveZoom = (args[1].equals("true") ? 2 : (args[1].equals("false") ? 0 : Integer.parseInt(args[1])));
        }
        else if (args[0].equalsIgnoreCase("showPlayers")) {
            this.showPlayers = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showHostile")) {
            this.showHostile = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showMobs")) {
            this.showMobs = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showItems")) {
            this.showItems = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showOther")) {
            this.showOther = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showOtherTeam")) {
            this.showOtherTeam = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showTamed")) {
            this.showTamed = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showWaypoints")) {
            this.showWaypoints = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("deathpoints")) {
            this.deathpoints = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("oldDeathpoints")) {
            this.oldDeathpoints = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showIngameWaypoints")) {
            this.showIngameWaypoints = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("displayRedstone")) {
            this.displayRedstone = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("distance")) {
            this.distance = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("showCoords")) {
            this.showCoords = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("lockNorth")) {
            this.lockNorth = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("zoom")) {
            this.zoom = Integer.parseInt(args[1]);
            if (this.zoom >= this.zooms.length) {
                this.zoom = this.zooms.length - 1;
            }
        }
        else if (args[0].equalsIgnoreCase("mapSize")) {
            final int oldSize = Integer.parseInt(args[1]);
            if (oldSize == -1) {
                this.minimapSize = 0;
            }
            else {
                this.minimapSize = ModSettings.OLD_MINIMAP_SIZES[oldSize];
            }
        }
        else if (args[0].equalsIgnoreCase("minimapSize")) {
            this.minimapSize = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("entityAmount")) {
            this.entityAmount = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("chunkGrid")) {
            this.chunkGrid = (args[1].equals("true") ? 0 : (args[1].equals("false") ? -1 : Integer.parseInt(args[1])));
        }
        else if (args[0].equalsIgnoreCase("slimeChunks")) {
            this.slimeChunks = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("playersColor")) {
            this.playersColor = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("mobsColor")) {
            this.mobsColor = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("hostileColor")) {
            this.hostileColor = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("itemsColor")) {
            this.itemsColor = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("otherColor")) {
            this.otherColor = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("otherTeamColor")) {
            this.otherTeamColor = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("tamedMobsColor")) {
            this.tamedMobsColor = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("mapSafeMode")) {
            this.mapSafeMode = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("minimapOpacity")) {
            this.minimapOpacity = Double.valueOf(args[1]);
        }
        else if (args[0].equalsIgnoreCase("waypointsIngameScale")) {
            this.waypointsIngameScale = Double.valueOf(args[1]);
        }
        else if (args[0].equalsIgnoreCase("waypointsDistanceScale")) {
            this.waypointsDistanceScale = Double.valueOf(args[1]);
        }
        else if (args[0].equalsIgnoreCase("waypointsNameScale")) {
            this.waypointsNameScale = Double.valueOf(args[1]);
        }
        else if (args[0].equalsIgnoreCase("waypointsClampDepth")) {
            this.waypointsClampDepth = Double.valueOf(args[1]);
        }
        else if (args[0].equalsIgnoreCase("antiAliasing")) {
            this.antiAliasing = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("blockColours")) {
            this.blockColours = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("lighting")) {
            this.lighting = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("dotsScale")) {
            this.dotsSize = ((Double.valueOf(args[1]) == 1.0) ? 2 : 3);
        }
        else if (args[0].equalsIgnoreCase("dotsSize")) {
            this.dotsSize = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("dotsStyle")) {
            this.dotsStyle = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("headsScale")) {
            this.headsScale = Double.valueOf(args[1]);
        }
        else if (args[0].equalsIgnoreCase("dotNameScale")) {
            this.dotNameScale = Double.valueOf(args[1]);
        }
        else if (args[0].equalsIgnoreCase("compassOverWaypoints")) {
            this.compassOverWaypoints = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showBiome")) {
            this.showBiome = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showEntityHeight")) {
            this.showEntityHeight = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showFlowers")) {
            this.showFlowers = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("keepWaypointNames")) {
            this.keepWaypointNames = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("waypointsDistance")) {
            final double oldValue = Double.valueOf(args[1]);
            this.waypointsDistanceExp = ((oldValue <= 0.0) ? 0 : ((int)Math.max(3.0, Math.ceil(Math.log(oldValue) / Math.log(2.0))) - 2));
        }
        else if (args[0].equalsIgnoreCase("waypointsDistanceExp")) {
            this.waypointsDistanceExp = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("waypointsDistanceMin")) {
            this.waypointsDistanceMin = Double.valueOf(args[1]);
        }
        else if (args[0].equalsIgnoreCase("waypointTp")) {
            this.waypointTPCommand = "/" + args[1];
        }
        else if (args[0].equalsIgnoreCase("waypointTPCommand")) {
            this.waypointTPCommand = args[1].replace("^col^", ":");
        }
        else if (args[0].equalsIgnoreCase("arrowScale")) {
            this.arrowScale = Double.valueOf(args[1]);
        }
        else if (args[0].equalsIgnoreCase("arrowColour")) {
            this.arrowColour = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("seed")) {
            ModSettings.serverSlimeSeeds.put(args[1], Long.parseLong(args[2]));
        }
        else if (args[0].equalsIgnoreCase("smoothDots")) {
            this.smoothDots = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("playerHeads")) {
            this.playerIcons = (args[1].equals("true") ? 2 : (args[1].equals("false") ? 1 : Integer.parseInt(args[1])));
        }
        else if (args[0].equalsIgnoreCase("playerIcons")) {
            this.playerIcons = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("mobIcons")) {
            this.mobIcons = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("hostileIcons")) {
            this.hostileIcons = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("tamedIcons")) {
            this.tamedIcons = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("heightLimit")) {
            this.heightLimit = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("worldMap")) {
            this.worldMap = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("terrainDepth")) {
            this.terrainDepth = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("terrainSlopes")) {
            this.terrainSlopes = (args[1].equals("true") ? 2 : (args[1].equals("false") ? 0 : Integer.parseInt(args[1])));
        }
        else if (args[0].equalsIgnoreCase("alwaysArrow") && args[1].equals("true")) {
            this.mainEntityAs = 2;
        }
        else if (args[0].equalsIgnoreCase("mainEntityAs")) {
            this.mainEntityAs = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("blockTransparency")) {
            this.blockTransparency = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("waypointOpacityIngame")) {
            this.waypointOpacityIngame = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("waypointOpacityMap")) {
            this.waypointOpacityMap = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("hideWorldNames")) {
            this.hideWorldNames = (args[1].equals("true") ? 2 : (args[1].equals("false") ? 1 : Integer.parseInt(args[1])));
        }
        else if (args[0].equalsIgnoreCase("openSlimeSettings")) {
            this.openSlimeSettings = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("alwaysShowDistance")) {
            this.alwaysShowDistance = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("playerNames")) {
            this.playerNames = (args[1].equals("true") ? this.playerIcons : (args[1].equals("false") ? 0 : Integer.parseInt(args[1])));
        }
        else if (args[0].equalsIgnoreCase("otherTeamsNames")) {
            this.otherTeamsNames = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("friendlyMobNames")) {
            this.friendlyMobNames = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("hostileMobNames")) {
            this.hostileMobNames = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("itemNames")) {
            this.itemNames = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("otherNames")) {
            this.otherNames = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("tamedMobNames")) {
            this.tamedMobNames = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("showLightLevel")) {
            this.showLightLevel = (args[1].equals("true") ? 1 : (args[1].equals("false") ? 0 : Integer.parseInt(args[1])));
        }
        else if (args[0].equalsIgnoreCase("renderLayerIndex")) {
            this.renderLayerIndex = Integer.parseInt(args[1]);
            if (this.renderLayerIndex >= ForgeEventHandler.OVERLAY_LAYERS.length) {
                this.renderLayerIndex = ForgeEventHandler.OVERLAY_LAYERS.length - 1;
            }
        }
        else if (args[0].equalsIgnoreCase("showTime")) {
            this.showTime = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("biomeColorsVanillaMode")) {
            this.biomeColorsVanillaMode = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("lookingAtAngle")) {
            this.lookingAtAngle = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("lookingAtAngleVertical")) {
            this.lookingAtAngleVertical = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("centeredEnlarged")) {
            this.centeredEnlarged = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("zoomedOutEnlarged")) {
            this.zoomedOutEnlarged = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("entityNametags") || args[0].equalsIgnoreCase("alwaysEntityNametags")) {
            this.alwaysEntityNametags = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("minimapTextAlign")) {
            this.minimapTextAlign = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("showAngles")) {
            this.showAngles = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("waypointsMutualEdit")) {
            this.waypointsMutualEdit = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("compass")) {
            this.compassLocation = (args[1].equals("true") ? 1 : 0);
        }
        else if (args[0].equalsIgnoreCase("compassLocation")) {
            this.compassLocation = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("compassScale")) {
            this.compassScale = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("caveMapsDepth")) {
            this.caveMapsDepth = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("hideWaypointCoordinates")) {
            this.hideWaypointCoordinates = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("renderAllSets")) {
            this.renderAllSets = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("playerArrowOpacity")) {
            this.playerArrowOpacity = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("waypointsBottom")) {
            this.waypointsBottom = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("minimapShape")) {
            this.minimapShape = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("lightOverlayType")) {
            this.lightOverlayType = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("lightOverlayMaxLight")) {
            this.lightOverlayMaxLight = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("lightOverlayMinLight")) {
            this.lightOverlayMinLight = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("lightOverlayColor")) {
            this.lightOverlayColor = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("uiScale")) {
            this.uiScale = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("bossHealthPushBox")) {
            this.bossHealthPushBox = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("potionEffectPushBox")) {
            this.potionEffectPushBox = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("minimapFrame")) {
            this.minimapFrame = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("minimapFrameColor")) {
            this.minimapFrameColor = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("compassColor")) {
            this.compassColor = Integer.parseInt(args[1]);
        }
        else if (args[0].equalsIgnoreCase("itemFramesOnRadar")) {
            this.itemFramesOnRadar = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("showDimensionName")) {
            this.showDimensionName = args[1].equals("true");
        }
        else if (args[0].equalsIgnoreCase("displayNameWhenIconFails")) {
            this.displayNameWhenIconFails = args[1].equals("true");
        }
    }
    
    public void loadWaypointsFromAllSources(final WaypointsManager waypointsManager) throws IOException {
        waypointsManager.getWaypointMap().clear();
        BufferedReader reader = null;
        boolean saveWaypoints = false;
        try {
            reader = new BufferedReader(new FileReader(this.modMain.getConfigFile()));
            String s;
            while ((s = reader.readLine()) != null) {
                final String[] args = s.split(":");
                try {
                    if (!this.checkWaypointsLineOLD(args, waypointsManager)) {
                        continue;
                    }
                    saveWaypoints = true;
                }
                catch (final Exception e) {
                    System.out.println("Skipping setting:" + args[0]);
                }
            }
        }
        finally {
            if (reader != null) {
                reader.close();
            }
        }
        if (this.modMain.getWaypointsFile().exists()) {
            this.loadOldWaypoints(this.modMain.getWaypointsFile(), waypointsManager);
            saveWaypoints = true;
        }
        this.loadAllWaypoints(waypointsManager);
        if (saveWaypoints) {
            this.saveAllWaypoints(waypointsManager);
            this.saveSettings();
        }
        waypointsManager.onLoad();
    }
    
    public void loadDefaultSettings() throws IOException {
        final File mainConfigFile = this.modMain.getConfigFile();
        final File defaultConfigFile = mainConfigFile.toPath().getParent().resolveSibling("defaultconfigs").resolve(mainConfigFile.getName()).toFile();
        if (defaultConfigFile.exists()) {
            this.loadSettingsFile(defaultConfigFile);
        }
    }
    
    public void loadSettings() throws IOException {
        this.loadDefaultSettings();
        final File mainConfigFile = this.modMain.getConfigFile();
        final Path configFolderPath = mainConfigFile.toPath().getParent();
        if (!Files.exists(configFolderPath, new LinkOption[0])) {
            Files.createDirectories(configFolderPath, (FileAttribute<?>[])new FileAttribute[0]);
        }
        if (!mainConfigFile.exists()) {
            this.saveSettings();
            return;
        }
        this.loadSettingsFile(mainConfigFile);
    }
    
    private void loadSettingsFile(final File file) throws IOException {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(file));
            String s;
            while ((s = reader.readLine()) != null) {
                final String[] args = s.split(":");
                try {
                    this.readSetting(args);
                    if (!args[0].equalsIgnoreCase("interface")) {
                        continue;
                    }
                    final Iterator<Interface> iter = this.modMain.getInterfaces().getInterfaceIterator();
                    while (iter.hasNext()) {
                        final Interface l = iter.next();
                        if (args[1].equals(l.getIname())) {
                            l.setX(Integer.parseInt(args[2]));
                            l.setY(Integer.parseInt(args[3]));
                            l.setActualx(l.getX());
                            l.setActualy(l.getY());
                            l.setCentered(args[4].equals("true"));
                            l.setFlipped(args[5].equals("true"));
                            l.setFromRight(args[6].equals("true"));
                            if (args.length > 7) {
                                l.setFromBottom(args[7].equals("true"));
                            }
                            l.backup();
                            break;
                        }
                    }
                }
                catch (final Exception e) {
                    System.out.println("Skipping setting:" + args[0]);
                }
            }
        }
        finally {
            if (reader != null) {
                reader.close();
            }
        }
    }
    
    public String getMoreKeybindings(String s, final ModOptions par1EnumOptions) {
        final boolean clientSetting = this.getClientBooleanValue(par1EnumOptions);
        final boolean serverSetting = this.getBooleanValue(par1EnumOptions);
        s = s + getTranslation(clientSetting) + ((serverSetting != clientSetting) ? ("§e (" + getTranslation(serverSetting) + ")") : "");
        return s;
    }
    
    public String getKeyBinding(final ModOptions par1EnumOptions) {
        if (par1EnumOptions.isIngameOnly() && !canEditIngameSettings()) {
            return par1EnumOptions.getEnumString();
        }
        String s = par1EnumOptions.getEnumString() + ": ";
        final boolean usingSafeMode = (this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().isTriedFBO() && !this.modMain.getInterfaces().getMinimapInterface().usingFBO()) || this.mapSafeMode;
        if (par1EnumOptions == ModOptions.CHUNK_GRID) {
            s += ((this.chunkGrid > -1) ? ("§" + ModSettings.ENCHANT_COLORS[this.chunkGrid] + I18n.func_135052_a(ModSettings.ENCHANT_COLOR_NAMES[this.chunkGrid], new Object[0])) : I18n.func_135052_a("gui.xaero_off", new Object[0]));
        }
        else if (par1EnumOptions == ModOptions.LIGHT_OVERLAY_COLOR) {
            s = s + "§" + ModSettings.ENCHANT_COLORS[this.lightOverlayColor] + I18n.func_135052_a(ModSettings.ENCHANT_COLOR_NAMES[this.lightOverlayColor], new Object[0]);
        }
        else if (par1EnumOptions == ModOptions.UI_SCALE) {
            s += ((this.uiScale <= 1) ? (I18n.func_135052_a("gui.xaero_ui_scale_auto", new Object[0]) + " (" + this.getAutoMinimapScale() + ")") : ((this.uiScale == 11) ? (I18n.func_135052_a("gui.xaero_ui_scale_mc", new Object[0]) + " (" + new ScaledResolution(Minecraft.func_71410_x()).func_78325_e() + ")") : Integer.valueOf(this.uiScale)));
        }
        else if (par1EnumOptions == ModOptions.LIGHT_OVERLAY_MAX_LIGHT) {
            s += this.lightOverlayMaxLight;
        }
        else if (par1EnumOptions == ModOptions.LIGHT_OVERLAY_MIN_LIGHT) {
            s += this.lightOverlayMinLight;
        }
        else if (par1EnumOptions == ModOptions.MINIMAP_FRAME_COLOR) {
            s = s + "§" + ModSettings.ENCHANT_COLORS[this.minimapFrameColor] + I18n.func_135052_a(ModSettings.ENCHANT_COLOR_NAMES[this.minimapFrameColor], new Object[0]);
        }
        else if (par1EnumOptions == ModOptions.COMPASS_COLOR) {
            s = s + "§" + ModSettings.ENCHANT_COLORS[this.compassColor] + I18n.func_135052_a(ModSettings.ENCHANT_COLOR_NAMES[this.compassColor], new Object[0]);
        }
        else if (par1EnumOptions == ModOptions.DOTS_SIZE) {
            s += this.dotsSize;
            if (usingSafeMode) {
                s = s + "§e (" + getTranslation(false) + ")";
            }
        }
        else if (par1EnumOptions == ModOptions.SIZE) {
            s += ((this.minimapSize > 0) ? (this.minimapSize + "") : (I18n.func_135052_a("gui.xaero_auto_map_size", new Object[0]) + " (" + this.getMinimapSize(new ScaledResolution(Minecraft.func_71410_x()).func_78325_e()) + ")"));
        }
        else if (par1EnumOptions == ModOptions.WAYPOINTS_CLAMP_DEPTH) {
            final double fov = Minecraft.func_71410_x().field_71474_y.field_74334_X;
            final int height = Minecraft.func_71410_x().field_71440_d;
            s += ((this.waypointsClampDepth > 0.0) ? (this.waypointsClampDepth + "") : (I18n.func_135052_a("gui.xaero_auto_clamp_depth", new Object[0]) + " (" + String.format("%.3f", this.getWaypointsClampDepth(fov, height)) + ")"));
        }
        else {
            if (par1EnumOptions == ModOptions.WAYPOINTS_SCALE || par1EnumOptions == ModOptions.WAYPOINTS_DISTANCE_SCALE || par1EnumOptions == ModOptions.WAYPOINTS_NAME_SCALE) {
                return this.getEnumFloatSliderText(s, "%.3f", par1EnumOptions);
            }
            if (par1EnumOptions == ModOptions.HEADS_SCALE) {
                return this.getEnumFloatSliderText(s, "%.2f", par1EnumOptions);
            }
            if (par1EnumOptions.getEnumFloat()) {
                return this.getEnumFloatSliderText(s, "%.1f", par1EnumOptions);
            }
            if (par1EnumOptions == ModOptions.ZOOM) {
                s = s + this.zooms[this.zoom] + "x";
            }
            else if (par1EnumOptions == ModOptions.DISTANCE) {
                s += I18n.func_135052_a(ModSettings.distanceTypes[this.distance], new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.SLIME_CHUNKS && this.customSlimeSeedNeeded(XaeroMinimapSession.getCurrentSession())) {
                s = par1EnumOptions.getEnumString();
            }
            else if (par1EnumOptions == ModOptions.EAMOUNT) {
                s = ((this.entityAmount == 0) ? (s + I18n.func_135052_a("gui.xaero_unlimited", new Object[0])) : (s + 100 * this.entityAmount));
            }
            else if (par1EnumOptions == ModOptions.CAVE_MAPS) {
                if (this.caveMaps == 0) {
                    s += I18n.func_135052_a("gui.xaero_off", new Object[0]);
                }
                else {
                    final int roofSideSize = this.caveMaps * 2 - 1;
                    s = s + roofSideSize + "x" + roofSideSize + " " + I18n.func_135052_a("gui.xaero_roof", new Object[0]);
                    if (!this.getCaveMaps()) {
                        s = s + "§e (" + getTranslation(false) + ")";
                    }
                }
            }
            else if (par1EnumOptions == ModOptions.CAVE_ZOOM) {
                if (this.caveZoom == 0) {
                    s += I18n.func_135052_a("gui.xaero_off", new Object[0]);
                }
                else {
                    s = s + (1 + this.caveZoom) + "x";
                }
            }
            else if (par1EnumOptions == ModOptions.HIDE_WORLD_NAMES) {
                s += ((this.hideWorldNames == 0) ? I18n.func_135052_a("gui.xaero_off", new Object[0]) : ((this.hideWorldNames == 1) ? I18n.func_135052_a("gui.xaero_partial", new Object[0]) : I18n.func_135052_a("gui.xaero_full", new Object[0])));
            }
            else if (par1EnumOptions == ModOptions.SHOW_TIME) {
                s += ((this.showTime == 0) ? I18n.func_135052_a("gui.xaero_off", new Object[0]) : (((this.showTime < 3) ? (I18n.func_135052_a("gui.xaero_day", new Object[0]) + "+") : "") + (((this.showTime - 1) % 2 == 0) ? I18n.func_135052_a("gui.xaero_24h", new Object[0]) : I18n.func_135052_a("gui.xaero_12h", new Object[0]))));
            }
            else if (par1EnumOptions == ModOptions.MINIMAP_TEXT_ALIGN) {
                s += ((this.minimapTextAlign == 0) ? I18n.func_135052_a("gui.xaero_center", new Object[0]) : ((this.minimapTextAlign == 1) ? I18n.func_135052_a("gui.xaero_left", new Object[0]) : I18n.func_135052_a("gui.xaero_right", new Object[0])));
            }
            else if (par1EnumOptions == ModOptions.ARROW_COLOUR) {
                String colourName = "gui.xaero_team";
                if (this.arrowColour != -1) {
                    colourName = this.arrowColourNames[this.arrowColour];
                }
                s += I18n.func_135052_a(colourName, new Object[0]);
            }
            else if (this.usesWorldMapValue(par1EnumOptions)) {
                s = s + "§e" + I18n.func_135052_a("gui.xaero_world_map", new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.COLOURS) {
                s += I18n.func_135052_a(ModSettings.blockColourTypes[this.getBlockColours()], new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.TERRAIN_SLOPES) {
                s += I18n.func_135052_a(ModSettings.SLOPES_MODES[this.terrainSlopes], new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.RENDER_LAYER) {
                s += this.renderLayerIndex;
            }
            else if (par1EnumOptions == ModOptions.MAIN_ENTITY_AS) {
                s += ((this.mainEntityAs == 0) ? I18n.func_135052_a("gui.xaero_crosshair", new Object[0]) : ((this.mainEntityAs == 1) ? I18n.func_135052_a("gui.xaero_dot", new Object[0]) : I18n.func_135052_a("gui.xaero_arrow", new Object[0])));
            }
            else if (par1EnumOptions == ModOptions.SHOW_LIGHT_LEVEL) {
                s += I18n.func_135052_a(ModSettings.SHOW_LIGHT_LEVEL_NAMES[this.showLightLevel], new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.MINIMAP_SHAPE) {
                s += I18n.func_135052_a(ModSettings.MINIMAP_SHAPES[this.minimapShape], new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.LIGHT_OVERLAY_TYPE) {
                s += I18n.func_135052_a(ModSettings.SHOW_LIGHT_LEVEL_NAMES[(this.lightOverlayType < 0) ? 0 : this.lightOverlayType], new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.DOTS_STYLE) {
                s += I18n.func_135052_a(ModSettings.DOTS_STYLES[this.dotsStyle], new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.BOSS_HEALTH_PUSHBOX) {
                s += I18n.func_135052_a(ModSettings.PUSHBOX_OPTIONS[this.bossHealthPushBox], new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.POTION_EFFECTS_PUSHBOX) {
                s += I18n.func_135052_a(ModSettings.PUSHBOX_OPTIONS[this.potionEffectPushBox], new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.MINIMAP_FRAME) {
                s += I18n.func_135052_a(ModSettings.FRAME_OPTIONS[this.minimapFrame], new Object[0]);
            }
            else if (par1EnumOptions == ModOptions.COMPASS_LOCATION) {
                s += I18n.func_135052_a(ModSettings.COMPASS_OPTIONS[this.compassLocation], new Object[0]);
            }
            else {
                s = this.getMoreKeybindings(s, par1EnumOptions);
            }
        }
        return s;
    }
    
    public boolean usesWorldMapValue(final ModOptions par1EnumOptions) {
        return (par1EnumOptions == ModOptions.COLOURS || par1EnumOptions == ModOptions.IGNORE_HEIGHTMAPS || par1EnumOptions == ModOptions.REDSTONE || par1EnumOptions == ModOptions.FLOWERS || par1EnumOptions == ModOptions.BIOMES_VANILLA || (par1EnumOptions == ModOptions.LIGHT && !this.separateLighting()) || par1EnumOptions == ModOptions.TERRAIN_DEPTH || par1EnumOptions == ModOptions.TERRAIN_SLOPES) && this.modMain.getSupportMods().shouldUseWorldMapChunks();
    }
    
    protected String getEnumFloatSliderText(final String s, final String f, final ModOptions par1EnumOptions) {
        String f2 = String.format(f, this.getOptionFloatValue(par1EnumOptions));
        if (par1EnumOptions == ModOptions.WAYPOINTS_DISTANCE) {
            final double waypointsDistance = this.getMaxWaypointsDistance();
            if (waypointsDistance == 0.0) {
                f2 = I18n.func_135052_a("gui.xaero_unlimited", new Object[0]);
            }
            else {
                f2 = (int)waypointsDistance + "m";
            }
        }
        else if (par1EnumOptions == ModOptions.WAYPOINTS_DISTANCE_MIN) {
            if (this.waypointsDistanceMin == 0.0) {
                f2 = I18n.func_135052_a("gui.xaero_off", new Object[0]);
            }
            else {
                f2 = (int)this.waypointsDistanceMin + "m";
            }
        }
        else if (par1EnumOptions == ModOptions.ARROW_SCALE) {
            f2 += "x";
        }
        return s + f2;
    }
    
    public boolean getBooleanValue(final ModOptions o) {
        if (o == ModOptions.MINIMAP) {
            return this.getMinimap();
        }
        if (o == ModOptions.CAVE_MAPS) {
            return this.getCaveMaps();
        }
        if (o == ModOptions.DISPLAY_OTHER_TEAM) {
            return this.getShowOtherTeam();
        }
        if (o == ModOptions.WAYPOINTS) {
            return this.getShowWaypoints();
        }
        if (o == ModOptions.DEATHPOINTS) {
            return this.getDeathpoints();
        }
        if (o == ModOptions.OLD_DEATHPOINTS) {
            return this.getOldDeathpoints();
        }
        if (o == ModOptions.INGAME_WAYPOINTS) {
            return this.getShowIngameWaypoints();
        }
        if (o == ModOptions.COORDS) {
            return this.getShowCoords();
        }
        if (o == ModOptions.NORTH) {
            return this.getLockNorth(this.getMinimapSize(new ScaledResolution(Minecraft.func_71410_x()).func_78325_e()), this.minimapShape);
        }
        if (o == ModOptions.PLAYERS) {
            return this.getShowPlayers();
        }
        if (o == ModOptions.HOSTILE) {
            return this.getShowHostile();
        }
        if (o == ModOptions.MOBS) {
            return this.getShowMobs();
        }
        if (o == ModOptions.ITEMS) {
            return this.getShowItems();
        }
        if (o == ModOptions.ENTITIES) {
            return this.getShowOther();
        }
        if (o == ModOptions.SAFE_MAP) {
            return this.mapSafeMode || (this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().isTriedFBO() && !this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().isLoadedFBO());
        }
        if (o == ModOptions.AA) {
            return this.getAntiAliasing();
        }
        if (o == ModOptions.SMOOTH_DOTS) {
            return this.getSmoothDots();
        }
        if (o == ModOptions.WORLD_MAP) {
            return this.getUseWorldMap();
        }
        if (o == ModOptions.TERRAIN_DEPTH) {
            return this.getTerrainDepth();
        }
        if (o == ModOptions.TAMED) {
            return this.getShowTamedMobs();
        }
        return this.getClientBooleanValue(o);
    }
    
    public boolean getClientBooleanValue(final ModOptions o) {
        if (o.isIngameOnly() && !canEditIngameSettings()) {
            return false;
        }
        if (o == ModOptions.IGNORE_HEIGHTMAPS) {
            return this.isIgnoreHeightmaps();
        }
        if (o == ModOptions.MINIMAP) {
            return this.minimap;
        }
        if (o == ModOptions.DISPLAY_OTHER_TEAM) {
            return this.showOtherTeam;
        }
        if (o == ModOptions.WAYPOINTS) {
            return this.showWaypoints;
        }
        if (o == ModOptions.DEATHPOINTS) {
            return this.deathpoints;
        }
        if (o == ModOptions.OLD_DEATHPOINTS) {
            return this.oldDeathpoints;
        }
        if (o == ModOptions.INGAME_WAYPOINTS) {
            return this.showIngameWaypoints;
        }
        if (o == ModOptions.REDSTONE) {
            return this.displayRedstone;
        }
        if (o == ModOptions.COORDS) {
            return this.showCoords;
        }
        if (o == ModOptions.NORTH) {
            return this.lockNorth;
        }
        if (o == ModOptions.PLAYERS) {
            return this.showPlayers;
        }
        if (o == ModOptions.HOSTILE) {
            return this.showHostile;
        }
        if (o == ModOptions.MOBS) {
            return this.showMobs;
        }
        if (o == ModOptions.ITEMS) {
            return this.showItems;
        }
        if (o == ModOptions.ENTITIES) {
            return this.showOther;
        }
        if (o == ModOptions.SLIME_CHUNKS) {
            return this.slimeChunks;
        }
        if (o == ModOptions.SAFE_MAP) {
            return this.mapSafeMode;
        }
        if (o == ModOptions.AA) {
            return this.antiAliasing;
        }
        if (o == ModOptions.LIGHT) {
            return this.lighting;
        }
        if (o == ModOptions.COMPASS) {
            return this.compassOverWaypoints;
        }
        if (o == ModOptions.BIOME) {
            return this.showBiome;
        }
        if (o == ModOptions.ENTITY_HEIGHT) {
            return this.showEntityHeight;
        }
        if (o == ModOptions.FLOWERS) {
            return this.showFlowers;
        }
        if (o == ModOptions.KEEP_WP_NAMES) {
            return this.keepWaypointNames;
        }
        if (o == ModOptions.SMOOTH_DOTS) {
            return this.smoothDots;
        }
        if (o == ModOptions.WORLD_MAP) {
            return this.worldMap;
        }
        if (o == ModOptions.CAPES) {
            return Patreon.isShowCapes();
        }
        if (o == ModOptions.TERRAIN_DEPTH) {
            return this.terrainDepth;
        }
        if (o == ModOptions.BLOCK_TRANSPARENCY) {
            return this.blockTransparency;
        }
        if (o == ModOptions.OPEN_SLIME_SETTINGS) {
            return this.openSlimeSettings;
        }
        if (o == ModOptions.ALWAYS_SHOW_DISTANCE) {
            return this.alwaysShowDistance;
        }
        if (o == ModOptions.BIOMES_VANILLA) {
            return this.biomeColorsVanillaMode;
        }
        if (o == ModOptions.CENTERED_ENLARGED) {
            return this.centeredEnlarged;
        }
        if (o == ModOptions.ZOOMED_OUT_ENLARGED) {
            return this.zoomedOutEnlarged;
        }
        if (o == ModOptions.ENTITY_NAMETAGS) {
            return this.alwaysEntityNametags;
        }
        if (o == ModOptions.SHOW_ANGLES) {
            return this.showAngles;
        }
        if (o == ModOptions.HIDE_WP_COORDS) {
            return this.hideWaypointCoordinates;
        }
        if (o == ModOptions.WAYPOINTS_ALL_SETS) {
            return this.renderAllSets;
        }
        if (o == ModOptions.WAYPOINTS_BOTTOM) {
            return this.waypointsBottom;
        }
        if (o == ModOptions.TAMED) {
            return this.showTamed;
        }
        if (o == ModOptions.RADAR_ITEM_FRAMES) {
            return this.itemFramesOnRadar;
        }
        if (o == ModOptions.SHOW_DIMENSION_NAME) {
            return this.showDimensionName;
        }
        return o == ModOptions.ICON_NAME_FALLBACK && this.displayNameWhenIconFails;
    }
    
    public static String getTranslation(final boolean o) {
        return I18n.func_135052_a("gui.xaero_" + (o ? "on" : "off"), new Object[0]);
    }
    
    public void setOptionValue(final ModOptions par1EnumOptions, final int par2) throws IOException {
        if (par1EnumOptions.isIngameOnly() && !canEditIngameSettings()) {
            return;
        }
        if (this.usesWorldMapValue(par1EnumOptions)) {
            this.modMain.getSupportMods().worldmapSupport.openSettings();
            return;
        }
        if (par1EnumOptions == ModOptions.ZOOM) {
            this.zoom = (this.zoom + 1) % this.zooms.length;
        }
        else if (par1EnumOptions == ModOptions.EAMOUNT) {
            this.entityAmount = (this.entityAmount + 1) % 11;
        }
        else if (par1EnumOptions == ModOptions.MINIMAP) {
            this.minimap = !this.minimap;
        }
        else if (par1EnumOptions == ModOptions.CAVE_MAPS) {
            this.caveMaps = (this.caveMaps + 1) % 4;
        }
        else if (par1EnumOptions == ModOptions.CAVE_ZOOM) {
            this.caveZoom = (this.caveZoom + 1) % 4;
        }
        else if (par1EnumOptions == ModOptions.DISPLAY_OTHER_TEAM) {
            this.showOtherTeam = !this.showOtherTeam;
        }
        else if (par1EnumOptions == ModOptions.WAYPOINTS) {
            this.showWaypoints = !this.showWaypoints;
        }
        else if (par1EnumOptions == ModOptions.DEATHPOINTS) {
            this.deathpoints = !this.deathpoints;
        }
        else if (par1EnumOptions == ModOptions.OLD_DEATHPOINTS) {
            this.oldDeathpoints = !this.oldDeathpoints;
        }
        else if (par1EnumOptions == ModOptions.INGAME_WAYPOINTS) {
            this.showIngameWaypoints = !this.showIngameWaypoints;
        }
        else if (par1EnumOptions == ModOptions.REDSTONE) {
            this.displayRedstone = !this.displayRedstone;
        }
        else if (par1EnumOptions == ModOptions.DISTANCE) {
            this.distance = (this.distance + 1) % ModSettings.distanceTypes.length;
        }
        else if (par1EnumOptions == ModOptions.COORDS) {
            this.showCoords = !this.showCoords;
        }
        else if (par1EnumOptions == ModOptions.NORTH) {
            this.lockNorth = !this.lockNorth;
        }
        else if (par1EnumOptions == ModOptions.PLAYERS) {
            this.showPlayers = !this.showPlayers;
        }
        else if (par1EnumOptions == ModOptions.HOSTILE) {
            this.showHostile = !this.showHostile;
        }
        else if (par1EnumOptions == ModOptions.MOBS) {
            this.showMobs = !this.showMobs;
        }
        else if (par1EnumOptions == ModOptions.ITEMS) {
            this.showItems = !this.showItems;
        }
        else if (par1EnumOptions == ModOptions.ENTITIES) {
            this.showOther = !this.showOther;
        }
        else if (par1EnumOptions == ModOptions.TAMED) {
            this.showTamed = !this.showTamed;
        }
        else if (par1EnumOptions == ModOptions.SLIME_CHUNKS) {
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            if (this.customSlimeSeedNeeded(minimapSession)) {
                final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
                final GuiScreen currentEscScreen = (current instanceof ScreenBase) ? ((ScreenBase)current).escape : null;
                Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiSlimeSeed(this.modMain, minimapSession.getWaypointsManager(), current, currentEscScreen));
                return;
            }
            this.slimeChunks = !this.slimeChunks;
        }
        else if (par1EnumOptions == ModOptions.SAFE_MAP) {
            this.mapSafeMode = !this.mapSafeMode;
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            if (minimapSession != null) {
                minimapSession.getMinimapProcessor().setToResetImage(true);
            }
        }
        else if (par1EnumOptions == ModOptions.AA) {
            this.antiAliasing = !this.antiAliasing;
        }
        else if (par1EnumOptions == ModOptions.COLOURS) {
            this.blockColours = (this.blockColours + 1) % ModSettings.blockColourTypes.length;
        }
        else if (par1EnumOptions == ModOptions.LIGHT) {
            this.lighting = !this.lighting;
        }
        else if (par1EnumOptions == ModOptions.COMPASS) {
            this.compassOverWaypoints = !this.compassOverWaypoints;
        }
        else if (par1EnumOptions == ModOptions.BIOME) {
            this.showBiome = !this.showBiome;
        }
        else if (par1EnumOptions == ModOptions.ENTITY_HEIGHT) {
            this.showEntityHeight = !this.showEntityHeight;
        }
        else if (par1EnumOptions == ModOptions.FLOWERS) {
            this.showFlowers = !this.showFlowers;
        }
        else if (par1EnumOptions == ModOptions.KEEP_WP_NAMES) {
            this.keepWaypointNames = !this.keepWaypointNames;
        }
        else if (par1EnumOptions == ModOptions.ARROW_COLOUR) {
            ++this.arrowColour;
            if (this.arrowColour == this.arrowColours.length) {
                this.arrowColour = -1;
            }
        }
        else if (par1EnumOptions == ModOptions.SMOOTH_DOTS) {
            this.smoothDots = !this.smoothDots;
        }
        else if (par1EnumOptions == ModOptions.DOTS_STYLE) {
            this.dotsStyle = (this.dotsStyle + 1) % ModSettings.DOTS_STYLES.length;
        }
        else if (par1EnumOptions == ModOptions.WORLD_MAP) {
            this.worldMap = !this.worldMap;
        }
        else if (par1EnumOptions == ModOptions.CAPES) {
            Patreon.setShowCapes(!Patreon.isShowCapes());
            Patreon.saveSettings();
        }
        else if (par1EnumOptions == ModOptions.TERRAIN_DEPTH) {
            this.terrainDepth = !this.terrainDepth;
        }
        else if (par1EnumOptions == ModOptions.TERRAIN_SLOPES) {
            this.terrainSlopes = (this.terrainSlopes + 1) % 4;
        }
        else if (par1EnumOptions == ModOptions.MAIN_ENTITY_AS) {
            this.mainEntityAs = (this.mainEntityAs + 1) % 3;
        }
        else if (par1EnumOptions == ModOptions.BLOCK_TRANSPARENCY) {
            this.blockTransparency = !this.blockTransparency;
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            if (minimapSession != null) {
                minimapSession.getMinimapProcessor().setToResetImage(true);
            }
        }
        else if (par1EnumOptions == ModOptions.HIDE_WORLD_NAMES) {
            this.hideWorldNames = (this.hideWorldNames + 1) % 3;
        }
        else if (par1EnumOptions == ModOptions.OPEN_SLIME_SETTINGS) {
            this.openSlimeSettings = !this.openSlimeSettings;
        }
        else if (par1EnumOptions == ModOptions.ALWAYS_SHOW_DISTANCE) {
            this.alwaysShowDistance = !this.alwaysShowDistance;
        }
        else if (par1EnumOptions == ModOptions.SHOW_LIGHT_LEVEL) {
            this.showLightLevel = (this.showLightLevel + 1) % 4;
        }
        else if (par1EnumOptions == ModOptions.RENDER_LAYER) {
            this.renderLayerIndex = (this.renderLayerIndex + 1) % ForgeEventHandler.OVERLAY_LAYERS.length;
        }
        else if (par1EnumOptions == ModOptions.SHOW_TIME) {
            this.showTime = (this.showTime + 1) % 5;
        }
        else if (par1EnumOptions == ModOptions.BIOMES_VANILLA) {
            this.biomeColorsVanillaMode = !this.biomeColorsVanillaMode;
        }
        else if (par1EnumOptions == ModOptions.CENTERED_ENLARGED) {
            this.centeredEnlarged = !this.centeredEnlarged;
        }
        else if (par1EnumOptions == ModOptions.ZOOMED_OUT_ENLARGED) {
            this.zoomedOutEnlarged = !this.zoomedOutEnlarged;
        }
        else if (par1EnumOptions == ModOptions.ENTITY_NAMETAGS) {
            this.alwaysEntityNametags = !this.alwaysEntityNametags;
        }
        else if (par1EnumOptions == ModOptions.MINIMAP_TEXT_ALIGN) {
            this.minimapTextAlign = (this.minimapTextAlign + 1) % 3;
        }
        else if (par1EnumOptions == ModOptions.SHOW_ANGLES) {
            this.showAngles = !this.showAngles;
        }
        else if (par1EnumOptions == ModOptions.COMPASS_LOCATION) {
            this.compassLocation = (this.compassLocation + 1) % ModSettings.COMPASS_OPTIONS.length;
        }
        else if (par1EnumOptions == ModOptions.HIDE_WP_COORDS) {
            this.hideWaypointCoordinates = !this.hideWaypointCoordinates;
        }
        else if (par1EnumOptions == ModOptions.WAYPOINTS_ALL_SETS) {
            this.renderAllSets = !this.renderAllSets;
        }
        else if (par1EnumOptions == ModOptions.IGNORE_HEIGHTMAPS) {
            final WaypointWorldRootContainer currentRootContainer = XaeroMinimapSession.getCurrentSession().getWaypointsManager().getAutoWorld().getContainer().getRootContainer();
            currentRootContainer.setIgnoreHeightmaps(!currentRootContainer.isIgnoreHeightmaps());
            currentRootContainer.saveConfig();
        }
        else if (par1EnumOptions == ModOptions.WAYPOINTS_BOTTOM) {
            this.waypointsBottom = !this.waypointsBottom;
        }
        else if (par1EnumOptions == ModOptions.MINIMAP_SHAPE) {
            this.minimapShape = (this.minimapShape + 1) % 2;
        }
        else if (par1EnumOptions == ModOptions.LIGHT_OVERLAY_TYPE) {
            if (this.lightOverlayType < 0) {
                this.lightOverlayType = 0;
            }
            this.lightOverlayType = (this.lightOverlayType + 1) % 4;
        }
        else if (par1EnumOptions == ModOptions.BOSS_HEALTH_PUSHBOX) {
            this.bossHealthPushBox = (this.bossHealthPushBox + 1) % 3;
        }
        else if (par1EnumOptions == ModOptions.POTION_EFFECTS_PUSHBOX) {
            this.potionEffectPushBox = (this.potionEffectPushBox + 1) % 3;
        }
        else if (par1EnumOptions == ModOptions.MINIMAP_FRAME) {
            this.minimapFrame = (this.minimapFrame + 1) % ModSettings.FRAME_OPTIONS.length;
        }
        else if (par1EnumOptions == ModOptions.RADAR_ITEM_FRAMES) {
            this.itemFramesOnRadar = !this.itemFramesOnRadar;
        }
        else if (par1EnumOptions == ModOptions.SHOW_DIMENSION_NAME) {
            this.showDimensionName = !this.showDimensionName;
        }
        else if (par1EnumOptions == ModOptions.ICON_NAME_FALLBACK) {
            this.displayNameWhenIconFails = !this.displayNameWhenIconFails;
        }
        this.saveSettings();
        if (Minecraft.func_71410_x().field_71462_r != null) {
            Minecraft.func_71410_x().field_71462_r.func_146280_a(Minecraft.func_71410_x(), Minecraft.func_71410_x().field_71462_r.field_146294_l, Minecraft.func_71410_x().field_71462_r.field_146295_m);
        }
    }
    
    public void setOptionFloatValue(final ModOptions options, final double f) throws IOException {
        if (options.isIngameOnly() && !canEditIngameSettings()) {
            return;
        }
        if (options == ModOptions.OPACITY) {
            this.minimapOpacity = f;
        }
        if (options == ModOptions.WAYPOINTS_SCALE) {
            this.waypointsIngameScale = f;
        }
        if (options == ModOptions.WAYPOINTS_DISTANCE_SCALE) {
            this.waypointsDistanceScale = f;
        }
        if (options == ModOptions.WAYPOINTS_NAME_SCALE) {
            this.waypointsNameScale = f;
        }
        if (options == ModOptions.WAYPOINTS_CLAMP_DEPTH) {
            this.waypointsClampDepth = f;
        }
        if (options == ModOptions.DOTS_SIZE) {
            this.dotsSize = (int)f;
        }
        if (options == ModOptions.HEADS_SCALE) {
            if (f < 1.0 != this.headsScale < 1.0 || f < 1.0) {
                this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().resetEntityIcons();
            }
            this.headsScale = f;
        }
        if (options == ModOptions.DOT_NAME_SCALE) {
            this.dotNameScale = f;
        }
        if (options == ModOptions.WAYPOINTS_DISTANCE) {
            this.waypointsDistanceExp = (int)f;
        }
        if (options == ModOptions.WAYPOINTS_DISTANCE_MIN) {
            this.waypointsDistanceMin = (int)f;
        }
        if (options == ModOptions.ARROW_SCALE) {
            this.arrowScale = f;
        }
        if (options == ModOptions.HEIGHT_LIMIT) {
            this.heightLimit = (int)f;
        }
        if (options == ModOptions.WAYPOINT_OPACITY_INGAME) {
            this.waypointOpacityIngame = (int)f;
        }
        if (options == ModOptions.WAYPOINT_OPACITY_MAP) {
            this.waypointOpacityMap = (int)f;
        }
        if (options == ModOptions.WAYPOINT_LOOKING_ANGLE) {
            this.lookingAtAngle = (int)f;
        }
        if (options == ModOptions.WAYPOINT_VERTICAL_LOOKING_ANGLE) {
            this.lookingAtAngleVertical = (int)f;
        }
        if (options == ModOptions.CAVE_MAPS_DEPTH) {
            this.caveMapsDepth = (int)f;
        }
        if (options == ModOptions.CHUNK_GRID) {
            this.chunkGrid = (int)f;
        }
        if (options == ModOptions.PLAYER_ARROW_OPACITY) {
            this.playerArrowOpacity = (int)f;
        }
        if (options == ModOptions.LIGHT_OVERLAY_COLOR) {
            this.lightOverlayColor = (int)f;
        }
        if (options == ModOptions.LIGHT_OVERLAY_MAX_LIGHT) {
            this.lightOverlayMaxLight = (int)f;
        }
        if (options == ModOptions.LIGHT_OVERLAY_MIN_LIGHT) {
            this.lightOverlayMinLight = (int)f;
        }
        if (options == ModOptions.SIZE) {
            if (f == 54.0) {
                this.minimapSize = 0;
            }
            else {
                this.minimapSize = (int)f;
            }
        }
        if (options == ModOptions.UI_SCALE) {
            this.uiScale = (int)f;
        }
        if (options == ModOptions.MINIMAP_FRAME_COLOR) {
            this.minimapFrameColor = (int)f;
        }
        if (options == ModOptions.COMPASS_SCALE) {
            this.compassScale = (int)f;
        }
        if (options == ModOptions.COMPASS_COLOR) {
            this.compassColor = (int)f;
        }
        this.saveSettings();
    }
    
    public double getOptionFloatValue(final ModOptions options) {
        if (options.isIngameOnly() && !canEditIngameSettings()) {
            return 0.0;
        }
        if (options == ModOptions.OPACITY) {
            return this.minimapOpacity;
        }
        if (options == ModOptions.WAYPOINTS_SCALE) {
            return this.waypointsIngameScale;
        }
        if (options == ModOptions.WAYPOINTS_DISTANCE_SCALE) {
            return this.waypointsDistanceScale;
        }
        if (options == ModOptions.WAYPOINTS_NAME_SCALE) {
            return this.waypointsNameScale;
        }
        if (options == ModOptions.WAYPOINTS_CLAMP_DEPTH) {
            return this.waypointsClampDepth;
        }
        if (options == ModOptions.DOTS_SIZE) {
            return this.dotsSize;
        }
        if (options == ModOptions.HEADS_SCALE) {
            return this.headsScale;
        }
        if (options == ModOptions.DOT_NAME_SCALE) {
            return this.dotNameScale;
        }
        if (options == ModOptions.WAYPOINTS_DISTANCE) {
            return this.waypointsDistanceExp;
        }
        if (options == ModOptions.WAYPOINTS_DISTANCE_MIN) {
            return this.waypointsDistanceMin;
        }
        if (options == ModOptions.ARROW_SCALE) {
            return this.arrowScale;
        }
        if (options == ModOptions.HEIGHT_LIMIT) {
            return this.heightLimit;
        }
        if (options == ModOptions.WAYPOINT_OPACITY_INGAME) {
            return this.waypointOpacityIngame;
        }
        if (options == ModOptions.WAYPOINT_OPACITY_MAP) {
            return this.waypointOpacityMap;
        }
        if (options == ModOptions.WAYPOINT_LOOKING_ANGLE) {
            return this.lookingAtAngle;
        }
        if (options == ModOptions.WAYPOINT_VERTICAL_LOOKING_ANGLE) {
            return this.lookingAtAngleVertical;
        }
        if (options == ModOptions.CAVE_MAPS_DEPTH) {
            return this.caveMapsDepth;
        }
        if (options == ModOptions.CHUNK_GRID) {
            return this.chunkGrid;
        }
        if (options == ModOptions.PLAYER_ARROW_OPACITY) {
            return this.playerArrowOpacity;
        }
        if (options == ModOptions.LIGHT_OVERLAY_COLOR) {
            return this.lightOverlayColor;
        }
        if (options == ModOptions.LIGHT_OVERLAY_MAX_LIGHT) {
            return this.lightOverlayMaxLight;
        }
        if (options == ModOptions.LIGHT_OVERLAY_MIN_LIGHT) {
            return this.lightOverlayMinLight;
        }
        if (options == ModOptions.SIZE) {
            return this.minimapSize;
        }
        if (options == ModOptions.UI_SCALE) {
            return this.uiScale;
        }
        if (options == ModOptions.MINIMAP_FRAME_COLOR) {
            return this.minimapFrameColor;
        }
        if (options == ModOptions.COMPASS_SCALE) {
            return this.compassScale;
        }
        if (options == ModOptions.COMPASS_COLOR) {
            return this.compassColor;
        }
        return 1.0;
    }
    
    public boolean minimapDisabled() {
        return (ModSettings.serverSettings & 0x1) != 0x1;
    }
    
    public boolean minimapDisplayPlayersDisabled() {
        return (ModSettings.serverSettings & 0x400) != 0x400;
    }
    
    public boolean minimapDisplayMobsDisabled() {
        return (ModSettings.serverSettings & 0x800) != 0x800;
    }
    
    public boolean minimapDisplayItemsDisabled() {
        return (ModSettings.serverSettings & 0x1000) != 0x1000;
    }
    
    public boolean minimapDisplayOtherDisabled() {
        return (ModSettings.serverSettings & 0x2000) != 0x2000;
    }
    
    public boolean caveMapsDisabled() {
        return (ModSettings.serverSettings & 0x4000) != 0x4000;
    }
    
    public boolean showOtherTeamDisabled() {
        return (ModSettings.serverSettings & 0x8000) != 0x8000;
    }
    
    public boolean showWaypointsDisabled() {
        return (ModSettings.serverSettings & 0x10000) != 0x10000;
    }
    
    public boolean deathpointsDisabled() {
        return (ModSettings.serverSettings & 0x200000) == 0x0;
    }
    
    private boolean minimapDisplayTamedMobsDisabled() {
        return (ModSettings.serverSettings & 0x1000000) == 0x0;
    }
    
    public void resetServerSettings() {
        ModSettings.serverSettings = ModSettings.defaultSettings;
    }
    
    public static void setServerSettings() {
    }
    
    public static boolean canEditIngameSettings() {
        final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
        return minimapSession != null && minimapSession.getWaypointsManager().getAutoContainerID() != null;
    }
    
    static {
        ENCHANT_COLORS = new String[] { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "a", "b", "c", "d", "e", "f" };
        ENCHANT_COLOR_NAMES = new String[] { "gui.xaero_black", "gui.xaero_dark_blue", "gui.xaero_dark_green", "gui.xaero_dark_aqua", "gui.xaero_dark_red", "gui.xaero_dark_purple", "gui.xaero_gold", "gui.xaero_gray", "gui.xaero_dark_gray", "gui.xaero_blue", "gui.xaero_green", "gui.xaero_aqua", "gui.xaero_red", "gui.xaero_purple", "gui.xaero_yellow", "gui.xaero_white" };
        COLORS = new int[] { -16777216, -16777046, -16733696, -16733526, -5636096, -5635926, -22016, -5592406, -11184811, -11184641, -11141291, -11141121, -65536, -43521, -171, -1 };
        ModSettings.keyBindZoom = new KeyBinding("gui.xaero_zoom_in", 0, "Xaero's Minimap");
        ModSettings.keyBindZoom1 = new KeyBinding("gui.xaero_zoom_out", 0, "Xaero's Minimap");
        ModSettings.newWaypoint = new KeyBinding("gui.xaero_new_waypoint", 48, "Xaero's Minimap");
        ModSettings.keyWaypoints = new KeyBinding("gui.xaero_waypoints_key", 22, "Xaero's Minimap");
        ModSettings.keyLargeMap = new KeyBinding("gui.xaero_enlarge_map", 44, "Xaero's Minimap");
        ModSettings.keyToggleMap = new KeyBinding("gui.xaero_toggle_map", 0, "Xaero's Minimap");
        ModSettings.keyToggleWaypoints = new KeyBinding("gui.xaero_toggle_waypoints", 0, "Xaero's Minimap");
        ModSettings.keyToggleMapWaypoints = new KeyBinding("gui.xaero_toggle_map_waypoints", 0, "Xaero's Minimap");
        ModSettings.keyToggleSlimes = new KeyBinding("gui.xaero_toggle_slime", 0, "Xaero's Minimap");
        ModSettings.keyToggleGrid = new KeyBinding("gui.xaero_toggle_grid", 0, "Xaero's Minimap");
        ModSettings.keyInstantWaypoint = new KeyBinding("gui.xaero_instant_waypoint", 78, "Xaero's Minimap");
        ModSettings.keySwitchSet = new KeyBinding("gui.xaero_switch_waypoint_set", 0, "Xaero's Minimap");
        ModSettings.keyAllSets = new KeyBinding("gui.xaero_display_all_sets", 0, "Xaero's Minimap");
        ModSettings.keyLightOverlay = new KeyBinding("gui.xaero_toggle_light_overlay", 0, "Xaero's Minimap");
        ModSettings.minimapItemId = null;
        ModSettings.minimapItem = null;
        ModSettings.serverSlimeSeeds = new HashMap<String, Long>();
        distanceTypes = new String[] { "gui.xaero_off", "gui.xaero_looking_at", "gui.xaero_all" };
        blockColourTypes = new String[] { "gui.xaero_accurate", "gui.xaero_vanilla" };
        ModSettings.settingsButton = false;
        ModSettings.updateNotification = true;
        ENTITY_ICONS_OPTIONS = new String[] { "gui.xaero_icons_off", "gui.xaero_icons_list", "gui.xaero_icons_always", "-" };
        SLOPES_MODES = new String[] { "gui.xaero_off", "gui.xaero_slopes_legacy", "gui.xaero_slopes_default_3d", "gui.xaero_slopes_default_2d" };
        ENTITY_NAMES_OPTIONS = new String[] { "gui.xaero_names_off", "gui.xaero_names_list", "gui.xaero_names_always", "-" };
        SHOW_LIGHT_LEVEL_NAMES = new String[] { "gui.xaero_off", "gui.xaero_light_block", "gui.xaero_light_sky", "gui.xaero_light_both" };
        MINIMAP_SHAPES = new String[] { "gui.xaero_minimap_shape_square", "gui.xaero_minimap_shape_circle" };
        DOTS_STYLES = new String[] { "gui.xaero_dots_style_default", "gui.xaero_dots_style_legacy" };
        PUSHBOX_OPTIONS = new String[] { "gui.xaero_off", "gui.xaero_pushbox_normal", "gui.xaero_pushbox_screen_height" };
        FRAME_OPTIONS = new String[] { "gui.xaero_minimap_frame_default", "gui.xaero_minimap_frame_colored_thick", "gui.xaero_minimap_frame_colored_thin", "gui.xaero_off" };
        COMPASS_OPTIONS = new String[] { "gui.xaero_off", "gui.xaero_minimap_compass_inside_frame", "gui.xaero_minimap_compass_on_frame" };
        ModSettings.OLD_MINIMAP_SIZES = new int[] { 57, 85, 113, 169 };
    }
}
