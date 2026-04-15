// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class GuiMenuSideButton extends GuiNpcButton
{
    public static final ResourceLocation resource;
    public boolean active;
    
    public GuiMenuSideButton(final int i, final int j, final int k, final String s) {
        this(i, j, k, 200, 20, s);
    }
    
    public GuiMenuSideButton(final int i, final int j, final int k, final int l, final int i1, final String s) {
        super(i, j, k, l, i1, s);
        this.active = false;
    }
    
    public int func_146114_a(final boolean flag) {
        if (this.active) {
            return 0;
        }
        return 1;
    }
    
    public void func_191745_a(final Minecraft minecraft, final int i, final int j, final float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        final FontRenderer fontrenderer = minecraft.field_71466_p;
        minecraft.field_71446_o.func_110577_a(GuiMenuSideButton.resource);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int width = this.field_146120_f + (this.active ? 2 : 0);
        this.field_146123_n = (i >= this.field_146128_h && j >= this.field_146129_i && i < this.field_146128_h + width && j < this.field_146129_i + this.field_146121_g);
        final int k = this.func_146114_a(this.field_146123_n);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, k * 22, width, this.field_146121_g);
        this.func_146119_b(minecraft, i, j);
        String text = "";
        final float maxWidth = width * 0.75f;
        if (fontrenderer.func_78256_a(this.field_146126_j) > maxWidth) {
            for (int h = 0; h < this.field_146126_j.length(); ++h) {
                final char c = this.field_146126_j.charAt(h);
                if (fontrenderer.func_78256_a(text + c) > maxWidth) {
                    break;
                }
                text += c;
            }
            text += "...";
        }
        else {
            text = this.field_146126_j;
        }
        if (this.active) {
            this.func_73732_a(fontrenderer, text, this.field_146128_h + width / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, 16777120);
        }
        else if (this.field_146123_n) {
            this.func_73732_a(fontrenderer, text, this.field_146128_h + width / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, 16777120);
        }
        else {
            this.func_73732_a(fontrenderer, text, this.field_146128_h + width / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, 14737632);
        }
    }
    
    protected void func_146119_b(final Minecraft minecraft, final int i, final int j) {
    }
    
    public void func_146118_a(final int i, final int j) {
    }
    
    @Override
    public boolean func_146116_c(final Minecraft minecraft, final int i, final int j) {
        return !this.active && this.field_146125_m && this.field_146123_n;
    }
    
    static {
        resource = new ResourceLocation("customnpcs", "textures/gui/menusidebutton.png");
    }
}
