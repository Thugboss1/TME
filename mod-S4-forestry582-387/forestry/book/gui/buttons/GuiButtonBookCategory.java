// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.buttons;

import forestry.core.gui.tooltips.ToolTip;
import net.minecraft.client.gui.FontRenderer;
import forestry.core.gui.GuiUtil;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import forestry.api.book.IBookCategory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.tooltips.IToolTipProvider;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiButtonBookCategory extends GuiButton implements IToolTipProvider
{
    public final IBookCategory category;
    
    public GuiButtonBookCategory(final int buttonId, final int x, final int y, final IBookCategory category) {
        super(buttonId, x, y, 32, 32, "");
        this.category = category;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final FontRenderer fontRenderer = mc.field_71466_p;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)this.field_146128_h, (float)this.field_146129_i, this.field_73735_i);
            GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            GuiUtil.drawItemStack(fontRenderer, this.category.getStack(), 0, 0);
            RenderHelper.func_74518_a();
            GlStateManager.func_179121_F();
        }
    }
    
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final ToolTip toolTip = new ToolTip();
        toolTip.add(this.category.getLocalizedName());
        return toolTip;
    }
    
    public boolean isToolTipVisible() {
        return true;
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
    }
    
    public boolean isRelativeToGui() {
        return false;
    }
}
