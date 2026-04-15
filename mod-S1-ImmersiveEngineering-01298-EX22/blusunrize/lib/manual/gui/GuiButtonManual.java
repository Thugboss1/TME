// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.lib.manual.gui;

import net.minecraft.client.renderer.GlStateManager;
import blusunrize.lib.manual.ManualUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

public class GuiButtonManual extends GuiButton
{
    public GuiManual gui;
    public int[] colour;
    public int[] textColour;
    
    public GuiButtonManual(final GuiManual gui, final int id, final int x, final int y, final int w, final int h, final String text) {
        super(id, x, y, w, h, text);
        this.colour = new int[] { 855638016, 868974386 };
        this.textColour = new int[] { -2039584, -96 };
        this.gui = gui;
    }
    
    public GuiButtonManual setColour(final int normal, final int hovered) {
        this.colour = new int[] { normal, hovered };
        return this;
    }
    
    public GuiButtonManual setTextColour(final int normal, final int hovered) {
        this.textColour = new int[] { normal, hovered };
        return this;
    }
    
    public void func_191745_a(final Minecraft mc, final int mx, final int my, final float partialTicks) {
        if (this.field_146125_m) {
            ManualUtils.bindTexture(this.gui.texture);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mx >= this.field_146128_h && mx < this.field_146128_h + this.field_146120_f && my >= this.field_146129_i && my < this.field_146129_i + this.field_146121_g);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            final int col = this.colour[this.field_146123_n];
            this.func_73733_a(this.field_146128_h, this.field_146129_i, this.field_146128_h + this.field_146120_f, this.field_146129_i + this.field_146121_g, col, col);
            final int txtCol = this.textColour[this.field_146123_n];
            final boolean uni = this.gui.manual.fontRenderer.func_82883_a();
            this.gui.manual.fontRenderer.func_78264_a(true);
            final int sw = this.gui.manual.fontRenderer.func_78256_a(this.field_146126_j);
            this.gui.manual.fontRenderer.func_78276_b(this.field_146126_j, this.field_146128_h + this.field_146120_f / 2 - sw / 2, this.field_146129_i + this.field_146121_g / 2 - this.gui.manual.fontRenderer.field_78288_b / 2, txtCol);
            this.gui.manual.fontRenderer.func_78264_a(uni);
            this.func_146119_b(mc, mx, my);
        }
    }
}
