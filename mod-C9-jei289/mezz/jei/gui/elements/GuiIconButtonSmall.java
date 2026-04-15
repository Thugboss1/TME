// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.elements;

import mezz.jei.gui.GuiHelper;
import mezz.jei.Internal;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.client.gui.GuiButton;

public class GuiIconButtonSmall extends GuiButton
{
    private final IDrawable icon;
    
    public GuiIconButtonSmall(final int buttonId, final int x, final int y, final int widthIn, final int heightIn, final IDrawable icon) {
        super(buttonId, x, y, widthIn, heightIn, "");
        this.icon = icon;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179141_d();
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final int k = this.func_146114_a(this.field_146123_n);
            final GuiHelper guiHelper = Internal.getHelpers().getGuiHelper();
            final DrawableNineSliceTexture texture = guiHelper.getButtonForState(k);
            texture.draw(mc, this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g);
            this.func_146119_b(mc, mouseX, mouseY);
            int color = 14737632;
            if (!this.field_146124_l) {
                color = 10526880;
            }
            else if (this.field_146123_n) {
                color = 16777120;
            }
            color |= 0xFF000000;
            final float red = (color >> 16 & 0xFF) / 255.0f;
            final float blue = (color >> 8 & 0xFF) / 255.0f;
            final float green = (color & 0xFF) / 255.0f;
            final float alpha = (color >> 24 & 0xFF) / 255.0f;
            GlStateManager.func_179131_c(red, blue, green, alpha);
            final double xOffset = this.field_146128_h + (this.field_146121_g - this.icon.getWidth()) / 2.0;
            final double yOffset = this.field_146129_i + (this.field_146120_f - this.icon.getHeight()) / 2.0;
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(xOffset, yOffset, 0.0);
            this.icon.draw(mc);
            GlStateManager.func_179121_F();
        }
    }
}
