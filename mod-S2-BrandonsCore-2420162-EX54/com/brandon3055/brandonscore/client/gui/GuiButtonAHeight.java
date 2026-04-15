// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

public class GuiButtonAHeight extends GuiButton
{
    public GuiButtonAHeight(final int id, final int xPos, final int yPos, final int width, final int hight, final String displayString) {
        super(id, xPos, yPos, width, hight, displayString);
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            final FontRenderer fontrenderer = mc.field_71466_p;
            mc.func_110434_K().func_110577_a(GuiButtonAHeight.field_146122_a);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final int k = this.func_146114_a(this.field_146123_n);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 46 + k * 20, this.field_146120_f % 2 + this.field_146120_f / 2, this.field_146121_g);
            this.func_73729_b(this.field_146120_f % 2 + this.field_146128_h + this.field_146120_f / 2, this.field_146129_i, 200 - this.field_146120_f / 2, 46 + k * 20, this.field_146120_f / 2, this.field_146121_g);
            if (this.field_146121_g < 20) {
                this.func_73729_b(this.field_146128_h, this.field_146129_i + 3, 0, 46 + k * 20 + 20 - this.field_146121_g + 3, this.field_146120_f % 2 + this.field_146120_f / 2, this.field_146121_g - 3);
                this.func_73729_b(this.field_146120_f % 2 + this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + 3, 200 - this.field_146120_f / 2, 46 + k * 20 + 20 - this.field_146121_g + 3, this.field_146120_f / 2, this.field_146121_g - 3);
            }
            this.func_146119_b(mc, mouseX, mouseY);
            int l = 14737632;
            if (this.packedFGColour != 0) {
                l = this.packedFGColour;
            }
            else if (!this.field_146124_l) {
                l = 10526880;
            }
            else if (this.field_146123_n) {
                l = 16777120;
            }
            this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, l);
        }
    }
}
