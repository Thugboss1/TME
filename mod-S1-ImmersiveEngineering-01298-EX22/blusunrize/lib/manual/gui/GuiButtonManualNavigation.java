// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.lib.manual.gui;

import net.minecraft.client.renderer.GlStateManager;
import blusunrize.lib.manual.ManualUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

public class GuiButtonManualNavigation extends GuiButton
{
    public int type;
    public GuiManual gui;
    
    public GuiButtonManualNavigation(final GuiManual gui, final int id, final int x, final int y, final int w, final int h, final int type) {
        super(id, x, y, (type >= 4) ? 10 : Math.min((type < 2) ? 16 : 10, w), (type >= 4) ? 10 : Math.min((type < 2) ? 10 : 16, h), "");
        this.gui = gui;
        this.type = type;
    }
    
    public void func_191745_a(final Minecraft mc, final int mx, final int my, final float partialTicks) {
        if (this.field_146125_m) {
            ManualUtils.bindTexture(this.gui.texture);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mx >= this.field_146128_h && mx < this.field_146128_h + this.field_146120_f && my >= this.field_146129_i && my < this.field_146129_i + this.field_146121_g);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            final int u = (this.type == 5) ? 46 : ((this.type == 4 || this.type == 6) ? 36 : (((this.type < 2) ? 0 : ((this.type < 3) ? 16 : 26)) + ((this.type > 1) ? (10 - this.field_146120_f) : ((this.type == 1) ? (16 - this.field_146120_f) : 0))));
            int v = 216 + ((this.type == 0) ? 0 : ((this.type == 1) ? 10 : ((this.type == 2) ? (16 - this.field_146121_g) : ((this.type == 3) ? 0 : ((this.type == 4 || this.type == 5) ? 10 : 0)))));
            if (this.field_146123_n) {
                v += 20;
            }
            this.func_73729_b(this.field_146128_h, this.field_146129_i, u, v, this.field_146120_f, this.field_146121_g);
            this.func_146119_b(mc, mx, my);
        }
    }
}
