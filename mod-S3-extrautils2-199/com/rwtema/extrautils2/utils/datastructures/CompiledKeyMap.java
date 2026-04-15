// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import com.google.common.collect.ImmutableSet;
import java.util.Map;
import java.util.Set;
import java.util.AbstractMap;

public class CompiledKeyMap<K, V> extends AbstractMap<K, V>
{
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        return (Set<Map.Entry<K, V>>)ImmutableSet.of();
    }
}
