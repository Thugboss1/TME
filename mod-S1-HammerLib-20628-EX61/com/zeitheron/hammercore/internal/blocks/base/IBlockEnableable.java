// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks.base;

import net.minecraft.block.properties.PropertyBool;

public interface IBlockEnableable
{
    public static final PropertyBool ENABLED = PropertyBool.func_177716_a("enabled");
    
    default boolean enableableDefault() {
        return true;
    }
}
