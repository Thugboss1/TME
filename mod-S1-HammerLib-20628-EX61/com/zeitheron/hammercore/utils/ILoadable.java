// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraftforge.fml.common.discovery.ASMDataTable;

public interface ILoadable
{
    default void preInit() {
    }
    
    default void preInit(final ASMDataTable table) {
        this.preInit();
    }
    
    default void init() {
    }
    
    default void postInit() {
    }
}
