// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip.own;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IRenderableInfo
{
    int getWidth();
    
    int getHeight();
    
    void render(final float p0, final float p1, final float p2);
}
