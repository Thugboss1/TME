// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import java.util.Arrays;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.init.Blocks;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.util.ResourceLocation;

public class GuiMenuTopIconButton extends GuiMenuTopButton
{
    private static final ResourceLocation resource;
    protected static RenderItem itemRender;
    private ItemStack item;
    
    public GuiMenuTopIconButton(final int i, final int x, final int y, final String s, final ItemStack item) {
        super(i, x, y, s);
        this.field_146120_f = 28;
        this.field_146121_g = 28;
        this.item = item;
        GuiMenuTopIconButton.itemRender = Minecraft.func_71410_x().func_175599_af();
    }
    
    public GuiMenuTopIconButton(final int i, final GuiButton parent, final String s, final ItemStack item) {
        super(i, parent, s);
        this.field_146120_f = 28;
        this.field_146121_g = 28;
        this.item = item;
    }
    
    public GuiMenuTopIconButton(final int i, final int x, final int y, final String s, final IButtonListener listener, final ItemStack item) {
        super(i, x, y, s);
        this.field_146120_f = 28;
        this.field_146121_g = 28;
        this.item = item;
        this.listener = listener;
    }
    
    public GuiMenuTopIconButton(final int i, final GuiButton parent, final String s, final IButtonListener listener, final ItemStack item) {
        super(i, parent, s, listener);
        this.field_146120_f = 28;
        this.field_146121_g = 28;
        this.item = item;
    }
    
    @Override
    public void func_191745_a(final Minecraft minecraft, final int i, final int j, final float partialTicks) {
        if (!this.getVisible()) {
            return;
        }
        if (this.item.func_77973_b() == null) {
            this.item = new ItemStack(Blocks.field_150346_d);
        }
        this.hover = (i >= this.field_146128_h && j >= this.field_146129_i && i < this.field_146128_h + this.getWidth() && j < this.field_146129_i + this.field_146121_g);
        final Minecraft mc = Minecraft.func_71410_x();
        if (this.hover && !this.active) {
            final int x = i + mc.field_71466_p.func_78256_a(this.field_146126_j);
            GlStateManager.func_179109_b((float)x, (float)(this.field_146129_i + 2), 0.0f);
            this.drawHoveringText(Arrays.asList(this.field_146126_j), 0, 0, mc.field_71466_p);
            GlStateManager.func_179109_b((float)(-x), (float)(-(this.field_146129_i + 2)), 0.0f);
        }
        mc.func_110434_K().func_110577_a(GuiMenuTopIconButton.resource);
        GlStateManager.func_179094_E();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179140_f();
        this.func_73729_b(this.field_146128_h, this.field_146129_i + (this.active ? 2 : 0), 0, this.active ? 32 : 0, 28, 28);
        this.field_73735_i = 100.0f;
        GuiMenuTopIconButton.itemRender.field_77023_b = 100.0f;
        GlStateManager.func_179145_e();
        GlStateManager.func_179091_B();
        RenderHelper.func_74520_c();
        GuiMenuTopIconButton.itemRender.func_180450_b(this.item, this.field_146128_h + 6, this.field_146129_i + 10);
        GuiMenuTopIconButton.itemRender.func_175030_a(mc.field_71466_p, this.item, this.field_146128_h + 6, this.field_146129_i + 10);
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GuiMenuTopIconButton.itemRender.field_77023_b = 0.0f;
        this.field_73735_i = 0.0f;
        GlStateManager.func_179121_F();
    }
    
    protected void drawHoveringText(final List p_146283_1_, final int p_146283_2_, final int p_146283_3_, final FontRenderer font) {
        if (!p_146283_1_.isEmpty()) {
            GlStateManager.func_179101_C();
            RenderHelper.func_74518_a();
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            int k = 0;
            for (final String s : p_146283_1_) {
                final int l = font.func_78256_a(s);
                if (l > k) {
                    k = l;
                }
            }
            int j2 = p_146283_2_ + 12;
            int k2 = p_146283_3_ - 12;
            int i1 = 8;
            if (p_146283_1_.size() > 1) {
                i1 += 2 + (p_146283_1_.size() - 1) * 10;
            }
            if (j2 + k > this.field_146120_f) {
                j2 -= 28 + k;
            }
            if (k2 + i1 + 6 > this.field_146121_g) {
                k2 = this.field_146121_g - i1 - 6;
            }
            this.field_73735_i = 300.0f;
            GuiMenuTopIconButton.itemRender.field_77023_b = 300.0f;
            final int j3 = -267386864;
            this.func_73733_a(j2 - 3, k2 - 4, j2 + k + 3, k2 - 3, j3, j3);
            this.func_73733_a(j2 - 3, k2 + i1 + 3, j2 + k + 3, k2 + i1 + 4, j3, j3);
            this.func_73733_a(j2 - 3, k2 - 3, j2 + k + 3, k2 + i1 + 3, j3, j3);
            this.func_73733_a(j2 - 4, k2 - 3, j2 - 3, k2 + i1 + 3, j3, j3);
            this.func_73733_a(j2 + k + 3, k2 - 3, j2 + k + 4, k2 + i1 + 3, j3, j3);
            final int k3 = 1347420415;
            final int l2 = (k3 & 0xFEFEFE) >> 1 | (k3 & 0xFF000000);
            this.func_73733_a(j2 - 3, k2 - 3 + 1, j2 - 3 + 1, k2 + i1 + 3 - 1, k3, l2);
            this.func_73733_a(j2 + k + 2, k2 - 3 + 1, j2 + k + 3, k2 + i1 + 3 - 1, k3, l2);
            this.func_73733_a(j2 - 3, k2 - 3, j2 + k + 3, k2 - 3 + 1, k3, k3);
            this.func_73733_a(j2 - 3, k2 + i1 + 2, j2 + k + 3, k2 + i1 + 3, l2, l2);
            for (int i2 = 0; i2 < p_146283_1_.size(); ++i2) {
                final String s2 = p_146283_1_.get(i2);
                font.func_175063_a(s2, (float)j2, (float)k2, -1);
                if (i2 == 0) {
                    k2 += 2;
                }
                k2 += 10;
            }
            this.field_73735_i = 0.0f;
            GuiMenuTopIconButton.itemRender.field_77023_b = 0.0f;
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            RenderHelper.func_74519_b();
            GlStateManager.func_179091_B();
        }
    }
    
    static {
        resource = new ResourceLocation("textures/gui/container/creative_inventory/tabs.png");
    }
}
