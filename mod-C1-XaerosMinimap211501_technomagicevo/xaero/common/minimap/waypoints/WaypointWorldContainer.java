// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints;

import xaero.common.file.SimpleBackup;
import java.util.Set;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.world.DimensionType;
import net.minecraftforge.common.DimensionManager;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import java.util.Iterator;
import java.util.HashMap;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;

public class WaypointWorldContainer
{
    private IXaeroMinimap modMain;
    private XaeroMinimapSession minimapSession;
    protected String key;
    public HashMap<String, WaypointWorldContainer> subContainers;
    public HashMap<String, WaypointWorld> worlds;
    private HashMap<String, String> multiworldNames;
    
    public WaypointWorldContainer(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession, final String key) {
        this.modMain = modMain;
        this.minimapSession = minimapSession;
        this.key = key;
        this.worlds = new HashMap<String, WaypointWorld>();
        this.subContainers = new HashMap<String, WaypointWorldContainer>();
        this.multiworldNames = new HashMap<String, String>();
    }
    
    public void setKey(final String key) {
        this.key = key;
        for (final WaypointWorldContainer s : this.subContainers.values()) {
            final String[] subKeySplit = s.getKey().split("/");
            s.setKey(key + "/" + subKeySplit[subKeySplit.length - 1]);
        }
    }
    
    public WaypointWorldContainer addSubContainer(final String subID) {
        WaypointWorldContainer c = this.subContainers.get(subID);
        if (c == null) {
            this.subContainers.put(subID, c = new WaypointWorldContainer(this.modMain, this.minimapSession, this.key + "/" + subID));
        }
        return c;
    }
    
    public boolean containsSub(final String subId) {
        return this.subContainers.containsKey(subId);
    }
    
    public void deleteSubContainer(final String subId) {
        this.subContainers.remove(subId);
    }
    
    public boolean isEmpty() {
        return this.subContainers.isEmpty() && this.worlds.isEmpty();
    }
    
