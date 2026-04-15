// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.screens;

import net.minecraft.client.gui.Gui;
import de.keksuccino.konkrete.rendering.animation.AnimationRenderer;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiScreen;

public class SimpleLoadingScreen extends GuiScreen
{
    private static ResourceLocation MOJANG_LOGO_TEXTURE;
    private final Minecraft mc;
    private LoadingAnimationRenderer loading;
    private String status;
    
    public SimpleLoadingScreen(final Minecraft mc) {
        this.loading = new LoadingAnimationRenderer("keksuccino/animations/loading", 15, true, 0, 0, 16, 16, "konkrete", null);
        this.status = "";
        this.mc = mc;
    }
    
    public void func_73863_a(final int p_render_1_, final int p_render_2_, final float p_render_3_) {
        this.mc.func_110434_K().func_110577_a(RenderUtils.getWhiteImageResource());
        this.func_73729_b(0, 0, this.field_146294_l, this.field_146295_m, this.field_146294_l, this.field_146295_m);
        final int k1 = (this.field_146294_l - 256) / 2;
        final int i1 = (this.field_146295_m - 256) / 2;
        this.mc.func_110434_K().func_110577_a(SimpleLoadingScreen.MOJANG_LOGO_TEXTURE);
        this.func_73729_b(k1, i1, 0, 0, 256, 256);
        this.loading.setPosX(this.field_146294_l / 2 - this.loading.getWidth() / 2);
        this.loading.setPosY(this.field_146295_m - 80);
        GlStateManager.func_179131_c(0.0f, 0.733f, 1.0f, 1.0f);
        this.loading.render();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.drawStatus(this.status, this.field_146294_l / 2, this.loading.getPosY() + this.loading.getHeight() + 20);
        super.func_73863_a(p_render_1_, p_render_2_, p_render_3_);
    }
    
    public void setStatusText(final String status) {
        this.status = status;
    }
    
    public void drawStatus(final String text, final int width, final int height) {
        this.mc.field_71466_p.func_175065_a(text, (float)(width - Minecraft.func_71410_x().field_71466_p.func_78256_a(text) / 2), (float)height, 14821431, false);
    }
    
    public void setLoadingAnimationColor(final String hex) {
        this.loading.setHexColor(hex);
    }
    
    static {
        SimpleLoadingScreen.MOJANG_LOGO_TEXTURE = new ResourceLocation("textures/gui/title/mojang.png");
    }
    
    private static class LoadingAnimationRenderer extends AnimationRenderer
    {
        private String hex;
        
        public LoadingAnimationRenderer(final String resourceDir, final int fps, final boolean loop, final int posX, final int posY, final int width, final int height, final String modid, final String hex) {
            super(resourceDir, fps, loop, posX, posY, width, height, modid);
            this.hex = "#E22837";
            if (hex != null) {
                this.hex = hex;
            }
        }
        
        @Override
        protected void renderFrame() {
            int h = this.getHeight();
            int w = this.getWidth();
            int x2 = this.getPosX();
            int y2 = this.getPosY();
            if (this.isStretchedToStreensize()) {
                h = Minecraft.func_71410_x().field_71462_r.field_146295_m;
                w = Minecraft.func_71410_x().field_71462_r.field_146294_l;
                x2 = 0;
                y2 = 0;
            }
            Minecraft.func_71410_x().func_110434_K().func_110577_a((ResourceLocation)this.resources.get(this.currentFrame()));
            GlStateManager.func_179147_l();
            final float[] colorf = RenderUtils.getColorFromHexString(this.hex).getComponents(new float[4]);
            if (colorf != null) {
                GlStateManager.func_179131_c(colorf[0], colorf[1], colorf[2], colorf[3]);
            }
            else {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.0f);
            }
            Gui.func_146110_a(x2, y2, 0.0f, 0.0f, w, h, (float)w, (float)h);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179084_k();
        }
        
        public void setHexColor(final String hex) {
            if (hex == null) {
                this.hex = "#E22837";
            }
            else {
                this.hex = hex;
            }
        }
    }
}
