// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile.tesr;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.tile.XUTile;

public interface ITESRHookSimple<T extends XUTile>
{
    @SideOnly(Side.CLIENT)
    default boolean isGlobalRenderer() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    void renderTileEntityAt(final T p0, final double p1, final double p2, final double p3, final float p4, final int p5);
}
