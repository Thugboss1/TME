// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import appeng.core.AELog;
import appeng.api.networking.IGrid;
import java.util.HashMap;
import appeng.api.networking.IGridCache;
import java.util.Map;
import appeng.api.networking.IGridCacheRegistry;

public final class GridCacheRegistry implements IGridCacheRegistry
{
    private final Map<Class<? extends IGridCache>, Class<? extends IGridCache>> caches;
    
    public GridCacheRegistry() {
        this.caches = new HashMap<Class<? extends IGridCache>, Class<? extends IGridCache>>();
    }
    
    @Override
    public void registerGridCache(final Class<? extends IGridCache> iface, final Class<? extends IGridCache> implementation) {
        if (iface.isAssignableFrom(implementation)) {
            this.caches.put(iface, implementation);
            return;
        }
        throw new IllegalArgumentException("Invalid setup, grid cache must either be the same class, or an interface that the implementation implements. Gotten: " + iface + " and " + implementation);
    }
    
    @Override
    public HashMap<Class<? extends IGridCache>, IGridCache> createCacheInstance(final IGrid g) {
        final HashMap<Class<? extends IGridCache>, IGridCache> map = new HashMap<Class<? extends IGridCache>, IGridCache>();
        for (final Class<? extends IGridCache> iface : this.caches.keySet()) {
            try {
                final Constructor<? extends IGridCache> c = this.caches.get(iface).getConstructor(IGrid.class);
                map.put(iface, (IGridCache)c.newInstance(g));
            }
            catch (final NoSuchMethodException e) {
                AELog.error("Grid Caches must have a constructor with IGrid as the single param.", new Object[0]);
                throw new IllegalArgumentException(e);
            }
            catch (final InvocationTargetException e2) {
                AELog.error("Grid Caches must have a constructor with IGrid as the single param.", new Object[0]);
                throw new IllegalStateException(e2);
            }
            catch (final InstantiationException e3) {
                AELog.error("Grid Caches must have a constructor with IGrid as the single param.", new Object[0]);
                throw new IllegalStateException(e3);
            }
            catch (final IllegalAccessException e4) {
                AELog.error("Grid Caches must have a constructor with IGrid as the single param.", new Object[0]);
                throw new IllegalStateException(e4);
            }
        }
        return map;
    }
}
