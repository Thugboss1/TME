// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.gui.component;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiButton;

public class ButtonToggle extends GuiButton
{
    protected static final ResourceLocation TEXTURE;
    protected boolean currentState;
    
    public ButtonToggle(final int id, final int x, final int y, final int width, final int height) {
        super(id, x, y, width, height, "");
    }
    
    public ButtonToggle(final int id, final int x, final int y, final int width, final int height, final boolean initialState) {
        super(id, x, y, width, height, "");
        this.currentState = initialState;
    }
    
    public void onToggle(final boolean newState) {
    }
    
    public String getLabel() {
        return "";
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (this.field_146124_l && this.field_146125_m && mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g) {
            this.onToggle(!this.currentState);
            this.currentState = !this.currentState;
            return true;
        }
        return false;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            final FontRenderer text = mc.field_71466_p;
            mc.field_71446_o.func_110577_a(ButtonToggle.TEXTURE);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, 192, 16, 8, 8);
            if (this.currentState) {
                this.func_73729_b(this.field_146128_h, this.field_146129_i, 192, 24, 8, 8);
            }
            final String label = this.getLabel();
            if (!label.isEmpty()) {
                text.func_175063_a(label, (float)(this.field_146128_h + 12), (float)this.field_146129_i, 16777215);
            }
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("thaumcraft", "textures/gui/gui_turret_advanced.png");
    }
}
