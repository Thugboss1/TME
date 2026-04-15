// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints;

import java.util.ArrayList;

public class WaypointSet
{
    private String name;
    private ArrayList<Waypoint> list;
    
    public WaypointSet(final String name) {
        this.name = name;
        this.list = new ArrayList<Waypoint>();
    }
    
    public String getName() {
        return this.name;
    }
    
    public ArrayList<Waypoint> getList() {
        return this.list;
    }
}
