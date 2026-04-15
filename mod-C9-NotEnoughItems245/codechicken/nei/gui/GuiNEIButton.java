// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.gui;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiButton;

public class GuiNEIButton extends GuiButton
{
    protected static final ResourceLocation GUI_TEX;
    
    public GuiNEIButton(final int buttonId, final int x, final int y, final int width, final int height, final String text) {
        super(buttonId, x, y, width, height, text);
    }
    
    public void func_191745_a(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        final FontRenderer fontrenderer = minecraft.field_71466_p;
        TextureUtils.changeTexture(GuiNEIButton.GUI_TEX);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final boolean flag = mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
        final int k = this.func_146114_a(flag);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 46 + k * 20, this.field_146120_f / 2, this.field_146121_g / 2);
        this.func_73729_b(this.field_146128_h + this.field_146120_f / 2, this.field_146129_i, 200 - this.field_146120_f / 2, 46 + k * 20, this.field_146120_f / 2, this.field_146121_g / 2);
        this.func_73729_b(this.field_146128_h, this.field_146129_i + this.field_146121_g / 2, 0, 46 + k * 20 + 20 - this.field_146121_g / 2, this.field_146120_f / 2, this.field_146121_g / 2);
        this.func_73729_b(this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + this.field_146121_g / 2, 200 - this.field_146120_f / 2, 46 + k * 20 + 20 - this.field_146121_g / 2, this.field_146120_f / 2, this.field_146121_g / 2);
        this.func_146119_b(minecraft, mouseX, mouseY);
        if (!this.field_146124_l) {
            this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, -6250336);
        }
        else if (flag) {
            this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, 16777120);
        }
        else {
            this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, 14737632);
        }
    }
    
    static {
        GUI_TEX = new ResourceLocation("textures/gui/widgets.png");
    }
}
