// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

import java.util.HashMap;
import java.util.Map;

public class EntityUtils
{
    private static final Map<Class, Integer> mapIdByClass;
    private static final Map<String, Integer> mapIdByLocation;
    private static final Map<String, Integer> mapIdByName;
    
    public static int getEntityIdByClass(final vg entity) {
        if (entity == null) {
            return -1;
        }
        return getEntityIdByClass(entity.getClass());
    }
    
    public static int getEntityIdByClass(final Class cls) {
        final Integer id = EntityUtils.mapIdByClass.get(cls);
        if (id == null) {
            return -1;
        }
        return id;
    }
    
    public static int getEntityIdByLocation(final String locStr) {
        final Integer id = EntityUtils.mapIdByLocation.get(locStr);
        if (id == null) {
            return -1;
        }
        return id;
    }
    
    public static int getEntityIdByName(final String name) {
        final Integer id = EntityUtils.mapIdByName.get(name);
        if (id == null) {
            return -1;
        }
        return id;
    }
    
    static {
        mapIdByClass = new HashMap<Class, Integer>();
        mapIdByLocation = new HashMap<String, Integer>();
        mapIdByName = new HashMap<String, Integer>();
        for (int i = 0; i < 1000; ++i) {
            final Class cls = vi.a(i);
            if (cls != null) {
                final nf loc = vi.a(cls);
                if (loc != null) {
                    final String locStr = loc.toString();
                    final String name = vi.a(loc);
                    if (name != null) {
                        if (EntityUtils.mapIdByClass.containsKey(cls)) {
                            Config.warn("Duplicate entity class: " + cls + ", id1: " + EntityUtils.mapIdByClass.get(cls) + ", id2: " + i);
                        }
                        if (EntityUtils.mapIdByLocation.containsKey(locStr)) {
                            Config.warn("Duplicate entity location: " + locStr + ", id1: " + EntityUtils.mapIdByLocation.get(locStr) + ", id2: " + i);
                        }
                        if (EntityUtils.mapIdByName.containsKey(locStr)) {
                            Config.warn("Duplicate entity name: " + name + ", id1: " + EntityUtils.mapIdByName.get(name) + ", id2: " + i);
                        }
                        EntityUtils.mapIdByClass.put(cls, i);
                        EntityUtils.mapIdByLocation.put(locStr, i);
                        EntityUtils.mapIdByName.put(name, i);
                    }
                }
            }
        }
    }
}
