// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import com.rwtema.extrautils2.textures.ImgurTextureHolder;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.tile.TileScreen;
import com.rwtema.extrautils2.compatibility.TESRCompat;

public class TileScreenRenderer extends TESRCompat<TileScreen>
{
    public static TileScreenRenderer instance;
    static float[][] offsets;
    static float[][][] vecs;
    EnumFacing[] right;
    
    public TileScreenRenderer() {
        this.right = new EnumFacing[] { null, null, EnumFacing.EAST, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.SOUTH };
    }
    
    public void render(@Nonnull final TileScreen te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!te.active) {
            return;
        }
        final EnumFacing side = (EnumFacing)te.getBlockState().func_177229_b((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL);
        final int s = side.ordinal();
        final EnumFacing right = this.right[s];
        if (te.canJoinWith(te.func_174877_v().func_177977_b()) || te.canJoinWith(te.func_174877_v().func_177967_a(right, -1))) {
            return;
        }
        int w = 1;
        int h = 1;
        while (w < 8 && te.canJoinWith(te.func_174877_v().func_177967_a(right, w)) && !te.canJoinWith(te.func_174877_v().func_177967_a(right, w).func_177977_b())) {
            ++w;
        }
    Label_0184:
        while (h < 8) {
            for (int i = 0; i < w; ++i) {
                if (!te.canJoinWith(te.func_174877_v().func_177981_b(h).func_177967_a(right, i))) {
                    break Label_0184;
                }
            }
            ++h;
        }
        final ImgurTextureHolder tex = ImgurTextureHolder.getTex(te.id);
        if (tex.width == 0 || tex.height == 0) {
            return;
        }
        this.func_147499_a(tex.getResourceLocationForBinding());
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179140_f();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179098_w();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final IVertexBuffer worldrenderer = CompatClientHelper.wrap(tessellator.func_178180_c());
        final float[][] uvs = { { tex.u0, tex.v1 }, { tex.u0, tex.v0 }, { tex.u1, tex.v0 }, { tex.u1, tex.v1 } };
        final float[] offset = TileScreenRenderer.offsets[s];
        GlStateManager.func_179109_b(offset[0], offset[1], offset[2]);
        worldrenderer.begin(7, DefaultVertexFormats.field_181707_g);
        final float scale = Math.min(w / (float)tex.width, h / (float)tex.height);
        final float dx = tex.width * scale - 0.03125f;
        final float dy = tex.height * scale - 0.03125f;
        final float x2 = (w - dx) / 2.0f;
        final float y2 = (h - dy) / 2.0f;
        for (int j = 3; j >= 0; --j) {
            final float[] vec = TileScreenRenderer.vecs[s][j];
            final float[] uv = uvs[j];
            worldrenderer.pos((s >= 4) ? 0.0 : (x2 + vec[0] * dx), y2 + vec[1] * dy, (s < 4) ? 0.0 : (x2 + vec[2] * dx)).tex(uv[0], uv[1]).endVertex();
        }
        tessellator.func_78381_a();
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        GlStateManager.func_179121_F();
    }
    
    static {
        TileScreenRenderer.instance = new TileScreenRenderer();
        TileScreenRenderer.offsets = new float[][] { null, null, { 0.0f, 0.0f, 0.1f }, { 0.0f, 0.0f, 0.9f }, { 0.1f, 0.0f, 0.0f }, { 0.9f, 0.0f, 0.0f } };
        TileScreenRenderer.vecs = new float[][][] { null, null, { { 0.0f, 0.0f, 0.0f }, { 0.0f, 1.0f, 0.0f }, { 1.0f, 1.0f, 0.0f }, { 1.0f, 0.0f, 0.0f } }, { { 1.0f, 0.0f, 0.0f }, { 1.0f, 1.0f, 0.0f }, { 0.0f, 1.0f, 0.0f }, { 0.0f, 0.0f, 0.0f } }, { { 0.0f, 0.0f, 1.0f }, { 0.0f, 1.0f, 1.0f }, { 0.0f, 1.0f, 0.0f }, { 0.0f, 0.0f, 0.0f } }, { { 0.0f, 0.0f, 0.0f }, { 0.0f, 1.0f, 0.0f }, { 0.0f, 1.0f, 1.0f }, { 0.0f, 0.0f, 1.0f } } };
    }
}
