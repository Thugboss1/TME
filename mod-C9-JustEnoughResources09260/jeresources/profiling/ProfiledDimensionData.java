// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.profiling;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

class ProfiledDimensionData
{
    public final ConcurrentMap<String, Integer[]> distributionMap;
    public final ConcurrentMap<String, Boolean> silkTouchMap;
    public final ConcurrentMap<String, Map<String, Map<Integer, Float>>> dropsMap;
    
    ProfiledDimensionData() {
        this.distributionMap = new ConcurrentHashMap<String, Integer[]>();
        this.silkTouchMap = new ConcurrentHashMap<String, Boolean>();
        this.dropsMap = new ConcurrentHashMap<String, Map<String, Map<Integer, Float>>>();
    }
}
