// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui.impl;

import net.minecraft.util.math.MathHelper;
import org.lwjgl.util.glu.Project;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.util.text.TextFormatting;
import com.zeitheron.hammercore.api.APILoader;
import com.zeitheron.hammercore.api.RequiredDeps;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiScreen;

public class GuiMissingApis extends GuiScreen
{
    private int panoramaTimer;
    private static final ResourceLocation[] TITLE_PANORAMA_PATHS;
    private ResourceLocation backgroundTexture;
    private DynamicTexture viewportTexture;
    
    public void func_73866_w_() {
        this.viewportTexture = new DynamicTexture(256, 256);
        this.backgroundTexture = this.field_146297_k.func_110434_K().func_110578_a("background", this.viewportTexture);
        super.func_73866_w_();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        GlStateManager.func_179118_c();
        this.renderSkybox(mouseX, mouseY, partialTicks);
        GlStateManager.func_179141_d();
        final String str = "Hammer Core Found Missing Dependencies!";
        this.field_146289_q.func_175065_a(str, (float)((this.field_146294_l - this.field_146289_q.func_78256_a(str)) / 2), 24.0f, 0, false);
        final Map<String, String> allRequired = RequiredDeps.getAllMissingDeps();
        int currY = 24;
        for (final String api : allRequired.keySet()) {
            currY += 12;
            final String currentVersion = APILoader.getApiVersion(api);
            final String version = allRequired.get(api);
            final String str2 = TextFormatting.WHITE + api + TextFormatting.RESET + "; " + ((version != null) ? ("Minimal version: " + version + ".") : "Any version.") + ((currentVersion != null) ? (" Current version: " + currentVersion + ".") : "");
            this.field_146289_q.func_175065_a(str2, (float)((this.field_146294_l - this.field_146289_q.func_78256_a(str2)) / 2), (float)currY, 0, false);
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    public void func_73876_c() {
        ++this.panoramaTimer;
    }
    
    private void rotateAndBlurSkybox(final float partialTicks) {
        this.field_146297_k.func_110434_K().func_110577_a(this.backgroundTexture);
        GlStateManager.func_187421_b(3553, 10241, 9729);
        GlStateManager.func_187421_b(3553, 10240, 9729);
        GlStateManager.func_187443_a(3553, 0, 0, 0, 0, 0, 256, 256);
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179135_a(true, true, true, false);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        GlStateManager.func_179118_c();
        final int i = 3;
        for (int j = 0; j < 3; ++j) {
            final float f = 1.0f / (j + 1);
            final int k = this.field_146294_l;
            final int l = this.field_146295_m;
            final float f2 = (j - 1) / 256.0f;
            vertexbuffer.func_181662_b((double)k, (double)l, (double)this.field_73735_i).func_187315_a((double)(0.0f + f2), 1.0).func_181666_a(1.0f, 1.0f, 1.0f, f).func_181675_d();
            vertexbuffer.func_181662_b((double)k, 0.0, (double)this.field_73735_i).func_187315_a((double)(1.0f + f2), 1.0).func_181666_a(1.0f, 1.0f, 1.0f, f).func_181675_d();
            vertexbuffer.func_181662_b(0.0, 0.0, (double)this.field_73735_i).func_187315_a((double)(1.0f + f2), 0.0).func_181666_a(1.0f, 1.0f, 1.0f, f).func_181675_d();
            vertexbuffer.func_181662_b(0.0, (double)l, (double)this.field_73735_i).func_187315_a((double)(0.0f + f2), 0.0).func_181666_a(1.0f, 1.0f, 1.0f, f).func_181675_d();
        }
        tessellator.func_78381_a();
        GlStateManager.func_179141_d();
        GlStateManager.func_179135_a(true, true, true, true);
    }
    
    private void renderSkybox(final int mouseX, final int mouseY, final float partialTicks) {
        this.field_146297_k.func_147110_a().func_147609_e();
        GlStateManager.func_179083_b(0, 0, 256, 256);
        this.drawPanorama(mouseX, mouseY, partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.rotateAndBlurSkybox(partialTicks);
        this.field_146297_k.func_147110_a().func_147610_a(true);
        GlStateManager.func_179083_b(0, 0, this.field_146297_k.field_71443_c, this.field_146297_k.field_71440_d);
        final float f = 120.0f / ((this.field_146294_l > this.field_146295_m) ? this.field_146294_l : this.field_146295_m);
        final float f2 = this.field_146295_m * f / 256.0f;
        final float f3 = this.field_146294_l * f / 256.0f;
        final int i = this.field_146294_l;
        final int j = this.field_146295_m;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        vertexbuffer.func_181662_b(0.0, (double)j, (double)this.field_73735_i).func_187315_a((double)(0.5f - f2), (double)(0.5f + f3)).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        vertexbuffer.func_181662_b((double)i, (double)j, (double)this.field_73735_i).func_187315_a((double)(0.5f - f2), (double)(0.5f - f3)).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        vertexbuffer.func_181662_b((double)i, 0.0, (double)this.field_73735_i).func_187315_a((double)(0.5f + f2), (double)(0.5f - f3)).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        vertexbuffer.func_181662_b(0.0, 0.0, (double)this.field_73735_i).func_187315_a((double)(0.5f + f2), (double)(0.5f + f3)).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        tessellator.func_78381_a();
    }
    
    private void drawPanorama(final int mouseX, final int mouseY, final float partialTicks) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        GlStateManager.func_179128_n(5889);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        Project.gluPerspective(120.0f, 1.0f, 0.05f, 10.0f);
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179129_p();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        final int i = 8;
        for (int j = 0; j < 64; ++j) {
            GlStateManager.func_179094_E();
            final float f = (j % 8 / 8.0f - 0.5f) / 64.0f;
            final float f2 = (j / 8 / 8.0f - 0.5f) / 64.0f;
            final float f3 = 0.0f;
            GlStateManager.func_179109_b(f, f2, 0.0f);
            GlStateManager.func_179114_b(MathHelper.func_76126_a((this.panoramaTimer + partialTicks) / 400.0f) * 25.0f + 20.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(-(this.panoramaTimer + partialTicks) * 0.1f, 0.0f, 1.0f, 0.0f);
            for (int k = 0; k < 6; ++k) {
                GlStateManager.func_179094_E();
                if (k == 1) {
                    GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                }
                if (k == 2) {
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                }
                if (k == 3) {
                    GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                }
                if (k == 4) {
                    GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                }
                if (k == 5) {
                    GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
                }
                this.field_146297_k.func_110434_K().func_110577_a(GuiMissingApis.TITLE_PANORAMA_PATHS[k]);
                vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                final int l = 255 / (j + 1);
                final float f4 = 0.0f;
                vertexbuffer.func_181662_b(-1.0, -1.0, 1.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                vertexbuffer.func_181662_b(1.0, -1.0, 1.0).func_187315_a(1.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                vertexbuffer.func_181662_b(1.0, 1.0, 1.0).func_187315_a(1.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                vertexbuffer.func_181662_b(-1.0, 1.0, 1.0).func_187315_a(0.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                tessellator.func_78381_a();
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179121_F();
            GlStateManager.func_179135_a(true, true, true, false);
        }
        vertexbuffer.func_178969_c(0.0, 0.0, 0.0);
        GlStateManager.func_179135_a(true, true, true, true);
        GlStateManager.func_179128_n(5889);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179121_F();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179089_o();
        GlStateManager.func_179126_j();
    }
    
    static {
        TITLE_PANORAMA_PATHS = new ResourceLocation[] { new ResourceLocation("textures/gui/title/background/panorama_0.png"), new ResourceLocation("textures/gui/title/background/panorama_1.png"), new ResourceLocation("textures/gui/title/background/panorama_2.png"), new ResourceLocation("textures/gui/title/background/panorama_3.png"), new ResourceLocation("textures/gui/title/background/panorama_4.png"), new ResourceLocation("textures/gui/title/background/panorama_5.png") };
    }
}
