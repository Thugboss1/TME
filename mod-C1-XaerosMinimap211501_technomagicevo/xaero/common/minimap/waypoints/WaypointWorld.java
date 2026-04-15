// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

public class WaypointWorld
{
    private String id;
    private HashMap<String, WaypointSet> sets;
    private HashMap<Integer, Waypoint> serverWaypoints;
    private HashMap<String, Boolean> serverWaypointsDisabled;
    private String current;
    private WaypointWorldContainer container;
    private List<String> toRemoveOnSave;
    
    public WaypointWorld(final WaypointWorldContainer container, final String id) {
        this.current = "gui.xaero_default";
        this.container = container;
        this.id = id;
        this.sets = new HashMap<String, WaypointSet>();
        this.serverWaypoints = new HashMap<Integer, Waypoint>();
        this.serverWaypointsDisabled = new HashMap<String, Boolean>();
        this.addSet("gui.xaero_default");
        this.toRemoveOnSave = new ArrayList<String>();
    }
    
    public WaypointSet getCurrentSet() {
        return this.sets.get(this.current);
    }
    
    public void addSet(final String s) {
        this.sets.put(s, new WaypointSet(s));
    }
    
    public void onSaveCleanup(final File worldFile) throws IOException {
        final Path folder = worldFile.toPath().getParent();
        for (int i = 0; i < this.toRemoveOnSave.size(); ++i) {
            final String s = this.toRemoveOnSave.get(i);
            final Path path = folder.resolve(this.id + "_" + s + ".txt");
            Files.deleteIfExists(path);
        }
    }
    
    public String getInternalWorldKey() {
        final String containerKey = this.container.getKey();
        final StringBuilder keyBuilder = new StringBuilder();
        if (containerKey.contains("/")) {
            keyBuilder.append(containerKey.substring(containerKey.indexOf(47) + 1));
            keyBuilder.append("/");
        }
        keyBuilder.append(this.id);
        return keyBuilder.toString();
    }
    
    public HashMap<String, Boolean> getServerWaypointsDisabled() {
        return this.serverWaypointsDisabled;
    }
    
    public HashMap<Integer, Waypoint> getServerWaypoints() {
        return this.serverWaypoints;
    }
    
    public HashMap<String, WaypointSet> getSets() {
        return this.sets;
    }
    
    public String getCurrent() {
        return this.current;
    }
    
    public void setCurrent(final String current) {
        this.current = current;
    }
    
    public String getId() {
        return this.id;
    }
    
    public String getFullId() {
        return this.container.getKey() + "_" + this.id;
    }
    
    public void setId(final String id) {
        this.id = id;
    }
    
    public WaypointWorldContainer getContainer() {
        return this.container;
    }
    
    public void setContainer(final WaypointWorldContainer container) {
        this.container = container;
    }
    
    public void requestRemovalOnSave(final String name) {
        this.toRemoveOnSave.add(name);
    }
    
    public boolean hasSomethingToRemoveOnSave() {
        return !this.toRemoveOnSave.isEmpty();
    }
}
