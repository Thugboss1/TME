// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints;

import java.util.Collection;
import java.util.Iterator;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;

public class WaypointWorldConnectionManager
{
    private Map<String, Set<String>> allConnections;
    
    public WaypointWorldConnectionManager() {
        this.allConnections = new HashMap<String, Set<String>>();
    }
    
    public void addConnection(final WaypointWorld world1, final WaypointWorld world2) {
        this.addConnection(world1.getInternalWorldKey(), world2.getInternalWorldKey());
    }
    
    void addConnection(final String worldKey1, final String worldKey2) {
        this.addOneWayConnection(worldKey1, worldKey2);
        this.addOneWayConnection(worldKey2, worldKey1);
    }
    
    private void addOneWayConnection(final String worldKey1, final String worldKey2) {
        Set<String> connections = this.allConnections.get(worldKey1);
        if (connections == null) {
            this.allConnections.put(worldKey1, connections = new HashSet<String>());
        }
        connections.add(worldKey2);
    }
    
    public void removeConnection(final WaypointWorld world1, final WaypointWorld world2) {
        this.removeConnection(world1.getInternalWorldKey(), world2.getInternalWorldKey());
    }
    
    private void removeConnection(final String worldKey1, final String worldKey2) {
        this.removeOneWayConnection(worldKey1, worldKey2);
        this.removeOneWayConnection(worldKey2, worldKey1);
    }
    
    private void removeOneWayConnection(final String worldKey1, final String worldKey2) {
        final Set<String> connections = this.allConnections.get(worldKey1);
        if (connections == null) {
            return;
        }
        connections.remove(worldKey2);
    }
    
    public boolean isConnected(final WaypointWorld world1, final WaypointWorld world2) {
        if (world1 == world2) {
            return true;
        }
        if (world1 == null || world2 == null) {
            return false;
        }
        final Set<String> connections = this.allConnections.get(world1.getInternalWorldKey());
        return connections != null && connections.contains(world2.getInternalWorldKey());
    }
    
    public boolean isEmpty() {
        return this.allConnections.isEmpty();
    }
    
    public void save(final PrintWriter writer) {
        if (!this.allConnections.isEmpty()) {
            final Set<String> redundantConnections = new HashSet<String>();
            for (final Map.Entry<String, Set<String>> entry : this.allConnections.entrySet()) {
                final String worldKey = entry.getKey();
                final Set<String> connections = entry.getValue();
                for (final String c : connections) {
                    final String fullConnection = worldKey + ":" + c;
                    if (redundantConnections.contains(fullConnection)) {
                        continue;
                    }
                    writer.println("connection:" + fullConnection);
                    redundantConnections.add(c + ":" + worldKey);
                }
            }
        }
    }
    
    public void swapConnections(final WaypointWorld world1, final WaypointWorld world2) {
        this.swapConnections(world1.getInternalWorldKey(), world2.getInternalWorldKey());
    }
    
    private void swapConnections(final String worldKey1, final String worldKey2) {
        final Set<String> connections1 = new HashSet<String>(this.allConnections.getOrDefault(worldKey1, new HashSet<String>()));
        final Set<String> connections2 = new HashSet<String>(this.allConnections.getOrDefault(worldKey2, new HashSet<String>()));
        for (final String c : connections1) {
            this.removeConnection(worldKey1, c);
        }
        for (final String c : connections2) {
            this.addConnection(worldKey1, c);
        }
        for (final String c : connections2) {
            this.removeConnection(worldKey2, c);
        }
        for (final String c : connections1) {
            this.addConnection(worldKey2, c);
        }
    }
    
    public void renameDimension(final String oldName, final String newName) {
        final Set<String> keysCopy = new HashSet<String>(this.allConnections.keySet());
        for (final String worldKey : keysCopy) {
            if (worldKey.startsWith(oldName + "/")) {
                final String mwPart = worldKey.substring(oldName.length());
                this.swapConnections(worldKey, newName + mwPart);
            }
        }
    }
}
