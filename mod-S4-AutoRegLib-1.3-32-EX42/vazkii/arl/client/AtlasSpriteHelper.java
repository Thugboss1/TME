// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.client;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;

public final class AtlasSpriteHelper
{
    public static TextureAtlasSprite forName(final TextureMap ir, final ResourceLocation res) {
        return ir.func_174942_a(res);
    }
    
    public static void renderIconThicc(final Tessellator tess, final float maxU, final float maxV, final float minU, final float minV, final int width, final int height, final float thickness) {
        final BufferBuilder wr = tess.func_178180_c();
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        wr.func_181662_b(0.0, 0.0, 0.0).func_187315_a((double)maxU, (double)minV).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        wr.func_181662_b(1.0, 0.0, 0.0).func_187315_a((double)minU, (double)minV).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        wr.func_181662_b(1.0, 1.0, 0.0).func_187315_a((double)minU, (double)maxV).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        wr.func_181662_b(0.0, 1.0, 0.0).func_187315_a((double)maxU, (double)maxV).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        tess.func_78381_a();
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        wr.func_181662_b(0.0, 1.0, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)maxV).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        wr.func_181662_b(1.0, 1.0, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)maxV).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        wr.func_181662_b(1.0, 0.0, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)minV).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        wr.func_181662_b(0.0, 0.0, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)minV).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        tess.func_78381_a();
        final float f5 = 0.5f * (maxU - minU) / width;
        final float f6 = 0.5f * (minV - maxV) / height;
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < width; ++k) {
            final float f7 = k / (float)width;
            final float f8 = maxU + (minU - maxU) * f7 - f5;
            wr.func_181662_b((double)f7, 0.0, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)minV).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f7, 0.0, 0.0).func_187315_a((double)f8, (double)minV).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f7, 1.0, 0.0).func_187315_a((double)f8, (double)maxV).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f7, 1.0, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)maxV).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
        }
        tess.func_78381_a();
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < width; ++k) {
            final float f7 = k / (float)width;
            final float f8 = maxU + (minU - maxU) * f7 - f5;
            final float f9 = f7 + 1.0f / width;
            wr.func_181662_b((double)f9, 1.0, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)maxV).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f9, 1.0, 0.0).func_187315_a((double)f8, (double)maxV).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f9, 0.0, 0.0).func_187315_a((double)f8, (double)minV).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f9, 0.0, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)minV).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
        }
        tess.func_78381_a();
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < height; ++k) {
            final float f7 = k / (float)height;
            final float f8 = minV + (maxV - minV) * f7 - f6;
            final float f9 = f7 + 1.0f / height;
            wr.func_181662_b(0.0, (double)f9, 0.0).func_187315_a((double)maxU, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(1.0, (double)f9, 0.0).func_187315_a((double)minU, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(1.0, (double)f9, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(0.0, (double)f9, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        }
        tess.func_78381_a();
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < height; ++k) {
            final float f7 = k / (float)height;
            final float f8 = minV + (maxV - minV) * f7 - f6;
            wr.func_181662_b(1.0, (double)f7, 0.0).func_187315_a((double)minU, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(0.0, (double)f7, 0.0).func_187315_a((double)maxU, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(0.0, (double)f7, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(1.0, (double)f7, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
        }
        tess.func_78381_a();
    }
    
    public static void renderIconThicc(final TextureAtlasSprite icon, final float thickness) {
        renderIconThicc(Tessellator.func_178181_a(), icon.func_94212_f(), icon.func_94206_g(), icon.func_94209_e(), icon.func_94210_h(), icon.func_94211_a(), icon.func_94216_b(), thickness);
    }
}
