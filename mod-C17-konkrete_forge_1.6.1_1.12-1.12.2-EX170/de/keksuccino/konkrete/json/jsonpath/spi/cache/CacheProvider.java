// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.spi.cache;

import de.keksuccino.konkrete.json.jsonpath.JsonPathException;
import de.keksuccino.konkrete.json.jsonpath.internal.Utils;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class CacheProvider
{
    private static final AtomicReferenceFieldUpdater<CacheProvider, Cache> UPDATER;
    private static final CacheProvider instance;
    private volatile Cache cache;
    
    public static void setCache(final Cache cache) {
        Utils.notNull(cache, "Cache may not be null");
        if (!CacheProvider.UPDATER.compareAndSet(CacheProvider.instance, null, cache)) {
            throw new JsonPathException("Cache provider must be configured before cache is accessed and must not be registered twice.");
        }
    }
    
    public static Cache getCache() {
        return CacheHolder.CACHE;
    }
    
    private static Cache getDefaultCache() {
        return new LRUCache(400);
    }
    
    static {
        UPDATER = AtomicReferenceFieldUpdater.newUpdater(CacheProvider.class, Cache.class, "cache");
        instance = new CacheProvider();
    }
    
    private static class CacheHolder
    {
        static final Cache CACHE;
        
        static {
            Cache cache = CacheProvider.instance.cache;
            if (cache == null) {
                cache = getDefaultCache();
                if (!CacheProvider.UPDATER.compareAndSet(CacheProvider.instance, null, cache)) {
                    cache = CacheProvider.instance.cache;
                }
            }
            CACHE = cache;
        }
    }
}
