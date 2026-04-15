// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints;

import xaero.common.minimap.mcworld.MinimapClientWorldData;
import xaero.common.minimap.mcworld.MinimapClientWorldDataHelper;
import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.settings.ModSettings;
import java.io.IOException;
import xaero.common.misc.OptimizedMath;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import net.minecraft.world.DimensionType;
import net.minecraft.util.math.BlockPos;
import java.util.Hashtable;
import java.util.List;
import java.util.HashMap;
import net.minecraft.client.Minecraft;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;

public class WaypointsManager
{
    private IXaeroMinimap modMain;
    private XaeroMinimapSession minimapSession;
    private Minecraft mc;
    private HashMap<String, WaypointWorldContainer> waypointMap;
    private WaypointSet waypoints;
    private List<Waypoint> serverWaypoints;
    public static final Hashtable<String, Hashtable<Integer, Waypoint>> customWaypoints;
    private String mainContainerID;
    private String containerID;
    private String containerIDIgnoreCaseCache;
    private String customContainerID;
    private String worldID;
    private String customWorldID;
    private BlockPos currentSpawn;
    public long setChanged;
    public static final String TELEPORT_ANYWAY_COMMAND = "/xaero_tp_anyway";
    private Waypoint teleportAnywayWP;
    private WaypointWorld teleportAnywayWorld;
    
    public WaypointsManager(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession) {
        this.waypointMap = new HashMap<String, WaypointWorldContainer>();
        this.waypoints = null;
        this.serverWaypoints = null;
        this.containerID = null;
        this.customContainerID = null;
        this.worldID = null;
        this.customWorldID = null;
        this.modMain = modMain;
        this.minimapSession = minimapSession;
        this.mc = Minecraft.func_71410_x();
    }
    
    public void onLoad() {
        this.mainContainerID = this.getMainContainer();
    }
    
    public double getDimensionDivision(final String worldContainerID) {
        if (worldContainerID == null || Minecraft.func_71410_x().field_71441_e == null) {
            return 1.0;
        }
        final String dimPart = worldContainerID.substring(worldContainerID.lastIndexOf(47) + 1);
        final Integer dimKey = this.getDimensionForDirectoryName(dimPart);
        if (dimKey != null && (dimKey == -1 || dimKey == 0 || dimKey == 1)) {
            final double currentDimDiv = (Minecraft.func_71410_x().field_71441_e.field_73011_w.func_186058_p() == DimensionType.NETHER) ? 8.0 : 1.0;
            final double selectedDimDiv = (dimKey == -1) ? 8.0 : 1.0;
            return currentDimDiv / selectedDimDiv;
        }
        return 1.0;
    }
    
    public String getDimensionDirectoryName(final int dim) {
        return "dim%" + dim;
    }
    
    public DimensionType findDimensionType(final String validatedName) {
        final DimensionType[] values;
        final DimensionType[] allDimensionTypes = values = DimensionType.values();
        for (final DimensionType dt : values) {
            if (validatedName.equals(dt.func_186065_b().replaceAll("[^a-zA-Z0-9_]+", ""))) {
                return dt;
            }
        }
        return null;
    }
    
    public Integer getDimensionForDirectoryName(final String dirName) {
        final String dimIdPart = dirName.substring(4);
        if (!dimIdPart.matches("-{0,1}[0-9]+")) {
            return null;
        }
        int dimId;
        try {
            dimId = Integer.parseInt(dimIdPart);
        }
        catch (final NumberFormatException nfe) {
            return null;
        }
        return dimId;
    }
    
