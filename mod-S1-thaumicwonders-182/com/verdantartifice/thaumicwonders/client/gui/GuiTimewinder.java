// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.gui;

import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketTimewinderAction;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class GuiTimewinder extends GuiScreen
{
    private static final ResourceLocation BG_TEXTURE;
    
    public void func_73866_w_() {
        if (this.field_146297_k == null) {
            this.field_146297_k = Minecraft.func_71410_x();
        }
        this.field_146292_n.clear();
        final int baseX = (this.field_146294_l - 16) / 2;
        final int baseY = (this.field_146295_m - 16) / 2;
        this.field_146292_n.add(new GuiSelectorButton(0, baseX, baseY - 32, 120, 88, 16, 16, I18n.func_135052_a("thaumicwonders.gui.timewinder.0", new Object[0])));
        this.field_146292_n.add(new GuiSelectorButton(1, baseX + 23, baseY - 23, 143, 97, 16, 16, I18n.func_135052_a("thaumicwonders.gui.timewinder.1", new Object[0])));
        this.field_146292_n.add(new GuiSelectorButton(2, baseX + 32, baseY, 152, 120, 16, 16, I18n.func_135052_a("thaumicwonders.gui.timewinder.2", new Object[0])));
        this.field_146292_n.add(new GuiSelectorButton(3, baseX + 23, baseY + 23, 143, 143, 16, 16, I18n.func_135052_a("thaumicwonders.gui.timewinder.3", new Object[0])));
        this.field_146292_n.add(new GuiSelectorButton(4, baseX, baseY + 32, 120, 152, 16, 16, I18n.func_135052_a("thaumicwonders.gui.timewinder.4", new Object[0])));
        this.field_146292_n.add(new GuiSelectorButton(8, baseX, baseY, 120, 120, 16, 16, I18n.func_135052_a("thaumicwonders.gui.timewinder.8", new Object[0])));
        this.field_146292_n.add(new GuiSelectorButton(5, baseX - 23, baseY + 23, 97, 143, 16, 16, I18n.func_135052_a("thaumicwonders.gui.timewinder.5", new Object[0])));
        this.field_146292_n.add(new GuiSelectorButton(6, baseX - 32, baseY, 88, 120, 16, 16, I18n.func_135052_a("thaumicwonders.gui.timewinder.6", new Object[0])));
        this.field_146292_n.add(new GuiSelectorButton(7, baseX - 23, baseY - 23, 97, 97, 16, 16, I18n.func_135052_a("thaumicwonders.gui.timewinder.7", new Object[0])));
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        GL11.glPushMatrix();
        GlStateManager.func_179147_l();
        GL11.glEnable(3042);
        GlStateManager.func_179112_b(770, 771);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(GuiTimewinder.BG_TEXTURE);
        this.func_73729_b((this.field_146294_l - 256) / 2, (this.field_146295_m - 256) / 2, 0, 0, 256, 256);
        GlStateManager.func_179084_k();
        GL11.glPopMatrix();
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        PacketHandler.INSTANCE.sendToServer((IMessage)new PacketTimewinderAction(button.field_146127_k));
        this.field_146297_k.field_71439_g.func_71053_j();
    }
    
    static {
        BG_TEXTURE = new ResourceLocation("thaumicwonders", "textures/gui/gui_timewinder_background.png");
    }
    
    private class GuiSelectorButton extends GuiButton
    {
        private final ResourceLocation TEXTURE;
        private int texX;
        private int texY;
        
        public GuiSelectorButton(final int buttonId, final int x, final int y, final int texX, final int texY, final int widthIn, final int heightIn, final String buttonText) {
            super(buttonId, x, y, widthIn, heightIn, buttonText);
            this.TEXTURE = new ResourceLocation("thaumicwonders", "textures/gui/gui_timewinder.png");
            this.texX = texX;
            this.texY = texY;
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
            if (this.field_146125_m) {
                this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
                GlStateManager.func_179147_l();
                GlStateManager.func_179120_a(770, 771, 1, 0);
                GlStateManager.func_179112_b(770, 771);
                mc.field_71446_o.func_110577_a(this.TEXTURE);
                GL11.glPushMatrix();
                if (this.field_146123_n) {
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                }
                else {
                    GL11.glColor4f(0.8f, 0.8f, 0.8f, 1.0f);
                }
                this.func_73729_b(this.field_146128_h, this.field_146129_i, this.texX, this.texY, 16, 16);
                GL11.glPopMatrix();
                if (this.field_146123_n) {
                    this.func_73731_b(mc.field_71466_p, this.field_146126_j, this.field_146128_h + 19, this.field_146129_i + 4, 16777215);
                }
                this.func_146119_b(mc, mouseX, mouseY);
            }
        }
    }
}
