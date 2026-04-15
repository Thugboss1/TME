// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.registry;

public interface IRegistryOverride
{
    void handleCustomRegistration(final Feature p0);
    
    default boolean enableDefaultRegistration(final Feature feature) {
        return true;
    }
}