    private String getMainContainer() {
        String potentialContainerID;
        if (this.mc.func_71401_C() != null) {
            potentialContainerID = this.mc.func_71401_C().func_71270_I().replace("_", "%us%").replace("/", "%fs%").replace("\\", "%bs%");
        }
        else if (this.mc.func_147104_D() != null) {
            String serverIP = this.modMain.getSettings().differentiateByServerAddress ? this.mc.func_147104_D().field_78845_b : "Any Address";
            if (serverIP.contains(":")) {
                serverIP = serverIP.substring(0, serverIP.indexOf(":"));
            }
            while (serverIP.endsWith(".")) {
                serverIP = serverIP.substring(0, serverIP.length() - 1);
            }
            potentialContainerID = "Multiplayer_" + serverIP.replace(":", "§").replace("_", "%us%").replace("/", "%fs%").replace("\\", "%bs%");
        }
        else if (this.mc.func_181540_al() && this.modMain.getEvents().latestRealm != null) {
            potentialContainerID = "Realms_" + this.modMain.getEvents().latestRealm.ownerUUID + "." + this.modMain.getEvents().latestRealm.id;
        }
        else {
            potentialContainerID = "Unknown";
        }
        potentialContainerID = this.ignoreContainerCase(potentialContainerID, null);
        return potentialContainerID;
    }
    
    public String ignoreContainerCase(final String potentialContainerID, final String current) {
        if (potentialContainerID.equalsIgnoreCase(current)) {
            return current;
        }
        final Set<Map.Entry<String, WaypointWorldContainer>> entries = this.waypointMap.entrySet();
        for (final Map.Entry<String, WaypointWorldContainer> e : entries) {
            final String containerSearch = e.getValue().getEqualIgnoreCaseSub(potentialContainerID);
            if (containerSearch != null) {
                return containerSearch;
            }
        }
        return potentialContainerID;
    }
    
    public String getNewAutoWorldID(final int dimId, final boolean useWorldmap) {
        if (this.mc.func_71401_C() != null) {
            return "waypoints";
        }
        final WaypointWorldRootContainer rootContainer = (WaypointWorldRootContainer)this.getWorldContainer(this.mainContainerID);
        final Object autoIdBase = this.getAutoIdBase(rootContainer);
        final String worldmapMultiworldId = useWorldmap ? this.modMain.getSupportMods().worldmapSupport.getMultiworldId((World)this.mc.field_71441_e, dimId) : null;
        if (autoIdBase != null && (!useWorldmap || worldmapMultiworldId != null)) {
            String actualMultiworldId;
            if (autoIdBase instanceof BlockPos) {
                final BlockPos pos = (BlockPos)autoIdBase;
                actualMultiworldId = "mw" + (pos.func_177958_n() >> 6) + "," + (pos.func_177956_o() >> 6) + "," + (pos.func_177952_p() >> 6);
                if (!rootContainer.isUsingMultiworldDetection()) {
                    final String defaultMultiworldId = rootContainer.getDefaultMultiworldId();
                    if (defaultMultiworldId == null) {
                        rootContainer.setDefaultMultiworldId(actualMultiworldId);
                        rootContainer.saveConfig();
                    }
                    else {
                        actualMultiworldId = defaultMultiworldId;
                    }
                }
            }
            else {
                actualMultiworldId = "mw$" + autoIdBase;
            }
            if (useWorldmap && !worldmapMultiworldId.equals("minimap")) {
                actualMultiworldId = worldmapMultiworldId;
            }
            return actualMultiworldId;
        }
        return null;
    }
    
    public String getCurrentContainerAndWorldID() {
        return this.getCurrentContainerAndWorldID(this.containerID, this.worldID);
    }
    
    public String getCurrentContainerID() {
        return this.getCurrentContainerID(this.containerID);
    }
    
    public String getCurrentWorldID() {
        return this.getCurrentWorldID(this.worldID);
    }
    
    public WaypointWorld getCurrentWorld() {
        return this.getCurrentWorld(this.containerID, this.worldID);
    }
    
    public String getCurrentOriginContainerID() {
        return this.getCurrentOriginContainerID(this.containerID);
    }
    
    public String getCurrentContainerAndWorldID(final String autoContainer, final String autoWorldID) {
        return this.getCurrentContainerID(autoContainer) + "_" + this.getCurrentWorldID(autoWorldID);
    }
    
    public String getCurrentContainerID(final String autoContainer) {
        if (this.customContainerID == null) {
            return autoContainer;
        }
        return this.customContainerID;
    }
    
