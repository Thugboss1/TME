// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyInfuser;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileEnergyInfuser extends TESRBase<TileEnergyInfuser>
{
    private static float pxl;
    
    public void render(final TileEnergyInfuser te, final double x, final double y, final double z, float partialTicks, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        if (!te.running.value) {
            partialTicks = 0.0f;
        }
        this.renderBlock(te, partialTicks);
        GlStateManager.func_179121_F();
    }
    
    public void renderBlock(final TileEnergyInfuser tile, final float partialTicks) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        this.func_147499_a(ResourceHelperDE.getResource("textures/blocks/energy_infuser/energy_infuser_decoration.png"));
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.1f);
        this.drawWings(tessellator, tile, partialTicks);
        this.renderChargingItem(tile, partialTicks);
    }
    
    private void drawWings(final Tessellator tess, final TileEnergyInfuser tile, final float partialTicks) {
        GlStateManager.func_179094_E();
        float srcXMin = 0.0f;
        float srcYMin = 0.0f * RenderTileEnergyInfuser.pxl;
        float srcXMax = 92.0f * RenderTileEnergyInfuser.pxl;
        float srcYMax = 51.0f * RenderTileEnergyInfuser.pxl;
        GlStateManager.func_179109_b(-0.64f, 0.365f, 0.51f);
        GlStateManager.func_179152_a(0.7f, 0.7f, 0.7f);
        final float xTrans = 0.025f;
        GlStateManager.func_179109_b(1.62f, 0.0f, -xTrans);
        GlStateManager.func_179114_b(tile.rotation + partialTicks, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-1.62f, 0.0f, xTrans);
        render2DWithThicness(tess, srcXMax, srcYMin, srcXMin, srcYMax, 92, 51, 0.0625f);
        GlStateManager.func_179109_b(1.62f, 0.0f, -xTrans);
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-1.62f, 0.0f, xTrans);
        render2DWithThicness(tess, srcXMax, srcYMin, srcXMin, srcYMax, 92, 51, 0.0625f);
        GlStateManager.func_179109_b(1.62f, 0.0f, -xTrans);
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-1.62f, 0.0f, xTrans);
        render2DWithThicness(tess, srcXMax, srcYMin, srcXMin, srcYMax, 92, 51, 0.0625f);
        GlStateManager.func_179109_b(1.62f, 0.0f, -xTrans);
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-1.62f, 0.0f, xTrans);
        render2DWithThicness(tess, srcXMax, srcYMin, srcXMin, srcYMax, 92, 51, 0.0625f);
        srcXMin = 0.0f * RenderTileEnergyInfuser.pxl;
        srcYMin = 51.0f * RenderTileEnergyInfuser.pxl;
        srcXMax = 33.0f * RenderTileEnergyInfuser.pxl;
        srcYMax = 83.0f * RenderTileEnergyInfuser.pxl;
        GlStateManager.func_179109_b(1.26f, 0.0f, 0.31f);
        GlStateManager.func_179109_b(0.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179109_b(-0.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(1.4f, 1.4f, 1.4f);
        render2DWithThicness(tess, srcXMax, srcYMin, srcXMin, srcYMax, 32, 32, 0.0625f);
        GlStateManager.func_179121_F();
    }
    
    public static void render2DWithThicness(final Tessellator tess, final float maxU, final float minV, final float minU, final float maxV, final int width, final int height, final float thickness) {
        final double pix = 0.015625;
        final BufferBuilder buffer = tess.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a((double)maxU, (double)maxV).func_181675_d();
        buffer.func_181662_b(width * pix, 0.0, 0.0).func_187315_a((double)minU, (double)maxV).func_181675_d();
        buffer.func_181662_b(width * pix, height * pix, 0.0).func_187315_a((double)minU, (double)minV).func_181675_d();
        buffer.func_181662_b(0.0, height * pix, 0.0).func_187315_a((double)maxU, (double)minV).func_181675_d();
        buffer.func_181662_b(0.0, height * pix, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)minV).func_181675_d();
        buffer.func_181662_b(width * pix, height * pix, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)minV).func_181675_d();
        buffer.func_181662_b(width * pix, 0.0, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)maxV).func_181675_d();
        buffer.func_181662_b(0.0, 0.0, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)maxV).func_181675_d();
        final float f5 = 0.5f * (maxU - minU) / width;
        final float f6 = 0.5f * (maxV - minV) / height;
        for (int k = 0; k < width; ++k) {
            final double d = k * pix;
            final float f7 = k / (float)width;
            final float f8 = maxU + (minU - maxU) * f7 - f5;
            buffer.func_181662_b(d, 0.0, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)maxV).func_181675_d();
            buffer.func_181662_b(d, 0.0, 0.0).func_187315_a((double)f8, (double)maxV).func_181675_d();
            buffer.func_181662_b(d, height * pix, 0.0).func_187315_a((double)f8, (double)minV).func_181675_d();
            buffer.func_181662_b(d, height * pix, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)minV).func_181675_d();
        }
        for (int k = 0; k < width; ++k) {
            final double d = (k + 1) * pix;
            final float f7 = k / (float)width;
            final float f8 = maxU + (minU - maxU) * f7 - f5;
            buffer.func_181662_b(d, height * pix, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)minV).func_181675_d();
            buffer.func_181662_b(d, height * pix, 0.0).func_187315_a((double)f8, (double)minV).func_181675_d();
            buffer.func_181662_b(d, 0.0, 0.0).func_187315_a((double)f8, (double)maxV).func_181675_d();
            buffer.func_181662_b(d, 0.0, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)maxV).func_181675_d();
        }
        for (int k = 0; k < height; ++k) {
            final double d = (k + 1) * pix;
            final float f7 = k / (float)height;
            final float f8 = maxV + (minV - maxV) * f7 - f6;
            buffer.func_181662_b(0.0, d, 0.0).func_187315_a((double)maxU, (double)f8).func_181675_d();
            buffer.func_181662_b(width * pix, d, 0.0).func_187315_a((double)minU, (double)f8).func_181675_d();
            buffer.func_181662_b(width * pix, d, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)f8).func_181675_d();
            buffer.func_181662_b(0.0, d, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)f8).func_181675_d();
        }
        for (int k = 0; k < height; ++k) {
            final double d = k * pix;
            final float f7 = k / (float)height;
            final float f8 = maxV + (minV - maxV) * f7 - f6;
            buffer.func_181662_b(width * pix, d, 0.0).func_187315_a((double)minU, (double)f8).func_181675_d();
            buffer.func_181662_b(0.0, d, 0.0).func_187315_a((double)maxU, (double)f8).func_181675_d();
            buffer.func_181662_b(0.0, d, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)f8).func_181675_d();
            buffer.func_181662_b(width * pix, d, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)f8).func_181675_d();
        }
        tess.func_78381_a();
    }
    
    public void renderChargingItem(final TileEnergyInfuser tile, final float partialTicks) {
        if (tile.func_70301_a(0) != null) {
            GlStateManager.func_179094_E();
            final ItemStack stack = tile.func_70301_a(0);
            GlStateManager.func_179109_b(0.5f, 0.7f, 0.5f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179114_b(tile.rotation + partialTicks, 0.0f, -1.0f, 0.0f);
            this.renderItem(stack);
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        RenderTileEnergyInfuser.pxl = 0.0078125f;
    }
}
