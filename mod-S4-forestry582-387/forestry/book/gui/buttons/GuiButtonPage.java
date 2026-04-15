// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.buttons;

import javax.annotation.Nullable;
import forestry.core.gui.tooltips.ToolTip;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.GlStateManager;
import forestry.book.gui.GuiForesterBook;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.tooltips.IToolTipProvider;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiButtonPage extends GuiButton implements IToolTipProvider
{
    public boolean left;
    
    public GuiButtonPage(final int buttonId, final int x, final int y, final boolean left) {
        super(buttonId, x, y, 18, 10, "");
        this.left = left;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final TextureManager manager = mc.field_71446_o;
            manager.func_110577_a(GuiForesterBook.TEXTURE);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179141_d();
            GlStateManager.func_179084_k();
            this.func_73729_b(this.field_146128_h, this.field_146129_i, this.field_146123_n ? 18 : 0, 181 + (this.left ? 10 : 0), 18, 10);
            GlStateManager.func_179147_l();
            GlStateManager.func_179118_c();
        }
    }
    
    @Nullable
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        return null;
    }
    
    public boolean isToolTipVisible() {
        return false;
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return false;
    }
}
