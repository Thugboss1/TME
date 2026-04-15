// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui.elements;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

public class GuiButtonIE extends GuiButton
{
    protected final String texture;
    protected final int texU;
    protected final int texV;
    int[] hoverOffset;
    
    public GuiButtonIE(final int buttonId, final int x, final int y, final int w, final int h, final String name, final String texture, final int u, final int v) {
        super(buttonId, x, y, w, h, name);
        this.texture = texture;
        this.texU = u;
        this.texV = v;
    }
    
    public GuiButtonIE setHoverOffset(final int x, final int y) {
        this.hoverOffset = new int[] { x, y };
        return this;
    }
    
    public boolean canClick(final Minecraft mc, final int mouseX, final int mouseY) {
        return this.field_146124_l && this.field_146125_m && mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        return this.canClick(mc, mouseX, mouseY);
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            ClientUtils.bindTexture(this.texture);
            final FontRenderer fontrenderer = mc.field_71466_p;
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = this.canClick(mc, mouseX, mouseY);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179112_b(770, 771);
            if (this.hoverOffset != null && this.field_146123_n) {
                this.func_73729_b(this.field_146128_h, this.field_146129_i, this.texU + this.hoverOffset[0], this.texV + this.hoverOffset[1], this.field_146120_f, this.field_146121_g);
            }
            else {
                this.func_73729_b(this.field_146128_h, this.field_146129_i, this.texU, this.texV, this.field_146120_f, this.field_146121_g);
            }
            this.func_146119_b(mc, mouseX, mouseY);
            if (this.field_146126_j != null && !this.field_146126_j.isEmpty()) {
                int txtCol = 14737632;
                if (!this.field_146124_l) {
                    txtCol = 10526880;
                }
                else if (this.field_146123_n) {
                    txtCol = -557004;
                }
                this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, txtCol);
            }
        }
    }
}