    public WaypointWorld addWorld(final String multiworldId) {
        WaypointWorld world = this.worlds.get(multiworldId);
        if (world == null) {
            final WaypointWorld defaultWorld = this.worlds.get("waypoints");
            if (defaultWorld == null) {
                world = new WaypointWorld(this, multiworldId);
                this.worlds.put(multiworldId, world);
            }
            else {
                this.worlds.put(multiworldId, defaultWorld);
                try {
                    final File defaultFile = this.modMain.getSettings().getWaypointsFile(defaultWorld);
                    defaultWorld.setId(multiworldId);
                    final File fixedFile = this.modMain.getSettings().getWaypointsFile(defaultWorld);
                    Files.move(defaultFile.toPath(), fixedFile.toPath(), new CopyOption[0]);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
                this.worlds.remove("waypoints");
                world = defaultWorld;
            }
        }
        return world;
    }
    
    public void addName(final String id, final String name) {
        final String current = this.multiworldNames.get(id);
        if (current != null && !current.equals(name)) {
            this.worlds.get(id).requestRemovalOnSave(current);
        }
        this.multiworldNames.put(id, name);
    }
    
    public String getName(final String id) {
        if (id.equals("waypoints")) {
            return null;
        }
        String name = this.multiworldNames.get(id);
        if (name == null) {
            int numericName = this.multiworldNames.size() + 1;
            do {
                name = "" + numericName++;
            } while (this.multiworldNames.containsValue(name));
            this.addName(id, name);
        }
        return name;
    }
    
    public void removeName(final String id) {
        this.multiworldNames.remove(id);
    }
    
    public String getSubId() {
        return this.key.contains("/") ? this.key.substring(this.key.lastIndexOf("/") + 1) : "";
    }
    
    public String getSubName() {
        String subName = this.getSubId();
        if (subName.startsWith("dim%")) {
            try {
                final int dimId = Integer.parseInt(subName.substring(4));
                subName = "Dim. " + dimId;
                if (this.getRootContainer().getKey().equals(this.minimapSession.getWaypointsManager().getAutoRootContainerID())) {
                    DimensionType dimType;
                    try {
                        dimType = DimensionManager.getProviderType(dimId);
                    }
                    catch (final IllegalArgumentException iae) {
                        dimType = null;
                    }
                    if (dimType != null) {
                        subName = dimType.func_186065_b();
                    }
                }
            }
            catch (final NumberFormatException nfe) {
                subName = subName.substring(4);
                System.out.println("Non-integer dimension id: " + subName);
            }
        }
        return subName;
    }
    
    public String getFullName(final String id, final String containerName) {
        String name = this.getName(id);
        final String subID = this.getSubId();
        if (subID.startsWith("dim%")) {
            try {
                final int dimId = Integer.parseInt(subID.substring(4));
                if (this.modMain.getSupportMods().worldmap() && this.getRootContainer().getKey().equals(this.minimapSession.getWaypointsManager().getAutoRootContainerID())) {
                    final String worldMapMWName = this.modMain.getSupportMods().worldmapSupport.getMultiworldName(dimId, id);
                    if (worldMapMWName != null && !worldMapMWName.equals(id)) {
                        name = worldMapMWName;
                    }
                }
            }
            catch (final NumberFormatException nfe) {
                System.out.println("Non-integer dimension id: " + subID.substring(4));
            }
        }
        if (name == null || (this.worlds.size() < 2 && !containerName.isEmpty())) {
            return containerName;
        }
        return (containerName.length() > 0) ? (name + " - " + containerName) : name;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public WaypointWorld getFirstWorld() {
        if (!this.worlds.isEmpty()) {
            return this.worlds.values().toArray(new WaypointWorld[0])[0];
        }
        final WaypointWorldContainer[] subs = this.subContainers.values().toArray(new WaypointWorldContainer[0]);
        for (int i = 0; i < subs.length; ++i) {
            final WaypointWorld subFirst = subs[i].getFirstWorld();
            if (subFirst != null) {
                return subFirst;
            }
        }
        return null;
    }
    
    public WaypointWorld getFirstWorldConnectedTo(final WaypointWorld refWorld) {
        if (!this.worlds.isEmpty()) {
            final WaypointWorldRootContainer rootContainer = this.getRootContainer();
            for (final WaypointWorld world : this.worlds.values()) {
                if (rootContainer.getSubWorldConnections().isConnected(refWorld, world)) {
                    return world;
                }
            }
        }
        final WaypointWorldContainer[] subs = this.subContainers.values().toArray(new WaypointWorldContainer[0]);
        for (int i = 0; i < subs.length; ++i) {
            final WaypointWorld subFirst = subs[i].getFirstWorldConnectedTo(refWorld);
            if (subFirst != null) {
                return subFirst;
            }
        }
        return null;
    }
    
    @Override
    public String toString() {
        return this.key + " sc:" + this.subContainers.size() + " w:" + this.worlds.size();
    }
    
    public ArrayList<WaypointWorld> getAllWorlds() {
        final ArrayList<WaypointWorld> allWorlds = new ArrayList<WaypointWorld>(this.worlds.values());
        final WaypointWorldContainer[] subs = this.subContainers.values().toArray(new WaypointWorldContainer[0]);
        for (int i = 0; i < subs.length; ++i) {
            allWorlds.addAll(subs[i].getAllWorlds());
        }
        return allWorlds;
    }
    
    public String getEqualIgnoreCaseSub(final String cId) {
        if (cId.equalsIgnoreCase(this.key)) {
            return this.key;
        }
        if (this.subContainers.isEmpty()) {
            return null;
        }
        if (!cId.toLowerCase().startsWith(this.key.toLowerCase() + "/")) {
            return null;
        }
        final Set<Map.Entry<String, WaypointWorldContainer>> entries = this.subContainers.entrySet();
        for (final Map.Entry<String, WaypointWorldContainer> entry : entries) {
            final String subSearch = entry.getValue().getEqualIgnoreCaseSub(cId);
            if (subSearch != null) {
                return subSearch;
            }
        }
        final String fixedCID = this.key + cId.substring(this.key.length());
        return fixedCID;
    }
    
    public WaypointWorldRootContainer getRootContainer() {
        if (!this.key.contains("/")) {
            return (WaypointWorldRootContainer)this;
        }
        return (WaypointWorldRootContainer)this.minimapSession.getWaypointsManager().getWorldContainer(this.key.substring(0, this.key.indexOf("/")));
    }
    
    public void renameOldContainer(final String containerID) {
        if (this.subContainers.isEmpty()) {
            return;
        }
        final String dimensionPart = containerID.split("/")[1];
        if (this.subContainers.containsKey(dimensionPart)) {
            return;
        }
        final Integer dimId = this.minimapSession.getWaypointsManager().getDimensionForDirectoryName(dimensionPart);
        if (dimId == null) {
            return;
        }
        DimensionType dt = null;
        try {
            dt = DimensionManager.getProviderType((int)dimId);
        }
        catch (final IllegalArgumentException ex) {}
        if (dt == null) {
            return;
        }
        final String currentCustomID = this.minimapSession.getWaypointsManager().getCustomContainerID();
        final WaypointWorldContainer currentCustomContainer = (currentCustomID == null) ? null : this.minimapSession.getWaypointsManager().getWorldContainer(currentCustomID);
        for (final Map.Entry<String, WaypointWorldContainer> subContainerEntry : this.subContainers.entrySet()) {
            final String subKey = subContainerEntry.getKey();
            if (subKey.equals(dt.func_186065_b().replaceAll("[^a-zA-Z0-9_]+", ""))) {
                final WaypointWorldContainer subContainer = subContainerEntry.getValue();
                final boolean currentlySelected = currentCustomContainer == subContainer;
                this.subContainers.put(dimensionPart, subContainer);
                this.subContainers.remove(subKey);
                SimpleBackup.moveToBackup(subContainer.getDirectory().toPath());
                subContainer.setKey(this.key + "/" + dimensionPart);
                if (currentlySelected) {
                    this.minimapSession.getWaypointsManager().setCustomContainerID(subContainer.getKey());
                    this.minimapSession.getWaypointsManager().updateWaypoints();
                }
                try {
                    this.modMain.getSettings().saveWorlds(this.getAllWorlds());
                }
                catch (final IOException e) {
                    throw new RuntimeException("Failed to rename a dimension! Can't continue.", e);
                }
                final WaypointWorldRootContainer rootContainer = (WaypointWorldRootContainer)this;
                final WaypointWorldConnectionManager connections = rootContainer.getSubWorldConnections();
                connections.renameDimension(subKey, dimensionPart);
                rootContainer.saveConfig();
            }
        }
    }
    
    public File getDirectory() {
        return new File(this.modMain.getWaypointsFolder(), this.key);
    }
}
