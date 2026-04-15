// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle;

import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumFacing;
import java.nio.FloatBuffer;
import java.util.Random;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.client.utils.IRenderHelper;

public enum RenderHelperImpl implements IRenderHelper
{
    INSTANCE;
    
    private static final ResourceLocation END_SKY_TEXTURE;
    private static final Random ENDFX_RANDOM;
    private static final FloatBuffer ENDFX_MODELVIEW;
    private static final FloatBuffer ENDFX_PROJECTION;
    private static final FloatBuffer ENDFX_buffer;
    
    private FloatBuffer getEndFXBuffer(final float f0, final float f1, final float f2, final float f3) {
        RenderHelperImpl.ENDFX_buffer.clear();
        RenderHelperImpl.ENDFX_buffer.put(f0).put(f1).put(f2).put(f3);
        RenderHelperImpl.ENDFX_buffer.flip();
        return RenderHelperImpl.ENDFX_buffer;
    }
    
    @Override
    public void renderEndPortalEffect(final double x, final double y, final double z, final ResourceLocation end_portal_texture, final EnumFacing... renderSides) {
        GlStateManager.func_179106_n();
        GlStateManager.func_179140_f();
        RenderHelperImpl.ENDFX_RANDOM.setSeed(31100L);
        GlStateManager.func_179111_a(2982, RenderHelperImpl.ENDFX_MODELVIEW);
        GlStateManager.func_179111_a(2983, RenderHelperImpl.ENDFX_PROJECTION);
        final double d = x * x + y * y + z * z;
        byte b;
        if (d > 36864.0) {
            b = 2;
        }
        else if (d > 25600.0) {
            b = 4;
        }
        else if (d > 16384.0) {
            b = 6;
        }
        else if (d > 9216.0) {
            b = 8;
        }
        else if (d > 4096.0) {
            b = 10;
        }
        else if (d > 1024.0) {
            b = 12;
        }
        else if (d > 576.0) {
            b = 14;
        }
        else if (d > 256.0) {
            b = 15;
        }
        else {
            b = 16;
        }
        for (int i = 0; i < b; ++i) {
            GlStateManager.func_179094_E();
            float colorFactor = 2.0f / (18 - i);
            if (i == 0) {
                Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderHelperImpl.END_SKY_TEXTURE);
                colorFactor = 0.15f;
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            }
            if (i >= 1) {
                Minecraft.func_71410_x().field_71446_o.func_110577_a(end_portal_texture);
            }
            if (i == 1) {
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
            }
            GlStateManager.func_179149_a(GlStateManager.TexGen.S, 9216);
            GlStateManager.func_179149_a(GlStateManager.TexGen.T, 9216);
            GlStateManager.func_179149_a(GlStateManager.TexGen.R, 9216);
            GlStateManager.func_179105_a(GlStateManager.TexGen.S, 9474, this.getEndFXBuffer(1.0f, 0.0f, 0.0f, 0.0f));
            GlStateManager.func_179105_a(GlStateManager.TexGen.T, 9474, this.getEndFXBuffer(0.0f, 1.0f, 0.0f, 0.0f));
            GlStateManager.func_179105_a(GlStateManager.TexGen.R, 9474, this.getEndFXBuffer(0.0f, 0.0f, 1.0f, 0.0f));
            GlStateManager.func_179087_a(GlStateManager.TexGen.S);
            GlStateManager.func_179087_a(GlStateManager.TexGen.T);
            GlStateManager.func_179087_a(GlStateManager.TexGen.R);
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179094_E();
            GlStateManager.func_179096_D();
            GlStateManager.func_179109_b(0.5f, 0.5f, 0.0f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 1.0f);
            final float RNT = (float)(i + 1);
            GlStateManager.func_179109_b(17.0f / RNT, (2.0f + RNT / 1.5f) * (Minecraft.func_71386_F() % 800000.0f / 800000.0f), 0.0f);
            GlStateManager.func_179114_b((RNT * RNT * 4321.0f + RNT * 9.0f) * 2.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179152_a(4.5f - RNT / 4.0f, 4.5f - RNT / 4.0f, 1.0f);
            GlStateManager.func_179110_a(RenderHelperImpl.ENDFX_PROJECTION);
            GlStateManager.func_179110_a(RenderHelperImpl.ENDFX_MODELVIEW);
            final Tessellator tess = Tessellator.func_178181_a();
            final BufferBuilder vb = tess.func_178180_c();
            vb.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            final float red = (RenderHelperImpl.ENDFX_RANDOM.nextFloat() * 0.5f + 0.1f) * colorFactor;
            final float green = (RenderHelperImpl.ENDFX_RANDOM.nextFloat() * 0.5f + 0.4f) * colorFactor;
            final float blue = (RenderHelperImpl.ENDFX_RANDOM.nextFloat() * 0.5f + 0.5f) * colorFactor;
            for (final EnumFacing f : renderSides) {
                if (f == EnumFacing.SOUTH) {
                    vb.func_181662_b(x, y, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y + 1.0, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x, y + 1.0, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                }
                if (f == EnumFacing.NORTH) {
                    vb.func_181662_b(x, y + 1.0, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y + 1.0, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x, y, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                }
                if (f == EnumFacing.EAST) {
                    vb.func_181662_b(x + 1.0, y + 1.0, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y + 1.0, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                }
                if (f == EnumFacing.WEST) {
                    vb.func_181662_b(x, y, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x, y, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x, y + 1.0, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x, y + 1.0, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                }
                if (f == EnumFacing.DOWN) {
                    vb.func_181662_b(x, y, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x, y, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                }
                if (f == EnumFacing.UP) {
                    vb.func_181662_b(x, y + 1.0, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y + 1.0, z + 1.0).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x + 1.0, y + 1.0, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                    vb.func_181662_b(x, y + 1.0, z).func_181666_a(red, green, blue, 1.0f).func_181675_d();
                }
            }
            tess.func_78381_a();
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n(5888);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderHelperImpl.END_SKY_TEXTURE);
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179100_b(GlStateManager.TexGen.S);
        GlStateManager.func_179100_b(GlStateManager.TexGen.T);
        GlStateManager.func_179100_b(GlStateManager.TexGen.R);
        GlStateManager.func_179145_e();
        GlStateManager.func_179127_m();
    }
    
    static {
        END_SKY_TEXTURE = new ResourceLocation("textures/environment/end_sky.png");
        ENDFX_RANDOM = new Random(31100L);
        ENDFX_MODELVIEW = GLAllocation.func_74529_h(16);
        ENDFX_PROJECTION = GLAllocation.func_74529_h(16);
        ENDFX_buffer = GLAllocation.func_74529_h(16);
    }
}
