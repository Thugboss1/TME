// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.world;

import org.lwjgl.opengl.GLContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.util.Rectangle;
import net.minecraft.client.Minecraft;

public class VirtualWorldRenderer
{
    private static final boolean scissorAvailable;
    public static int guiLeft;
    public static int guiTop;
    
    public static void renderVirtualWorld(final VirtualWorld world, final Minecraft mc, final Rectangle panel, final float rotX, final float rotY, final float zoom) {
        GlStateManager.func_179126_j();
        final boolean shouldCut = panel.getHeight() == 0 && panel.getWidth() == 0;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(panel.getX() + panel.getWidth() / 2), (float)(panel.getY() + panel.getHeight() / 2), 10.0f);
        final double sc = Math.sqrt(zoom + 99.0) - 9.0;
        GlStateManager.func_179139_a(-sc, -sc, -sc);
        GlStateManager.func_179137_b(0.5, 0.5, 0.5);
        GlStateManager.func_179114_b(rotX, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(rotY, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179137_b(-0.5, -0.5, -0.5);
        final BlockRendererDispatcher brd = mc.func_175602_ab();
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        final BufferBuilder vb = Tessellator.func_178181_a().func_178180_c();
        vb.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        for (final BlockPos pos : world.getAllPlacedStatePositions()) {
            brd.func_175018_a(world.func_180495_p(pos), pos, (IBlockAccess)world, vb);
        }
        if (VirtualWorldRenderer.scissorAvailable && shouldCut) {
            final ScaledResolution sr = new ScaledResolution(mc);
            GL11.glEnable(3089);
            GL11.glScissor((VirtualWorldRenderer.guiLeft + panel.getX()) * sr.func_78325_e(), mc.field_71440_d - (VirtualWorldRenderer.guiTop + panel.getY() + panel.getHeight()) * sr.func_78325_e(), panel.getWidth() * sr.func_78325_e(), panel.getHeight() * sr.func_78325_e());
        }
        Tessellator.func_178181_a().func_78381_a();
        final float p = Minecraft.func_71410_x().func_184121_ak();
        for (final BlockPos pos2 : world.tiles.toKeyArray()) {
            TileEntityRendererDispatcher.field_147556_a.func_147549_a(world.func_175625_s(pos2), (double)pos2.func_177958_n(), (double)pos2.func_177956_o(), (double)pos2.func_177952_p(), p);
        }
        if (VirtualWorldRenderer.scissorAvailable && shouldCut) {
            GL11.glDisable(3089);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179097_i();
    }
    
    static {
        scissorAvailable = GLContext.getCapabilities().OpenGL20;
        VirtualWorldRenderer.guiLeft = 0;
        VirtualWorldRenderer.guiTop = 0;
    }
}
