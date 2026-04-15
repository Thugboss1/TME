// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip.own;

import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface ITooltip
{
    @SideOnly(Side.CLIENT)
    void append(final IRenderableInfo p0);
    
    void newLine();
    
    @Nullable
    WorldLocation getLocation();
    
    @Nullable
    Entity getEntity();
    
    int getWidth();
    
    int getHeight();
    
    void render(final float p0, final float p1, final float p2);
    
    void reset();
}
