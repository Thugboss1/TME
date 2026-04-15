// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.registry;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IRenderOverride
{
    @SideOnly(Side.CLIENT)
    void registerRenderer(final Feature p0);
    
    default boolean registerNormal(final Feature feature) {
        return false;
    }
}
