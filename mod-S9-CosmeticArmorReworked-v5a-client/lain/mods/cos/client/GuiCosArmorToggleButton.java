// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.client;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

public class GuiCosArmorToggleButton extends GuiButton
{
    public int state;
    
    public GuiCosArmorToggleButton(final int arg0, final int arg1, final int arg2, final int arg3, final int arg4, final String arg5) {
        super(arg0, arg1, arg2, arg3, arg4, arg5);
        this.state = 0;
    }
    
    public void func_191745_a(final Minecraft mc, final int x, final int y, final float f) {
        if (this.field_146125_m) {
            mc.func_110434_K().func_110577_a(GuiCosArmorInventory.texture);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (x >= this.field_146128_h && y >= this.field_146129_i && x < this.field_146128_h + this.field_146120_f && y < this.field_146129_i + this.field_146121_g);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179112_b(770, 771);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, 0 + 5 * this.state, 176, 5, 5);
            this.func_146119_b(mc, x, y);
        }
    }
}
