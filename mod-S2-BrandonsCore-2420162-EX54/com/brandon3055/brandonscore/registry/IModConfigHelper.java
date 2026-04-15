// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.registry;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public interface IModConfigHelper
{
    Configuration createConfiguration(final FMLPreInitializationEvent p0);
    
    default String getCategoryComment(final String category) {
        return "";
    }
    
    default void onConfigChanged(final String propertyName, final String propertyCategory) {
    }
    
    default void onConfigLoaded() {
    }
}
