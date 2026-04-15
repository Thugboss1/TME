// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui.elements;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.Minecraft;

public class GuiButtonState extends GuiButtonIE
{
    public boolean state;
    protected final int offsetDir;
    public int[] textOffset;
    
    public GuiButtonState(final int buttonId, final int x, final int y, final int w, final int h, final String name, final boolean state, final String texture, final int u, final int v, final int offsetDir) {
        super(buttonId, x, y, w, h, name, texture, u, v);
        this.textOffset = new int[] { 0, 0 };
        this.state = state;
        this.offsetDir = offsetDir;
        this.textOffset = new int[] { this.field_146120_f + 1, this.field_146121_g / 2 - 3 };
    }
    
    @Override
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            ClientUtils.bindTexture(this.texture);
            final FontRenderer fontrenderer = mc.field_71466_p;
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179112_b(770, 771);
            final int u = this.texU + (this.state ? ((this.offsetDir == 0) ? this.field_146120_f : ((this.offsetDir == 2) ? (-this.field_146120_f) : 0)) : 0);
            final int v = this.texV + (this.state ? ((this.offsetDir == 1) ? this.field_146121_g : ((this.offsetDir == 3) ? (-this.field_146121_g) : 0)) : 0);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, u, v, this.field_146120_f, this.field_146121_g);
            this.func_146119_b(mc, mouseX, mouseY);
            if (this.field_146126_j != null && !this.field_146126_j.isEmpty()) {
                int txtCol = 14737632;
                if (!this.field_146124_l) {
                    txtCol = 10526880;
                }
                else if (this.field_146123_n) {
                    txtCol = -557004;
                }
                this.func_73731_b(fontrenderer, this.field_146126_j, this.field_146128_h + this.textOffset[0], this.field_146129_i + this.textOffset[1], txtCol);
            }
        }
    }
    
    @Override
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        final boolean b = super.func_146116_c(mc, mouseX, mouseY);
        if (b) {
            this.state = !this.state;
        }
        return b;
    }
}
