// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world;

import java.util.HashSet;
import com.zeitheron.hammercore.world.gen.IWorldGenFeature;
import java.util.Set;

public class WorldGenRegistry
{
    private static final Set<IWorldGenFeature> features;
    
    public static void registerFeature(final IWorldGenFeature feature) {
        if (feature != null) {
            WorldGenRegistry.features.add(feature);
        }
    }
    
    public static Set<IWorldGenFeature> listFeatures() {
        return WorldGenRegistry.features;
    }
    
    static {
        features = new HashSet<IWorldGenFeature>();
    }
}
