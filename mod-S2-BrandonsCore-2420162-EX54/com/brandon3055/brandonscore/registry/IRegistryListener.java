// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.registry;

public interface IRegistryListener
{
    default boolean featureParsed(final Feature feature) {
        return true;
    }
    
    default void featureConfig(final Feature feature, final boolean isPre) {
    }
}
