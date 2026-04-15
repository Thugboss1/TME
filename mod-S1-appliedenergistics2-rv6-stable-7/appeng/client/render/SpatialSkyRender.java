// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GLAllocation;
import java.util.Random;
import net.minecraftforge.client.IRenderHandler;

public class SpatialSkyRender extends IRenderHandler
{
    private static final SpatialSkyRender INSTANCE;
    private final Random random;
    private final int dspList;
    private long cycle;
    
    public SpatialSkyRender() {
        this.random = new Random();
        this.cycle = 0L;
        this.dspList = GLAllocation.func_74526_a(1);
    }
    
    public static IRenderHandler getInstance() {
        return SpatialSkyRender.INSTANCE;
    }
    
    public void render(final float partialTicks, final WorldClient world, final Minecraft mc) {
        final long now = System.currentTimeMillis();
        if (now - this.cycle > 2000L) {
            this.cycle = now;
            GlStateManager.func_187423_f(this.dspList, 4864);
            this.renderTwinkles();
            GlStateManager.func_187415_K();
        }
        float fade = (float)(now - this.cycle);
        fade /= 1000.0f;
        fade = 0.15f * (1.0f - Math.abs((fade - 1.0f) * (fade - 1.0f)));
        GlStateManager.func_179106_n();
        GlStateManager.func_179118_c();
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder VertexBuffer = tessellator.func_178180_c();
        for (int i = 0; i < 6; ++i) {
            GlStateManager.func_179094_E();
            if (i == 1) {
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            }
            if (i == 2) {
                GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
            }
            if (i == 3) {
                GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            }
            if (i == 4) {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
            }
            if (i == 5) {
                GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, 1.0f);
            }
            GlStateManager.func_179090_x();
            VertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
            VertexBuffer.func_181662_b(-100.0, -100.0, -100.0).func_181675_d();
            VertexBuffer.func_181662_b(-100.0, -100.0, 100.0).func_181675_d();
            VertexBuffer.func_181662_b(100.0, -100.0, 100.0).func_181675_d();
            VertexBuffer.func_181662_b(100.0, -100.0, -100.0).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179098_w();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179132_a(true);
        if (fade > 0.0f) {
            GlStateManager.func_179106_n();
            GlStateManager.func_179118_c();
            GlStateManager.func_179147_l();
            GlStateManager.func_179090_x();
            GlStateManager.func_179132_a(false);
            OpenGlHelper.func_148821_a(770, 771, 1, 0);
            RenderHelper.func_74518_a();
            GlStateManager.func_179131_c(fade, fade, fade, 1.0f);
            GlStateManager.func_179148_o(this.dspList);
        }
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179147_l();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
        GlStateManager.func_179127_m();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    private void renderTwinkles() {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder VertexBuffer = tessellator.func_178180_c();
        VertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        for (int i = 0; i < 50; ++i) {
            double iX = this.random.nextFloat() * 2.0f - 1.0f;
            double iY = this.random.nextFloat() * 2.0f - 1.0f;
            double iZ = this.random.nextFloat() * 2.0f - 1.0f;
            final double d3 = 0.05f + this.random.nextFloat() * 0.1f;
            double dist = iX * iX + iY * iY + iZ * iZ;
            if (dist < 1.0 && dist > 0.01) {
                dist = 1.0 / Math.sqrt(dist);
                iX *= dist;
                iY *= dist;
                iZ *= dist;
                final double x = iX * 100.0;
                final double y = iY * 100.0;
                final double z = iZ * 100.0;
                final double d4 = Math.atan2(iX, iZ);
                final double d5 = Math.sin(d4);
                final double d6 = Math.cos(d4);
                final double d7 = Math.atan2(Math.sqrt(iX * iX + iZ * iZ), iY);
                final double d8 = Math.sin(d7);
                final double d9 = Math.cos(d7);
                final double d10 = this.random.nextDouble() * 3.141592653589793 * 2.0;
                final double d11 = Math.sin(d10);
                final double d12 = Math.cos(d10);
                for (int j = 0; j < 4; ++j) {
                    final double d13 = 0.0;
                    final double d14 = ((j & 0x2) - 1) * d3;
                    final double d15 = ((j + 1 & 0x2) - 1) * d3;
                    final double d16 = d14 * d12 - d15 * d11;
                    final double d17 = d15 * d12 + d14 * d11;
                    final double d18 = d16 * d8 + 0.0 * d9;
                    final double d19 = 0.0 * d8 - d16 * d9;
                    final double d20 = d19 * d5 - d17 * d6;
                    final double d21 = d17 * d5 + d19 * d6;
                    VertexBuffer.func_181662_b(x + d20, y + d18, z + d21).func_181675_d();
                }
            }
        }
        tessellator.func_78381_a();
    }
    
    static {
        INSTANCE = new SpatialSkyRender();
    }
}
