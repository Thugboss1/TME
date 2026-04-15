// 
// Decompiled by Procyon v0.6.0
// 

package baubles.client.gui;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import baubles.common.network.PacketOpenNormalInventory;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import baubles.common.network.PacketOpenBaublesInventory;
import baubles.common.network.PacketHandler;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.GuiButton;

public class GuiBaublesButton extends GuiButton
{
    private final GuiContainer parentGui;
    
    public GuiBaublesButton(final int buttonId, final GuiContainer parentGui, final int x, final int y, final int width, final int height, final String buttonText) {
        super(buttonId, x, parentGui.getGuiTop() + y, width, height, buttonText);
        this.parentGui = parentGui;
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        final boolean pressed = super.func_146116_c(mc, mouseX - this.parentGui.getGuiLeft(), mouseY);
        if (pressed) {
            if (this.parentGui instanceof GuiInventory) {
                PacketHandler.INSTANCE.sendToServer((IMessage)new PacketOpenBaublesInventory());
            }
            else {
                ((GuiPlayerExpanded)this.parentGui).displayNormalInventory();
                PacketHandler.INSTANCE.sendToServer((IMessage)new PacketOpenNormalInventory());
            }
        }
        return pressed;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            final int x = this.field_146128_h + this.parentGui.getGuiLeft();
            final FontRenderer fontrenderer = mc.field_71466_p;
            mc.func_110434_K().func_110577_a(GuiPlayerExpanded.background);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mouseX >= x && mouseY >= this.field_146129_i && mouseX < x + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final int k = this.func_146114_a(this.field_146123_n);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 200.0f);
            if (k == 1) {
                this.func_73729_b(x, this.field_146129_i, 200, 48, 10, 10);
            }
            else {
                this.func_73729_b(x, this.field_146129_i, 210, 48, 10, 10);
                this.func_73732_a(fontrenderer, I18n.func_135052_a(this.field_146126_j, new Object[0]), x + 5, this.field_146129_i + this.field_146121_g, 16777215);
            }
            GlStateManager.func_179121_F();
            this.func_146119_b(mc, mouseX, mouseY);
        }
    }
}
