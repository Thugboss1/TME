// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.Iterator;
import net.minecraft.util.registry.RegistryNamespaced;

public class RegistryUtil
{
    public static <K, V> int getMostRegistryId(final RegistryNamespaced<K, V> reg) {
        int most = 0;
        for (final V v : reg) {
            most = Math.max(reg.func_148757_b((Object)v), most);
        }
        return most;
    }
    
    public static <K, V> int getNextRegistryId(final RegistryNamespaced<K, V> reg) {
        return getMostRegistryId((net.minecraft.util.registry.RegistryNamespaced<Object, Object>)reg) + 1;
    }
}
