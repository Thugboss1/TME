// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile.tesr;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public interface ITESRHook
{
    @SideOnly(Side.CLIENT)
    void render(final IBlockAccess p0, final BlockPos p1, final double p2, final double p3, final double p4, final float p5, final int p6, final IVertexBuffer p7, final BlockRendererDispatcher p8);
    
    @SideOnly(Side.CLIENT)
    default void preRender(final int destroyStage) {
    }
    
    @SideOnly(Side.CLIENT)
    default void postRender(final int destroyStage) {
    }
    
    @SideOnly(Side.CLIENT)
    default int getDrawMode() {
        return 7;
    }
    
    @SideOnly(Side.CLIENT)
    default VertexFormat getVertexFormat() {
        return DefaultVertexFormats.field_176600_a;
    }
    
    @SideOnly(Side.CLIENT)
    default boolean isGlobalRenderer() {
        return false;
    }
}
