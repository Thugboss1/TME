// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.chunkbounds;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;
import at.feldim2425.moreoverlays.config.Config;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class ChunkBoundsRenderer
{
    private static final ResourceLocation BLANK_TEX;
    private static RenderManager render;
    
    public static void renderOverlays() {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ChunkBoundsRenderer.BLANK_TEX);
        GlStateManager.func_179094_E();
        GL11.glLineWidth(Config.render_chunkLineWidth);
        GlStateManager.func_179137_b(-ChunkBoundsRenderer.render.field_78730_l, -ChunkBoundsRenderer.render.field_78731_m, -ChunkBoundsRenderer.render.field_78728_n);
        final int h = player.field_70170_p.func_72800_K();
        final int h2 = (int)player.field_70163_u;
        final int h3 = Math.min(h, Math.max(h2 - 16, 0));
        final int h4 = Math.min(h, Math.max(h2 + 16, 0));
        final int x0 = player.field_70176_ah * 16;
        final int x2 = x0 + 16;
        final int x3 = x0 + 8;
        final int z0 = player.field_70164_aj * 16;
        final int z2 = z0 + 16;
        final int z3 = z0 + 8;
        final int radius = Config.chunk_EdgeRadius * 16;
        GlStateManager.func_179124_c((Config.render_chunkEdgeColor >> 16 & 0xFF) / 255.0f, (Config.render_chunkEdgeColor >> 8 & 0xFF) / 255.0f, (Config.render_chunkEdgeColor & 0xFF) / 255.0f);
        for (int xo = -16 - radius; xo <= radius; xo += 16) {
            for (int yo = -16 - radius; yo <= radius; yo += 16) {
                renderEdge(x0 - xo, z0 - yo, h);
            }
        }
        if (Config.chunk_ShowMiddle) {
            GlStateManager.func_179124_c((Config.render_chunkMiddleColor >> 16 & 0xFF) / 255.0f, (Config.render_chunkMiddleColor >> 8 & 0xFF) / 255.0f, (Config.render_chunkMiddleColor & 0xFF) / 255.0f);
            renderEdge(x3, z3, h);
        }
        if (ChunkBoundsHandler.getMode() == ChunkBoundsHandler.RenderMode.GRID) {
            GlStateManager.func_179124_c((Config.render_chunkGridColor >> 16 & 0xFF) / 255.0f, (Config.render_chunkGridColor >> 8 & 0xFF) / 255.0f, (Config.render_chunkGridColor & 0xFF) / 255.0f);
            renderHGrid(x0, z0 + 0.005, x2, z0 + 0.005, h3, h4);
            renderVXGrid(x0, x2, z0 + 0.005, h3, h4);
            renderHGrid(x2 - 0.005, z0, x2 - 0.005, z2, h3, h4);
            renderVZGrid(x2 - 0.005, z0, z2, h3, h4);
            renderHGrid(x2, z2 - 0.005, x0, z2 - 0.005, h3, h4);
            renderVXGrid(x0, x2, z2 - 0.005, h3, h4);
            renderHGrid(x0 + 0.005, z2, x0 + 0.005, z0, h3, h4);
            renderVZGrid(x0 + 0.005, z0, z2, h3, h4);
        }
        GlStateManager.func_179121_F();
    }
    
    public static void renderEdge(final double x, final double z, final double h) {
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder renderer = tess.func_178180_c();
        renderer.func_181668_a(1, DefaultVertexFormats.field_181705_e);
        renderer.func_181662_b(x, 0.0, z).func_181675_d();
        renderer.func_181662_b(x, h, z).func_181675_d();
        tess.func_78381_a();
    }
    
    public static void renderHGrid(final double x1, final double z1, final double x2, final double z2, final double h1, final double h2) {
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder renderer = tess.func_178180_c();
        renderer.func_181668_a(1, DefaultVertexFormats.field_181705_e);
        for (double h3 = h1; h3 <= h2; ++h3) {
            renderer.func_181662_b(x1, h3, z1).func_181675_d();
            renderer.func_181662_b(x2, h3, z2).func_181675_d();
        }
        tess.func_78381_a();
    }
    
    public static void renderVZGrid(final double x, final double z1, final double z2, final double h1, final double h2) {
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder renderer = tess.func_178180_c();
        renderer.func_181668_a(1, DefaultVertexFormats.field_181705_e);
        for (double z3 = z1 + 1.0; z3 < z2; ++z3) {
            renderer.func_181662_b(x, h1, z3).func_181675_d();
            renderer.func_181662_b(x, h2, z3).func_181675_d();
        }
        tess.func_78381_a();
    }
    
    public static void renderVXGrid(final double x1, final double x2, final double z, final double h1, final double h2) {
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder renderer = tess.func_178180_c();
        renderer.func_181668_a(1, DefaultVertexFormats.field_181705_e);
        for (double x3 = x1 + 1.0; x3 < x2; ++x3) {
            renderer.func_181662_b(x3, h1, z).func_181675_d();
            renderer.func_181662_b(x3, h2, z).func_181675_d();
        }
        tess.func_78381_a();
    }
    
    static {
        BLANK_TEX = new ResourceLocation("moreoverlays", "textures/blank.png");
        ChunkBoundsRenderer.render = Minecraft.func_71410_x().func_175598_ae();
    }
}
