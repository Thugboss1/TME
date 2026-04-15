// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui.elements;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.config.GuiSlider;

public class GuiSliderIE extends GuiSlider
{
    public GuiSliderIE(final int buttonId, final int x, final int y, final int width, final String name, final float value) {
        super(buttonId, x, y, width, 8, name + " ", "%", 0.0, 100.0, (double)(100.0f * value), false, true);
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            ClientUtils.bindTexture("immersiveengineering:textures/gui/hud_elements.png");
            final FontRenderer fontrenderer = mc.field_71466_p;
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179112_b(770, 771);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, 8, 128, 4, this.field_146121_g);
            this.func_73729_b(this.field_146128_h + this.field_146120_f - 4, this.field_146129_i, 16, 128, 4, this.field_146121_g);
            for (int i = 0; i < this.field_146120_f - 8; i += 2) {
                this.func_73729_b(this.field_146128_h + 4 + i, this.field_146129_i, 13, 128, 2, this.field_146121_g);
            }
            this.func_146119_b(mc, mouseX, mouseY);
            int j = 14737632;
            if (!this.field_146124_l) {
                j = 10526880;
            }
            else if (this.field_146123_n) {
                j = 16777120;
            }
            this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i - 10 + this.field_146121_g / 2 - 3, j);
        }
    }
    
    protected void func_146119_b(final Minecraft par1Minecraft, final int par2, final int par3) {
        if (this.field_146125_m) {
            if (this.dragging) {
                this.sliderValue = (par2 - (this.field_146128_h + 4)) / (float)(this.field_146120_f - 8);
                this.updateSlider();
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_73729_b(this.field_146128_h + 2 + (int)(this.sliderValue * (float)(this.field_146120_f - 2)) - 2, this.field_146129_i, 20, 128, 4, 8);
        }
    }
}
