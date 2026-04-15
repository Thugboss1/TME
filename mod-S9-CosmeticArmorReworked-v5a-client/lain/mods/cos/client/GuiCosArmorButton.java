// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.client;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

public class GuiCosArmorButton extends GuiButton
{
    public GuiCosArmorButton(final int arg0, final int arg1, final int arg2, final int arg3, final int arg4, final String arg5) {
        super(arg0, arg1, arg2, arg3, arg4, arg5);
    }
    
    public void func_191745_a(final Minecraft mc, final int x, final int y, final float f) {
        if (this.field_146125_m) {
            final FontRenderer fontrenderer = mc.field_71466_p;
            mc.func_110434_K().func_110577_a(GuiCosArmorInventory.texture);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (x >= this.field_146128_h && y >= this.field_146129_i && x < this.field_146128_h + this.field_146120_f && y < this.field_146129_i + this.field_146121_g);
            final int state = this.func_146114_a(this.field_146123_n);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179112_b(770, 771);
            if (state == 1) {
                this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 166, 10, 10);
            }
            else {
                this.func_73729_b(this.field_146128_h, this.field_146129_i, 10, 166, 10, 10);
                this.func_73732_a(fontrenderer, I18n.func_135052_a(this.field_146126_j, new Object[0]), this.field_146128_h + 5, this.field_146129_i + this.field_146121_g, 16777215);
            }
            this.func_146119_b(mc, x, y);
        }
    }
}
