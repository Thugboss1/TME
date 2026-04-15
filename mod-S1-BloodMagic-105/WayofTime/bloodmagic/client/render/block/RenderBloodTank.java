// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.block;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.tile.TileBloodTank;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderBloodTank extends TileEntitySpecialRenderer<TileBloodTank>
{
    private static final Minecraft mc;
    
    public void render(final TileBloodTank bloodTank, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (bloodTank == null) {
            return;
        }
        final Fluid renderFluid = bloodTank.getClientRenderFluid();
        if (bloodTank.getRenderHeight() == 0.0f || renderFluid == null) {
            return;
        }
        GlStateManager.func_179094_E();
        this.func_147499_a(TextureMap.field_110575_b);
        this.renderFluid(bloodTank.getRenderHeight(), renderFluid, x, y, z);
        GlStateManager.func_179121_F();
    }
    
    public void renderFluid(float maxHeight, final Fluid renderFluid, final double x, final double y, final double z) {
        maxHeight *= 0.575f;
        GlStateManager.func_179137_b(x, y, z);
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179084_k();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        TextureAtlasSprite fluid = Minecraft.func_71410_x().func_147117_R().func_110572_b(renderFluid.getStill().toString());
        fluid = ((fluid == null) ? RenderBloodTank.mc.func_147117_R().func_174944_f() : fluid);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        final int rgbaColor = renderFluid.getColor();
        final int rColor = rgbaColor >> 16 & 0xFF;
        final int gColor = rgbaColor >> 8 & 0xFF;
        final int bColor = rgbaColor & 0xFF;
        final int aColor = rgbaColor >> 24 & 0xFF;
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c((float)rColor, (float)gColor, (float)bColor, (float)aColor);
        final float u1 = fluid.func_94209_e();
        final float v1 = fluid.func_94206_g();
        final float u2 = fluid.func_94212_f();
        final float v2 = fluid.func_94210_h();
        if (maxHeight > 0.0f) {
            final float texWidth = u2 - u1;
            buffer.func_181662_b(0.25, maxHeight + 0.05, 0.25).func_187315_a(u1 + 0.75 * texWidth, v1 + (maxHeight + 0.05) * texWidth).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.25, maxHeight + 0.05, 0.75).func_187315_a(u1 + 0.75 * texWidth, (double)v1).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.75, maxHeight + 0.05, 0.75).func_187315_a(u1 + 0.25 * texWidth, (double)v1).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.75, maxHeight + 0.05, 0.25).func_187315_a(u1 + 0.25 * texWidth, v1 + (maxHeight + 0.05) * texWidth).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.75, maxHeight + 0.05, 0.25).func_187315_a(u1 + 0.75 * texWidth, v1 + (maxHeight + 0.05) * texWidth).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.75, 0.0, 0.25).func_187315_a(u1 + 0.75 * texWidth, (double)v1).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.25, 0.0, 0.25).func_187315_a(u1 + 0.25 * texWidth, (double)v1).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.25, maxHeight + 0.05, 0.25).func_187315_a(u1 + 0.25 * texWidth, v1 + (maxHeight + 0.05) * texWidth).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.25, 0.0, 0.75).func_187315_a(u1 + 0.75 * texWidth, v1 + (maxHeight + 0.05) * texWidth).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.25, maxHeight + 0.05, 0.75).func_187315_a(u1 + 0.75 * texWidth, (double)v1).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.25, maxHeight + 0.05, 0.25).func_187315_a(u1 + 0.25 * texWidth, (double)v1).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.25, 0.0, 0.25).func_187315_a(u1 + 0.25 * texWidth, v1 + (maxHeight + 0.05) * texWidth).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.75, 0.0, 0.75).func_187315_a(u1 + 0.75 * texWidth, v1 + (maxHeight + 0.05) * texWidth).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.75, maxHeight + 0.05, 0.75).func_187315_a(u1 + 0.75 * texWidth, (double)v1).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.25, maxHeight + 0.05, 0.75).func_187315_a(u1 + 0.25 * texWidth, (double)v1).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.25, 0.0, 0.75).func_187315_a(u1 + 0.25 * texWidth, v1 + (maxHeight + 0.05) * texWidth).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.75, maxHeight + 0.05, 0.75).func_187315_a(u1 + 0.75 * texWidth, v1 + (maxHeight + 0.05) * texWidth).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.75, 0.0, 0.75).func_187315_a(u1 + 0.75 * texWidth, (double)v1).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.75, 0.0, 0.25).func_187315_a(u1 + 0.25 * texWidth, (double)v1).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
            buffer.func_181662_b(0.75, maxHeight + 0.05, 0.25).func_187315_a(u1 + 0.25 * texWidth, v1 + (maxHeight + 0.05) * texWidth).func_181669_b(rColor, gColor, bColor, aColor).func_181675_d();
        }
        tessellator.func_78381_a();
        RenderHelper.func_74519_b();
    }
    
    static {
        mc = Minecraft.func_71410_x();
    }
}
