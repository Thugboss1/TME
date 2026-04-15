// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile.tesr;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import com.rwtema.extrautils2.tile.XUTile;

public class XUTESRHook<T extends XUTile & ITESRHook> extends XUTESRBase<T>
{
    private BlockRendererDispatcher blockRenderer;
    
    @Override
    protected int getDrawMode(final T te) {
        return te.getDrawMode();
    }
    
    public boolean isGlobalRenderer(final T te) {
        return te.isGlobalRenderer();
    }
    
    @Override
    protected VertexFormat getVertexFormat(final T te) {
        return te.getVertexFormat();
    }
    
    @Override
    public void preRender(final T te, final int destroyStage) {
        te.preRender(destroyStage);
    }
    
    @Override
    public void postRender(final T te, final int destroyStage) {
        te.postRender(destroyStage);
    }
    
    @Override
    public void render(final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final IVertexBuffer renderer) {
        if (this.blockRenderer == null) {
            this.blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        }
        final BlockPos pos = te.func_174877_v();
        final IBlockAccess world = (IBlockAccess)MinecraftForgeClient.getRegionRenderCache(te.func_145831_w(), pos);
        te.render(world, pos, x, y, z, partialTicks, destroyStage, renderer, this.blockRenderer);
    }
}
