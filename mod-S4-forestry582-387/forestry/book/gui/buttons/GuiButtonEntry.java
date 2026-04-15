// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.buttons;

import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.FontRenderer;
import forestry.core.gui.GuiUtil;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import forestry.api.book.IBookEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiButtonEntry extends GuiButton
{
    public final IBookEntry entry;
    
    public GuiButtonEntry(final int buttonId, final int x, final int y, final IBookEntry entry) {
        super(buttonId, x, y, Minecraft.func_71410_x().field_71466_p.func_78256_a(entry.getTitle()) + 9, 11, entry.getTitle());
        this.entry = entry;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            final FontRenderer fontRenderer = mc.field_71466_p;
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            String text = this.field_146126_j;
            if (this.field_146123_n) {
                text = TextFormatting.GOLD + text;
            }
            else {
                text = TextFormatting.DARK_GRAY + text;
            }
            final boolean unicode = fontRenderer.func_82883_a();
            fontRenderer.func_78264_a(true);
            fontRenderer.func_78276_b(text, this.field_146128_h + 9, this.field_146129_i, 0);
            fontRenderer.func_78264_a(unicode);
            final ItemStack stack = this.entry.getStack();
            if (!stack.func_190926_b()) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)this.field_146128_h, (float)this.field_146129_i, this.field_73735_i);
                RenderHelper.func_74520_c();
                GlStateManager.func_179091_B();
                GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
                GuiUtil.drawItemStack(fontRenderer, stack, 0, 0);
                RenderHelper.func_74518_a();
                GlStateManager.func_179121_F();
            }
        }
    }
}
