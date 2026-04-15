// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fluids.Fluid;
import io.github.phantamanta44.libnine.util.format.TextFormatUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public class FluidRenderUtils
{
    @Nullable
    public static TextureAtlasSprite prepareRender(@Nullable final FluidStack fluidStack) {
        if (fluidStack == null) {
            return null;
        }
        final Fluid fluid = fluidStack.getFluid();
        final TextureAtlasSprite sprite = Minecraft.func_71410_x().func_147117_R().func_110572_b(fluid.getStill(fluidStack).toString());
        final int colour = fluid.getColor(fluidStack);
        TextFormatUtils.setGlColour(colour, TextFormatUtils.getComponent(colour, 3));
        return sprite;
    }
    
    public static void renderFluidIntoGui(final Tessellator tess, final BufferBuilder buf, final int x, final int y, final int width, final int height, final TextureAtlasSprite sprite, final double fraction) {
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        int fluidHeight = Math.round(height * (float)Math.min(1.0, Math.max(0.0, fraction)));
        final double x2 = x + width;
        while (fluidHeight > 0) {
            buf.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            final double y2 = y + height - fluidHeight;
            final double y3 = y2 + Math.min(fluidHeight, width);
            final double u1 = sprite.func_94209_e();
            final double v1 = sprite.func_94206_g();
            final double u2 = sprite.func_94212_f();
            double v2 = sprite.func_94210_h();
            if (fluidHeight < width) {
                v2 = v1 + (v2 - v1) * (fluidHeight / (double)width);
                fluidHeight = 0;
            }
            else {
                fluidHeight -= width;
            }
            buf.func_181662_b((double)x, y2, 0.0).func_187315_a(u1, v1).func_181675_d();
            buf.func_181662_b((double)x, y3, 0.0).func_187315_a(u1, v2).func_181675_d();
            buf.func_181662_b(x2, y3, 0.0).func_187315_a(u2, v2).func_181675_d();
            buf.func_181662_b(x2, y2, 0.0).func_187315_a(u2, v1).func_181675_d();
            tess.func_78381_a();
        }
    }
    
    public static void renderFluidIntoGui(final Tessellator tess, final BufferBuilder buf, final int x, final int y, final int width, final int height, @Nullable final FluidStack fluidStack, final int capacity) {
        if (fluidStack != null && fluidStack.amount > 0) {
            final TextureAtlasSprite sprite = prepareRender(fluidStack);
            if (sprite != null) {
                renderFluidIntoGui(tess, buf, x, y, width, height, sprite, Math.max(fluidStack.amount / (double)capacity, 1.0 / height));
            }
        }
    }
    
    public static void renderFluidIntoGuiCleanly(final int x, final int y, final int width, final int height, @Nullable final FluidStack fluidStack, final int capacity) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        final Tessellator tess = Tessellator.func_178181_a();
        renderFluidIntoGui(tess, tess.func_178180_c(), x, y, width, height, fluidStack, capacity);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
