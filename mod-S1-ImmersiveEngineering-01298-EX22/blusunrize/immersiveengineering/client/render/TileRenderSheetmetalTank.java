// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.OpenGlHelper;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySheetmetalTank;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderSheetmetalTank extends TileEntitySpecialRenderer<TileEntitySheetmetalTank>
{
    public void render(final TileEntitySheetmetalTank tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!tile.formed || tile.field_174879_c != 4 || !tile.func_145831_w().func_175668_a(tile.func_174877_v(), false)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y, z + 0.5);
        final FluidStack fs = tile.tank.getFluid();
        GlStateManager.func_179109_b(0.0f, 3.5f, 0.0f);
        final float baseScale = 0.0625f;
        GlStateManager.func_179152_a(baseScale, -baseScale, baseScale);
        final double playerDistanceSq = ClientUtils.mc().field_71439_g.func_174818_b(tile.func_174877_v());
        final float offset = (playerDistanceSq < 64.0) ? 0.001f : ((playerDistanceSq < 2304.0) ? 0.004f : 0.015f);
        float xx = -0.5f;
        float zz = 1.5f - offset;
        xx /= baseScale;
        zz /= baseScale;
        for (int i = 0; i < 4; ++i) {
            GlStateManager.func_179109_b(xx, 0.0f, zz);
            GlStateManager.func_179090_x();
            GlStateManager.func_179147_l();
            GlStateManager.func_179118_c();
            OpenGlHelper.func_148821_a(770, 771, 1, 0);
            GlStateManager.func_179103_j(7425);
            GlStateManager.func_179140_f();
            final BufferBuilder worldrenderer = ClientUtils.tes().func_178180_c();
            worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            worldrenderer.func_181662_b(-4.0, -4.0, 0.0).func_181669_b(34, 34, 34, 255).func_181675_d();
            worldrenderer.func_181662_b(-4.0, 20.0, 0.0).func_181669_b(34, 34, 34, 255).func_181675_d();
            worldrenderer.func_181662_b(20.0, 20.0, 0.0).func_181669_b(34, 34, 34, 255).func_181675_d();
            worldrenderer.func_181662_b(20.0, -4.0, 0.0).func_181669_b(34, 34, 34, 255).func_181675_d();
            ClientUtils.tes().func_78381_a();
            GlStateManager.func_179103_j(7424);
            GlStateManager.func_179084_k();
            GlStateManager.func_179141_d();
            GlStateManager.func_179098_w();
            if (fs != null) {
                final float h = fs.amount / (float)tile.tank.getCapacity();
                GlStateManager.func_179132_a(false);
                GlStateManager.func_179109_b(0.0f, 0.0f, 0.004f);
                ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f + (1.0f - h) * 16.0f, 16.0f, h * 16.0f);
                GlStateManager.func_179109_b(0.0f, 0.0f, -0.004f);
                GlStateManager.func_179132_a(true);
            }
            GlStateManager.func_179109_b(-xx, 0.0f, -zz);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179141_d();
            GlStateManager.func_179092_a(516, 0.1f);
            GlStateManager.func_179147_l();
            OpenGlHelper.func_148821_a(770, 771, 1, 0);
        }
        GlStateManager.func_179121_F();
    }
}
