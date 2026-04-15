// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.Cache;
import com.google.common.base.Function;

public class CacheHelper
{
    public <K, V> Cache<K, V> newSimpleCache(final Function<K, V> function) {
        return (Cache<K, V>)CacheBuilder.newBuilder().build(CacheLoader.from((Function)function));
    }
    
    public <K, V> Cache<K, V> weakCache(final Function<K, V> function) {
        return (Cache<K, V>)CacheBuilder.newBuilder().weakKeys().build(CacheLoader.from((Function)function));
    }
}
