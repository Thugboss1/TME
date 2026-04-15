// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.multiblock;

import java.util.Iterator;
import net.minecraft.world.World;
import java.util.HashMap;
import java.util.LinkedList;

public abstract class MultiBlockGridWithRoutes<T extends IGridTileRoute<T, G>, G extends MultiBlockGridWithRoutes<T, G>> extends MultiBlockGrid<T>
{
    public final LinkedList<RouteCache<T, G>> calculatingRoutes;
    public HashMap<IGridTileRoute, RouteCache<T, G>> routeCacheMap;
    
    public MultiBlockGridWithRoutes(final World world) {
        super(world);
        this.calculatingRoutes = new LinkedList<RouteCache<T, G>>();
        this.routeCacheMap = new HashMap<IGridTileRoute, RouteCache<T, G>>();
    }
    
    @Override
    public void doTickProcessing(final long deadline) {
        int i = 0;
        while (!this.calculatingRoutes.isEmpty()) {
            final RouteCache routeCache = this.calculatingRoutes.peek();
            if (routeCache != null && !routeCache.processStep()) {
                this.calculatingRoutes.remove(routeCache);
            }
            if (i == 15) {
                if (System.nanoTime() > deadline) {
                    return;
                }
                i = 0;
            }
            ++i;
        }
    }
    
    @Override
    public boolean isTickProcessing() {
        return !this.calculatingRoutes.isEmpty();
    }
    
    @Override
    public void onMinorGridChange() {
        super.onMinorGridChange();
        this.onMajorGridChange();
    }
    
    @Override
    public void onMajorGridChange() {
        super.onMajorGridChange();
        if (!this.routeCacheMap.isEmpty()) {
            for (final RouteCache<T, G> routeCache : this.routeCacheMap.values()) {
                routeCache.invalidate();
            }
            this.routeCacheMap.clear();
        }
        if (!this.calculatingRoutes.isEmpty()) {
            this.calculatingRoutes.clear();
        }
    }
    
    public RouteCache getRoutesFromOutputNonUrgent(final T start) {
        RouteCache cache = this.routeCacheMap.get(start);
        if (cache != null) {
            return cache;
        }
        cache = new RouteCache((T)start);
        this.calculatingRoutes.add(cache);
        this.routeCacheMap.put(start, cache);
        return cache;
    }
    
    public RouteCache<T, G> getRoutesFromOutputRange(final T start, final int maxRange) {
        RouteCache<T, G> cache = this.routeCacheMap.get(start);
        if (cache == null) {
            cache = new RouteCache<T, G>(start, maxRange);
            cache.generateCache();
            this.routeCacheMap.put((IGridTileRoute)start, (RouteCache<IGridTileRoute, G>)cache);
        }
        else if (cache.maxPathLength < maxRange) {
            cache.maxPathLength = maxRange;
            cache.generateCache();
        }
        return cache;
    }
    
    public RouteCache<T, G> getRoutesFromOutput(final T start) {
        RouteCache<T, G> cache = this.routeCacheMap.get(start);
        if (cache == null) {
            cache = new RouteCache<T, G>(start);
            cache.generateCache();
            this.routeCacheMap.put((IGridTileRoute)start, (RouteCache<IGridTileRoute, G>)cache);
        }
        else if (!cache.isFinishedGenerating() || cache.maxPathLength < Integer.MAX_VALUE) {
            cache.maxPathLength = Integer.MAX_VALUE;
            cache.generateCache();
        }
        return cache;
    }
}
