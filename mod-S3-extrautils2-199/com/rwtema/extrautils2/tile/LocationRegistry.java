// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import com.rwtema.extrautils2.utils.datastructures.WeakSet;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.datastructures.InitMap;

public class LocationRegistry
{
    public static LocationRegistry sunTorches;
    public static LocationRegistry magnumTorches;
    InitMap<World, WeakSet<IRange>> locations;
    
    public LocationRegistry() {
        this.locations = new InitMap<World, WeakSet<IRange>>((Map)new WeakHashMap()) {
            @Override
            protected WeakSet<IRange> initValue(final World key) {
                return new WeakSet<IRange>();
            }
        };
    }
    
    public void register(final IRange range) {
        final World world = range.world();
        if (world.field_72995_K) {
            return;
        }
        final WeakSet<IRange> iRanges = this.locations.get(world);
        iRanges.add(range);
    }
    
    public void unregister(final IRange range) {
        final World world = range.world();
        final WeakSet<IRange> iRanges = this.locations.get(world);
        iRanges.remove(range);
        if (iRanges.isEmpty()) {
            this.locations.remove((Object)world);
        }
    }
    
    public boolean inRange(final World world, final double x, final double y, final double z) {
        if (this.locations.isEmpty() || !this.locations.containsKey((Object)world)) {
            return false;
        }
        final WeakSet<IRange> iRanges = this.locations.get(world);
        if (iRanges.isEmpty()) {
            this.locations.remove((Object)world);
            return false;
        }
        for (final IRange iRange : iRanges) {
            if (iRange.inRange(x, y, z)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        LocationRegistry.sunTorches = new LocationRegistry();
        LocationRegistry.magnumTorches = new LocationRegistry();
    }
}
