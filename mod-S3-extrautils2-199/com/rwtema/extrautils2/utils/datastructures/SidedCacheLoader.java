// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import com.rwtema.extrautils2.ExtraUtils2;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.backend.ISidedFunction;
import com.google.common.cache.CacheLoader;

public abstract class SidedCacheLoader<K, V> extends CacheLoader<K, V> implements ISidedFunction<K, V>
{
    public final V load(@Nonnull final K key) throws Exception {
        return ExtraUtils2.proxy.apply((ISidedFunction<K, V>)this, key);
    }
}
