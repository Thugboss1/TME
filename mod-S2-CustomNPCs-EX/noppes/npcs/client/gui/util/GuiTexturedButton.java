// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;

public class GuiTexturedButton extends GuiNpcButton
{
    private Icon[] icons;
    
    public GuiTexturedButton(final int id, final int x, final int y, final int width, final int height, final String text) {
        super(id, x, y, text);
        this.icons = new Icon[3];
        this.field_146120_f = width;
        this.field_146121_g = height;
    }
    
    public void setIcon(final int index, final Icon icon) {
        this.icons[index] = icon;
    }
    
    public void setIdleIcon(final Icon icon) {
        this.setIcon(1, icon);
    }
    
    public void setRolloverIcon(final Icon icon) {
        this.setIcon(2, icon);
    }
    
    public void setDisabledIcon(final Icon icon) {
        this.setIcon(0, icon);
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            final FontRenderer fontrenderer = mc.field_71466_p;
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final int i = this.func_146114_a(this.field_146123_n);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            final Icon icon = this.icons[i];
            if (icon != null) {
                icon.draw(this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g);
            }
            this.func_146119_b(mc, mouseX, mouseY);
            int j = 14737632;
            if (this.packedFGColour != 0) {
                j = this.packedFGColour;
            }
            else if (!this.field_146124_l) {
                j = 10526880;
            }
            else if (this.field_146123_n) {
                j = 16777120;
            }
            this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, j);
        }
    }
}
