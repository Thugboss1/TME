// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.ResourceLocation;

public class GuiMenuTopButton extends GuiNpcButton
{
    public static final ResourceLocation resource;
    protected int field_146121_g;
    public boolean active;
    public boolean hover;
    public boolean rotated;
    public IButtonListener listener;
    
    public GuiMenuTopButton(final int i, final int j, final int k, final String s) {
        super(i, j, k, I18n.func_74838_a(s));
        this.hover = false;
        this.rotated = false;
        this.active = false;
        this.field_146120_f = Minecraft.func_71410_x().field_71466_p.func_78256_a(this.field_146126_j) + 12;
        this.field_146121_g = 20;
    }
    
    public GuiMenuTopButton(final int i, final GuiButton parent, final String s) {
        this(i, parent.field_146128_h + parent.field_146120_f, parent.field_146129_i, s);
    }
    
    public GuiMenuTopButton(final int i, final GuiButton parent, final String s, final IButtonListener listener) {
        this(i, parent, s);
        this.listener = listener;
    }
    
    public int func_146114_a(final boolean flag) {
        byte byte0 = 1;
        if (this.active) {
            byte0 = 0;
        }
        else if (flag) {
            byte0 = 2;
        }
        return byte0;
    }
    
    public void func_191745_a(final Minecraft minecraft, final int i, final int j, final float partialTicks) {
        if (!this.getVisible()) {
            return;
        }
        GlStateManager.func_179094_E();
        minecraft.field_71446_o.func_110577_a(GuiMenuTopButton.resource);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int height = this.field_146121_g - (this.active ? 0 : 2);
        this.hover = (i >= this.field_146128_h && j >= this.field_146129_i && i < this.field_146128_h + this.getWidth() && j < this.field_146129_i + height);
        final int k = this.func_146114_a(this.hover);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, k * 20, this.getWidth() / 2, height);
        this.func_73729_b(this.field_146128_h + this.getWidth() / 2, this.field_146129_i, 200 - this.getWidth() / 2, k * 20, this.getWidth() / 2, height);
        this.func_146119_b(minecraft, i, j);
        final FontRenderer fontrenderer = minecraft.field_71466_p;
        if (this.rotated) {
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        }
        if (this.active) {
            this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.getWidth() / 2, this.field_146129_i + (height - 8) / 2, 16777120);
        }
        else if (this.hover) {
            this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.getWidth() / 2, this.field_146129_i + (height - 8) / 2, 16777120);
        }
        else {
            this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.getWidth() / 2, this.field_146129_i + (height - 8) / 2, 14737632);
        }
        GlStateManager.func_179121_F();
    }
    
    protected void func_146119_b(final Minecraft minecraft, final int i, final int j) {
    }
    
    public void func_146118_a(final int i, final int j) {
    }
    
    @Override
    public boolean func_146116_c(final Minecraft minecraft, final int i, final int j) {
        final boolean bo = !this.active && this.getVisible() && this.hover;
        if (bo && this.listener != null) {
            this.listener.actionPerformed(this);
            return false;
        }
        return bo;
    }
    
    static {
        resource = new ResourceLocation("customnpcs", "textures/gui/menutopbutton.png");
    }
}