    public String getCurrentWorldID(final String autoWorldID) {
        if (this.customWorldID == null) {
            return autoWorldID;
        }
        return this.customWorldID;
    }
    
    public WaypointWorld getCurrentWorld(final String autoContainer, final String autoWorldID) {
        return this.getWorld(this.getCurrentContainerID(autoContainer), this.getCurrentWorldID(autoWorldID));
    }
    
    public String getCurrentOriginContainerID(final String autoContainer) {
        if (this.getCurrentContainerID(autoContainer) == null) {
            return null;
        }
        return this.getCurrentContainerID(autoContainer).split("/")[0];
    }
    
    public WaypointWorld getAutoWorld() {
        return this.getWorld(this.getAutoContainerID(), this.getAutoWorldID());
    }
    
    public String getAutoRootContainerID() {
        return this.mainContainerID;
    }
    
    public String getAutoContainerID() {
        return this.containerID;
    }
    
    public String getAutoWorldID() {
        return this.worldID;
    }
    
    public WaypointWorld getWorld(final String container, final String world) {
        return this.addWorld(container, world);
    }
    
    public WaypointWorld addWorld(final String container, final String world) {
        if (container == null) {
            return null;
        }
        final WaypointWorldContainer wc = this.addWorldContainer(container);
        return wc.addWorld(world);
    }
    
    public WaypointWorldContainer getWorldContainer(final String id) {
        return this.addWorldContainer(id);
    }
    
    public WaypointWorldContainer addWorldContainer(final String id) {
        WaypointWorldContainer container = null;
        final String[] subs = id.split("/");
        for (int i = 0; i < subs.length; ++i) {
            if (i == 0) {
                container = this.waypointMap.get(subs[i]);
                if (container == null) {
                    this.waypointMap.put(subs[i], container = new WaypointWorldRootContainer(this.modMain, this.minimapSession, subs[i]));
                    final WaypointWorldRootContainer rootContainer = (WaypointWorldRootContainer)container;
                    if (!rootContainer.configLoaded) {
                        rootContainer.loadConfig();
                    }
                }
            }
            else {
                container = container.addSubContainer(subs[i]);
            }
        }
        return container;
    }
    
    public WaypointWorldContainer getWorldContainerNullable(final String id) {
        WaypointWorldContainer container = null;
        final String[] subs = id.split("/");
        for (int i = 0; i < subs.length; ++i) {
            if (i == 0) {
                container = this.waypointMap.get(subs[i]);
            }
            else {
                container = container.subContainers.get(subs[i]);
            }
            if (container == null) {
                return null;
            }
        }
        return container;
    }
    
    public void removeContainer(final String id) {
        WaypointWorldContainer container = null;
        final String[] subs = id.split("/");
        for (int i = 0; i < subs.length; ++i) {
            if (i == 0) {
                container = this.waypointMap.get(subs[i]);
                if (container == null) {
                    return;
                }
                if (i == subs.length - 1) {
                    this.waypointMap.remove(subs[i]);
                    return;
                }
            }
            else {
                if (!container.containsSub(subs[i])) {
                    return;
                }
                if (i == subs.length - 1) {
                    container.deleteSubContainer(subs[i]);
                    return;
                }
                container = container.addSubContainer(subs[i]);
            }
        }
    }
    
    public boolean containerExists(final String id) {
        WaypointWorldContainer container = null;
        final String[] subs = id.split("/");
        for (int i = 0; i < subs.length; ++i) {
            if (i == 0) {
                container = this.waypointMap.get(subs[i]);
                if (container == null) {
                    return false;
                }
                if (i == subs.length - 1) {
                    return true;
                }
            }
            else {
                if (!container.containsSub(subs[i])) {
                    return false;
                }
                if (i == subs.length - 1) {
                    return true;
                }
                container = container.addSubContainer(subs[i]);
            }
        }
        return false;
    }
    
