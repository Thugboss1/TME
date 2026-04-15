// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.buttons;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureManager;
import forestry.core.gui.GuiUtil;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import forestry.book.gui.GuiForesterBook;
import net.minecraft.client.Minecraft;
import forestry.api.book.IBookEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiButtonSubEntry extends GuiButton
{
    public final IBookEntry selectedEntry;
    public final IBookEntry subEntry;
    
    public GuiButtonSubEntry(final int buttonId, final int x, final int y, final IBookEntry subEntry, final IBookEntry selectedEntry) {
        super(buttonId, x, y, 24, 21, "");
        this.subEntry = subEntry;
        this.selectedEntry = selectedEntry;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        final boolean active = this.subEntry == this.selectedEntry;
        final TextureManager manager = mc.field_71446_o;
        manager.func_110577_a(GuiForesterBook.TEXTURE);
        GlStateManager.func_179094_E();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, 48 + (active ? 24 : 0), 201, 24, 21);
        GlStateManager.func_179109_b(this.field_146128_h + 8.0f, this.field_146129_i + 4.0f, this.field_73735_i);
        GlStateManager.func_179152_a(0.85f, 0.85f, 0.85f);
        RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        GuiUtil.drawItemStack(mc.field_71466_p, this.subEntry.getStack(), 0, 0);
        RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
    }
    
    public List<String> getToolTip() {
        return Collections.singletonList(this.subEntry.getTitle());
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
    }
}
