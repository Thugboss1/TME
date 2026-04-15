// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class GuiButtonBiDirectional extends GuiNpcButton
{
    public static final ResourceLocation resource;
    private int color;
    
    public GuiButtonBiDirectional(final int id, final int x, final int y, final int width, final int height, final String[] arr, final int current) {
        super(id, x, y, width, height, arr, current);
        this.color = 16777215;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        final boolean hover = mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
        final boolean hoverL = mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + 14 && mouseY < this.field_146129_i + this.field_146121_g;
        final boolean hoverR = !hoverL && mouseX >= this.field_146128_h + this.field_146120_f - 14 && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        mc.func_110434_K().func_110577_a(GuiButtonBiDirectional.resource);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, hoverL ? 40 : 20, 11, 20);
        this.func_73729_b(this.field_146128_h + this.field_146120_f - 11, this.field_146129_i, 11, ((hover && !hoverL) || hoverR) ? 40 : 20, 11, 20);
        int l = this.color;
        if (this.packedFGColour != 0) {
            l = this.packedFGColour;
        }
        else if (!this.field_146124_l) {
            l = 10526880;
        }
        else if (hover) {
            l = 16777120;
        }
        String text = "";
        final float maxWidth = (float)(this.field_146120_f - 36);
        if (mc.field_71466_p.func_78256_a(this.field_146126_j) > maxWidth) {
            for (int h = 0; h < this.field_146126_j.length(); ++h) {
                final char c = this.field_146126_j.charAt(h);
                text += c;
                if (mc.field_71466_p.func_78256_a(text) > maxWidth) {
                    break;
                }
            }
            text += "...";
        }
        else {
            text = this.field_146126_j;
        }
        if (hover) {
            text = "§n" + text;
        }
        this.func_73732_a(mc.field_71466_p, text, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, l);
    }
    
    @Override
    public boolean func_146116_c(final Minecraft minecraft, final int mouseX, final int mouseY) {
        int value = this.getValue();
        final boolean bo = super.func_146116_c(minecraft, mouseX, mouseY);
        if (bo && this.display != null && this.display.length != 0) {
            final boolean hoverL = mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + 14 && mouseY < this.field_146129_i + this.field_146121_g;
            final boolean hoverR = !hoverL && mouseX >= this.field_146128_h + 14 && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
            if (hoverR) {
                value = (value + 1) % this.display.length;
            }
            if (hoverL) {
                if (value <= 0) {
                    value = this.display.length;
                }
                --value;
            }
            this.setDisplay(value);
        }
        return bo;
    }
    
    static {
        resource = new ResourceLocation("customnpcs:textures/gui/arrowbuttons.png");
    }
}
