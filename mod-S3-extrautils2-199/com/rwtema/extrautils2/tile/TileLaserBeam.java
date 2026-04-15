// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import java.util.LinkedHashSet;
import net.minecraft.world.World;
import java.util.WeakHashMap;

public class TileLaserBeam extends TilePower
{
    @Override
    public float getPower() {
        return 0.0f;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    public static class LaserFenceData
    {
        WeakHashMap<World, LaserFenceData> map;
        
        public LaserFenceData() {
            this.map = new WeakHashMap<World, LaserFenceData>();
        }
        
        public static class LaserWorldData
        {
            LinkedHashSet<TileLaserBeam> fenceList;
            
            public LaserWorldData() {
                this.fenceList = new LinkedHashSet<TileLaserBeam>();
            }
            
            public void register(final TileLaserBeam fence) {
                if (this.fenceList.add(fence)) {}
            }
        }
    }
}
