// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.gui.component;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiButton;

public class ButtonSpinner extends GuiButton
{
    protected static final ResourceLocation TEXTURE;
    
    public ButtonSpinner(final int id, final int x, final int y, final int width) {
        super(id, x, y, width, 10, "");
    }
    
    public void onDecrement() {
    }
    
    public void onIncrement() {
    }
    
    public String getLabel() {
        return "";
    }
    
    public String getDisplayedValue() {
        return "";
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (this.field_146124_l && this.field_146125_m) {
            if (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + 10 && mouseY < this.field_146129_i + this.field_146121_g) {
                this.onDecrement();
                return true;
            }
            if (mouseX >= this.field_146128_h + this.field_146120_f && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f + 10 && mouseY < this.field_146129_i + this.field_146121_g) {
                this.onIncrement();
                return true;
            }
        }
        return false;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            final FontRenderer text = mc.field_71466_p;
            mc.field_71446_o.func_110577_a(ButtonSpinner.TEXTURE);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f + 10 && mouseY < this.field_146129_i + this.field_146121_g);
            if (this.func_146114_a(this.field_146123_n) == 2) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            }
            else {
                GlStateManager.func_179131_c(0.9f, 0.9f, 0.9f, 0.9f);
            }
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, 20, 0, 10, 10);
            this.func_73729_b(this.field_146128_h + this.field_146120_f, this.field_146129_i, 30, 0, 10, 10);
            final String label = this.getLabel();
            if (!label.isEmpty()) {
                text.func_175063_a(label, this.field_146128_h + (this.field_146120_f + 10) / 2.0f - text.func_78256_a(label) / 2.0f, (float)(this.field_146129_i - text.field_78288_b - 1), 16755200);
            }
            final String display = this.getDisplayedValue();
            if (!display.isEmpty()) {
                text.func_175063_a(display, this.field_146128_h + (this.field_146120_f + 10) / 2.0f - text.func_78256_a(display) / 2.0f, (float)(this.field_146129_i + 1), 16777215);
            }
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("thaumcraft", "textures/gui/gui_base.png");
    }
}
