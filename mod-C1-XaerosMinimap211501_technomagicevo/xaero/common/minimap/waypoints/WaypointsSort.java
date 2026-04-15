// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints;

public enum WaypointsSort
{
    NONE("gui.xaero_sort_unsorted"), 
    NAME("gui.xaero_sort_name"), 
    SYMBOL("gui.xaero_sort_symbol"), 
    DISTANCE("gui.xaero_sort_distance");
    
    public final String optionName;
    
    private WaypointsSort(final String optionName) {
        this.optionName = optionName;
    }
}
