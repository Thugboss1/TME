// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui.elements;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiButton;

public class GuiButtonItem extends GuiButton
{
    public boolean state;
    ItemStack item;
    
    public GuiButtonItem(final int buttonId, final int x, final int y, final ItemStack stack, final boolean state) {
        super(buttonId, x, y, 18, 18, "");
        this.state = state;
        this.item = stack;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            ClientUtils.bindTexture("immersiveengineering:textures/gui/hud_elements.png");
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179112_b(770, 771);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, 24 + (this.state ? 18 : 0), 128, this.field_146120_f, this.field_146121_g);
            this.func_146119_b(mc, mouseX, mouseY);
            if (!this.item.func_190926_b()) {
                this.field_73735_i = 200.0f;
                final RenderItem itemRender = mc.func_175599_af();
                itemRender.field_77023_b = 200.0f;
                FontRenderer font = this.item.func_77973_b().getFontRenderer(this.item);
                if (font == null) {
                    font = mc.field_71466_p;
                }
                itemRender.func_180450_b(this.item, this.field_146128_h + 1, this.field_146129_i + 1);
                this.field_73735_i = 0.0f;
                itemRender.field_77023_b = 0.0f;
                if (!this.state) {
                    RenderHelper.func_74519_b();
                    GlStateManager.func_179140_f();
                    GlStateManager.func_179097_i();
                    ClientUtils.drawColouredRect(this.field_146128_h + 1, this.field_146129_i + 1, 16, 16, 2000962628);
                    GlStateManager.func_179145_e();
                    GlStateManager.func_179126_j();
                }
                RenderHelper.func_74518_a();
            }
        }
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        final boolean b = super.func_146116_c(mc, mouseX, mouseY);
        if (b) {
            this.state = !this.state;
        }
        return b;
    }
}