    public void updateWorldIds() {
        final String oldContainerID = this.containerID;
        final String oldWorldID = this.worldID;
        this.containerID = this.getPotentialContainerID();
        this.containerIDIgnoreCaseCache = this.containerID;
        final String potentialWorldID = this.getNewAutoWorldID(this.mc.field_71441_e.field_73011_w.getDimension(), this.modMain.getSupportMods().worldmap());
        if (potentialWorldID == null) {
            this.containerID = oldContainerID;
            this.worldID = oldWorldID;
        }
        else {
            this.worldID = potentialWorldID;
            if (this.containerID != null && !this.containerID.equals(oldContainerID)) {
                if (oldWorldID != null && oldWorldID.startsWith("plugin")) {
                    final WaypointWorldContainer oldContainer = this.getWorldContainer(oldContainerID);
                    final ArrayList<WaypointWorld> worlds = new ArrayList<WaypointWorld>(oldContainer.worlds.values());
                    for (int i = 0; i < worlds.size(); ++i) {
                        worlds.get(i).getServerWaypoints().clear();
                    }
                }
                final WaypointWorldContainer rootContainer = this.getWorldContainer(this.mainContainerID);
                rootContainer.renameOldContainer(this.containerID);
            }
        }
    }
    
    private String getPotentialContainerID() {
        return this.ignoreContainerCase(this.mainContainerID + "/" + this.getDimensionDirectoryName(this.mc.field_71441_e.field_73011_w.getDimension()), this.containerIDIgnoreCaseCache);
    }
    
    public void updateWaypoints() {
        if (this.containerID != null && this.worldID != null) {
            this.addWorld(this.containerID, this.worldID);
            final WaypointWorld world = this.getCurrentWorld();
            this.waypoints = world.getCurrentSet();
            if (!world.getServerWaypoints().isEmpty()) {
                this.serverWaypoints = new ArrayList<Waypoint>(world.getServerWaypoints().values());
            }
            else {
                this.serverWaypoints = null;
            }
        }
    }
    
    public void createDeathpoint(final EntityPlayer p) {
        this.updateWorldIds();
        this.setCustomContainerID(null);
        this.setCustomWorldID(null);
        final WaypointWorld autoWorld = this.getAutoWorld();
        boolean shouldAddToAuto = autoWorld != null;
        if (this.modMain.getSupportMods().worldmap()) {
            final String realCurrentDimContainerKey = this.getPotentialContainerID();
            final boolean containerIsSynced = realCurrentDimContainerKey.equals(this.containerID);
            final List<String> allPotentialMWIds = this.modMain.getSupportMods().worldmapSupport.getPotentialMultiworldIds(p.field_70170_p, p.field_70170_p.field_73011_w.getDimension());
            if (allPotentialMWIds != null) {
                for (final String mwId : allPotentialMWIds) {
                    final WaypointWorld potentialWorld = this.getWorld(realCurrentDimContainerKey, mwId);
                    if (potentialWorld != autoWorld || !containerIsSynced) {
                        this.createDeathpoint(p, potentialWorld, false);
                    }
                }
            }
            shouldAddToAuto = (shouldAddToAuto && containerIsSynced);
        }
        if (shouldAddToAuto) {
            this.createDeathpoint(p, autoWorld, false);
        }
    }
    
