// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.layer;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.BufferBuilder;

public class LayerEyes extends LayerInterface
{
    private BufferBuilder tessellator;
    
    public LayerEyes(final RenderLiving render) {
        super(render);
    }
    
    @Override
    public void render(final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
        if (!this.playerdata.eyes.isEnabled()) {
            return;
        }
        GlStateManager.func_179094_E();
        this.model.field_78116_c.func_78794_c(0.0625f);
        GlStateManager.func_179152_a(par7, par7, -par7);
        GlStateManager.func_179109_b(0.0f, (float)(((this.playerdata.eyes.type == 1) ? 1 : 2) - this.playerdata.eyes.eyePos), 0.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179089_o();
        GlStateManager.func_179118_c();
        GlStateManager.func_179132_a(false);
        final int i = this.npc.func_70070_b();
        final int j = i % 65536;
        final int k = i / 65536;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)j, (float)k);
        Minecraft.func_71410_x().field_71460_t.func_191514_d(true);
        (this.tessellator = Tessellator.func_178181_a().func_178180_c()).func_181668_a(7, DefaultVertexFormats.field_181706_f);
        this.drawLeft();
        this.drawRight();
        this.drawBrows();
        Tessellator.func_178181_a().func_78381_a();
        Minecraft.func_71410_x().field_71460_t.func_191514_d(false);
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179084_k();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179141_d();
        GlStateManager.func_179129_p();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        GlStateManager.func_179098_w();
    }
    
    private void drawLeft() {
        if (this.playerdata.eyes.pattern == 2) {
            return;
        }
        this.drawRect(3.0, -5.0, 1.0, -4.0, 16185078, 4.01);
        this.drawRect(2.0, -5.0, 1.0, -4.0, this.playerdata.eyes.color, 4.011);
        if (this.playerdata.eyes.glint && this.npc.func_70089_S()) {
            this.drawRect(1.5, -4.9, 1.9, -4.5, -1, 4.012);
        }
        if (this.playerdata.eyes.type == 1) {
            this.drawRect(3.0, -4.0, 1.0, -3.0, 16777215, 4.01);
            this.drawRect(2.0, -4.0, 1.0, -3.0, this.playerdata.eyes.color, 4.011);
        }
    }
    
    private void drawRight() {
        if (this.playerdata.eyes.pattern == 1) {
            return;
        }
        this.drawRect(-3.0, -5.0, -1.0, -4.0, 16185078, 4.01);
        this.drawRect(-2.0, -5.0, -1.0, -4.0, this.playerdata.eyes.color, 4.011);
        if (this.playerdata.eyes.glint && this.npc.func_70089_S()) {
            this.drawRect(-1.5, -4.9, -1.1, -4.5, -1, 4.012);
        }
        if (this.playerdata.eyes.type == 1) {
            this.drawRect(-3.0, -4.0, -1.0, -3.0, 16777215, 4.01);
            this.drawRect(-2.0, -4.0, -1.0, -3.0, this.playerdata.eyes.color, 4.011);
        }
    }
    
    private void drawBrows() {
        float offsetY = 0.0f;
        if (this.playerdata.eyes.blinkStart > 0L && this.npc.func_70089_S() && this.npc.field_70725_aQ == 0) {
            float f = (System.currentTimeMillis() - this.playerdata.eyes.blinkStart) / 150.0f;
            if (f > 1.0f) {
                f = 2.0f - f;
            }
            if (f < 0.0f) {
                this.playerdata.eyes.blinkStart = 0L;
                f = 0.0f;
            }
            offsetY = ((this.playerdata.eyes.type == 1) ? 2 : 1) * f;
            this.drawRect(-3.0, -5.0, -1.0, -5.0f + offsetY, this.playerdata.eyes.skinColor, 4.013);
            this.drawRect(3.0, -5.0, 1.0, -5.0f + offsetY, this.playerdata.eyes.skinColor, 4.013);
        }
        if (this.playerdata.eyes.browThickness > 0) {
            final float thickness = this.playerdata.eyes.browThickness / 10.0f;
            this.drawRect(-3.0, -5.0f + offsetY, -1.0, -5.0f - thickness + offsetY, this.playerdata.eyes.browColor, 4.014);
            this.drawRect(1.0, -5.0f + offsetY, 3.0, -5.0f - thickness + offsetY, this.playerdata.eyes.browColor, 4.014);
        }
    }
    
    public void drawRect(double x, double y, double x2, double y2, final int color, final double z) {
        if (x < x2) {
            final double j1 = x;
            x = x2;
            x2 = j1;
        }
        if (y < y2) {
            final double j1 = y;
            y = y2;
            y2 = j1;
        }
        final float f1 = (color >> 16 & 0xFF) / 255.0f;
        final float f2 = (color >> 8 & 0xFF) / 255.0f;
        final float f3 = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.tessellator.func_181662_b(x, y, z).func_181666_a(f1, f2, f3, 1.0f).func_181675_d();
        this.tessellator.func_181662_b(x, y2, z).func_181666_a(f1, f2, f3, 1.0f).func_181675_d();
        this.tessellator.func_181662_b(x2, y2, z).func_181666_a(f1, f2, f3, 1.0f).func_181675_d();
        this.tessellator.func_181662_b(x2, y, z).func_181666_a(f1, f2, f3, 1.0f).func_181675_d();
    }
    
    @Override
    public void rotate(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6) {
    }
}