    private void createDeathpoint(final EntityPlayer p, final WaypointWorld wpw, final boolean temp) {
        boolean disabled = false;
        final WaypointSet waypoints = wpw.getCurrentSet();
        if (waypoints == null) {
            return;
        }
        final List<Waypoint> list = waypoints.getList();
        int i = 0;
        while (i < list.size()) {
            final Waypoint w = list.get(i);
            if (w.getType() == 1) {
                disabled = w.isDisabled();
                if (!this.modMain.getSettings().getDeathpoints() || !this.modMain.getSettings().getOldDeathpoints()) {
                    list.remove(w);
                    break;
                }
                w.setType(0);
                w.setName("gui.xaero_deathpoint_old");
                break;
            }
            else {
                ++i;
            }
        }
        final double dimDiv = this.getDimensionDivision(wpw.getContainer().getKey());
        if (this.modMain.getSettings().getDeathpoints()) {
            final Waypoint deathpoint = new Waypoint(OptimizedMath.myFloor(OptimizedMath.myFloor(p.field_70165_t) * dimDiv), OptimizedMath.myFloor(p.field_70163_u), OptimizedMath.myFloor(OptimizedMath.myFloor(p.field_70161_v) * dimDiv), "gui.xaero_deathpoint", "D", 0, 1);
            deathpoint.setDisabled(disabled);
            deathpoint.setTemporary(temp);
            list.add(0, deathpoint);
        }
        try {
            this.modMain.getSettings().saveWaypoints(wpw);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public void createTemporaryWaypoints(final WaypointWorld waypointWorld, final int x, final int y, final int z) {
        this.createTemporaryWaypoints(waypointWorld, x, y, z, true);
    }
    
    public void createTemporaryWaypoints(final WaypointWorld waypointWorld, int x, final int y, int z, final boolean yIncluded) {
        if (this.modMain.getSettings().waypointsGUI(this) && waypointWorld != null) {
            final double dimDiv = this.getDimensionDivision(this.getCurrentContainerID());
            x = OptimizedMath.myFloor(x * dimDiv);
            z = OptimizedMath.myFloor(z * dimDiv);
            final Waypoint instant = new Waypoint(x, y, z, "Waypoint", "X", (int)(Math.random() * ModSettings.ENCHANT_COLORS.length), 0, true, yIncluded);
            if (!this.modMain.getSettings().waypointsBottom) {
                waypointWorld.getCurrentSet().getList().add(0, instant);
            }
            else {
                waypointWorld.getCurrentSet().getList().add(instant);
            }
        }
    }
    
    public boolean canTeleport(final boolean displayingTeleportableWorld, final WaypointWorld displayedWorld) {
        return (this.modMain.getSettings().allowWrongWorldTeleportation || displayingTeleportableWorld) && displayedWorld.getContainer().getRootContainer().isTeleportationEnabled();
    }
    
    public void teleportAnyway() {
        if (this.teleportAnywayWP != null) {
            final GuiScreen dummyScreen = new GuiScreen() {};
            final Minecraft minecraft = Minecraft.func_71410_x();
            final ScaledResolution scaledresolution = new ScaledResolution(minecraft);
            final int i = scaledresolution.func_78326_a();
            final int j = scaledresolution.func_78328_b();
            dummyScreen.func_146280_a(minecraft, i, j);
            this.teleportToWaypoint(this.teleportAnywayWP, this.teleportAnywayWorld, dummyScreen, false);
        }
    }
    
    public void teleportToWaypoint(final Waypoint selected, final WaypointWorld displayedWorld, final GuiScreen screen) {
        this.teleportToWaypoint(selected, displayedWorld, screen, true);
    }
    
    public void teleportToWaypoint(final Waypoint selected, final WaypointWorld displayedWorld, final GuiScreen screen, final boolean respectHiddenCoords) {
        final boolean displayingTeleportableWorld = this.isWorldTeleportable(displayedWorld);
        if (selected != null && this.canTeleport(displayingTeleportableWorld, displayedWorld)) {
            if (!selected.isYIncluded()) {
                final TextComponentString messageComponent = new TextComponentString("§c" + I18n.func_135052_a("gui.xaero_teleport_y_unknown", new Object[0]));
                this.mc.field_71456_v.func_146158_b().func_146227_a((ITextComponent)messageComponent);
                return;
            }
            if (respectHiddenCoords && this.modMain.getSettings().hideWaypointCoordinates && this.mc.field_71474_y.field_74343_n != EntityPlayer.EnumChatVisibility.HIDDEN) {
                this.mc.field_71456_v.func_146158_b().func_146227_a((ITextComponent)new TextComponentString("§b" + I18n.func_135052_a("gui.xaero_teleport_coordinates_hidden", new Object[0])));
                final TextComponentString clickableQuestion = new TextComponentString("§e[" + I18n.func_135052_a("gui.xaero_teleport_anyway", new Object[0]) + "]");
                clickableQuestion.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/xaero_tp_anyway")).func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (ITextComponent)new TextComponentString("§c" + I18n.func_135052_a("gui.xaero_teleport_shows_coordinates", new Object[0]))));
                this.teleportAnywayWP = selected;
                this.teleportAnywayWorld = displayedWorld;
                this.mc.field_71456_v.func_146158_b().func_146227_a((ITextComponent)clickableQuestion);
            }
            else {
                int x = selected.getX();
                int z = selected.getZ();
                final double dimDiv = this.getDimensionDivision(displayedWorld.getContainer().getKey());
                if (dimDiv != 1.0) {
                    x = (int)Math.floor(x / dimDiv);
                    z = (int)Math.floor(z / dimDiv);
                }
                final WaypointWorldRootContainer rootContainer = displayedWorld.getContainer().getRootContainer();
                final String tpCommandPrefix = (rootContainer.isUsingDefaultTeleportCommand() || rootContainer.getTeleportCommand() == null) ? this.modMain.getSettings().waypointTPCommand : rootContainer.getTeleportCommand();
                if (!selected.isRotation()) {
                    screen.func_175281_b(tpCommandPrefix + " " + x + " " + selected.getY() + " " + z, false);
                }
                else {
                    screen.func_175281_b(tpCommandPrefix + " " + x + " " + selected.getY() + " " + z + " " + selected.getYaw() + " ~", false);
                }
            }
            this.mc.func_147108_a((GuiScreen)null);
        }
    }
    
    public boolean isWorldTeleportable(final WaypointWorld displayedWorld) {
        return displayedWorld.getContainer().getRootContainer().getKey().equals(this.getAutoRootContainerID()) && displayedWorld == this.getAutoWorld();
    }
    
    public WaypointSet getWaypoints() {
        return this.waypoints;
    }
    
    public void setWaypoints(final WaypointSet waypoints) {
        this.waypoints = waypoints;
    }
    
    public List<Waypoint> getServerWaypoints() {
        return this.serverWaypoints;
    }
    
    public HashMap<String, WaypointWorldContainer> getWaypointMap() {
        return this.waypointMap;
    }
    
    public void setCurrentSpawn(final BlockPos currentSpawn) {
        this.currentSpawn = currentSpawn;
    }
    
    public String getCustomContainerID() {
        return this.customContainerID;
    }
    
    public void setCustomContainerID(final String customContainerID) {
        this.customContainerID = customContainerID;
    }
    
    public String getCustomWorldID() {
        return this.customWorldID;
    }
    
    public void setCustomWorldID(final String customWorldID) {
        this.customWorldID = customWorldID;
    }
    
    public static Hashtable<Integer, Waypoint> getCustomWaypoints(final String modName) {
        Hashtable<Integer, Waypoint> wps = WaypointsManager.customWaypoints.get(modName);
        if (wps == null) {
            WaypointsManager.customWaypoints.put(modName, wps = new Hashtable<Integer, Waypoint>());
        }
        return wps;
    }
    
    public boolean isMultiplayer(final String containerId) {
        return containerId.startsWith("Multiplayer_") || containerId.startsWith("Realms_");
    }
    
    private boolean hasServerLevelId(final WaypointWorldRootContainer rootContainer) {
        final MinimapClientWorldData worldData = MinimapClientWorldDataHelper.getCurrentWorldData();
        return worldData.serverLevelId != null && !rootContainer.isIgnoreServerLevelId();
    }
    
    private Object getAutoIdBase(final WaypointWorldRootContainer rootContainer) {
        final MinimapClientWorldData worldData = MinimapClientWorldDataHelper.getCurrentWorldData();
        return this.hasServerLevelId(rootContainer) ? worldData.serverLevelId : this.currentSpawn;
    }
    
    public void onServerLevelId(final int id) {
        final MinimapClientWorldData worldData = MinimapClientWorldDataHelper.getCurrentWorldData();
        worldData.serverLevelId = id;
        System.out.println("Minimap updated server level id: " + id + " for world " + Minecraft.func_71410_x().field_71441_e.field_73011_w.getDimension());
    }
    
    @Deprecated
    public boolean divideBy8(final String key) {
        return false;
    }
    
    static {
        customWaypoints = new Hashtable<String, Hashtable<Integer, Waypoint>>();
    }
}
