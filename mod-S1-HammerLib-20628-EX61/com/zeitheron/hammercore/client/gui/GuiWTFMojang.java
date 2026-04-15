// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.client.event.GuiContainerEvent;
import net.minecraftforge.common.MinecraftForge;
import com.zeitheron.hammercore.client.gui.impl.container.SlotScaled;
import net.minecraft.inventory.Slot;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Container;

public abstract class GuiWTFMojang<T extends Container> extends GuiContainer
{
    protected boolean fixMojang;
    
    public GuiWTFMojang(final T inventorySlotsIn) {
        super((Container)inventorySlotsIn);
        this.fixMojang = true;
    }
    
    public T getContainer() {
        return (T)this.field_147002_h;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        if (this.fixMojang) {
            this.func_146276_q_();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        final int i = this.field_147003_i;
        final int j = this.field_147009_r;
        this.func_146976_a(partialTicks, mouseX, mouseY);
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        for (int k = 0; k < this.field_146292_n.size(); ++k) {
            this.field_146292_n.get(k).func_191745_a(this.field_146297_k, mouseX, mouseY, partialTicks);
        }
        for (int l = 0; l < this.field_146293_o.size(); ++l) {
            this.field_146293_o.get(l).func_146159_a(this.field_146297_k, mouseX, mouseY);
        }
        RenderHelper.func_74520_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)i, (float)j, 0.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179091_B();
        this.field_147006_u = null;
        int k = 240;
        final int m = 240;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (int i2 = 0; i2 < this.field_147002_h.field_75151_b.size(); ++i2) {
            final Slot slot = this.field_147002_h.field_75151_b.get(i2);
            if (slot.func_111238_b()) {
                this.func_146977_a(slot);
            }
            if (this.func_146981_a(slot, mouseX, mouseY) && slot.func_111238_b()) {
                this.field_147006_u = slot;
                GlStateManager.func_179140_f();
                GlStateManager.func_179097_i();
                final int j2 = slot.field_75223_e;
                final int k2 = slot.field_75221_f;
                GlStateManager.func_179135_a(true, true, true, false);
                if (slot instanceof SlotScaled) {
                    this.func_73733_a(j2, k2, j2 + ((SlotScaled)slot).getWidth(), k2 + ((SlotScaled)slot).getHeight(), -2130706433, -2130706433);
                }
                else {
                    this.func_73733_a(j2, k2, j2 + 16, k2 + 16, -2130706433, -2130706433);
                }
                GlStateManager.func_179135_a(true, true, true, true);
                GlStateManager.func_179145_e();
                GlStateManager.func_179126_j();
            }
        }
        RenderHelper.func_74518_a();
        this.func_146979_b(mouseX, mouseY);
        RenderHelper.func_74520_c();
        MinecraftForge.EVENT_BUS.post((Event)new GuiContainerEvent.DrawForeground((GuiContainer)this, mouseX, mouseY));
        final InventoryPlayer inventoryplayer = this.field_146297_k.field_71439_g.field_71071_by;
        ItemStack itemstack = this.field_147012_x.func_190926_b() ? inventoryplayer.func_70445_o() : this.field_147012_x;
        if (!itemstack.func_190926_b()) {
            final int j3 = 8;
            final int k3 = this.field_147012_x.func_190926_b() ? 8 : 16;
            String s = null;
            if (!this.field_147012_x.func_190926_b() && this.field_147004_w) {
                itemstack = itemstack.func_77946_l();
                itemstack.func_190920_e(MathHelper.func_76123_f(itemstack.func_190916_E() / 2.0f));
            }
            else if (this.field_147007_t && this.field_147008_s.size() > 1) {
                itemstack = itemstack.func_77946_l();
                itemstack.func_190920_e(this.field_146996_I);
                if (itemstack.func_190926_b()) {
                    s = "" + TextFormatting.YELLOW + "0";
                }
            }
            this.drawItemStack$(itemstack, mouseX - i - 8, mouseY - j - k3, s);
        }
        if (!this.field_146991_C.func_190926_b()) {
            float f = (Minecraft.func_71386_F() - this.field_146990_B) / 100.0f;
            if (f >= 1.0f) {
                f = 1.0f;
                this.field_146991_C = ItemStack.field_190927_a;
            }
            final int l2 = this.field_146989_A.field_75223_e - this.field_147011_y;
            final int i3 = this.field_146989_A.field_75221_f - this.field_147010_z;
            final int l3 = this.field_147011_y + (int)(l2 * f);
            final int i4 = this.field_147010_z + (int)(i3 * f);
            this.drawItemStack$(this.field_146991_C, l3, i4, null);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        RenderHelper.func_74519_b();
        if (this.fixMojang) {
            this.func_191948_b(mouseX, mouseY);
        }
    }
    
    protected void drawItemStack$(final ItemStack stack, final int x, final int y, final String altText) {
        GlStateManager.func_179109_b(0.0f, 0.0f, 32.0f);
        this.field_73735_i = 200.0f;
        this.field_146296_j.field_77023_b = 200.0f;
        FontRenderer font = stack.func_77973_b().getFontRenderer(stack);
        if (font == null) {
            font = this.field_146289_q;
        }
        this.field_146296_j.func_180450_b(stack, x, y);
        this.field_146296_j.func_180453_a(font, stack, x, y - (this.field_147012_x.func_190926_b() ? 0 : 8), altText);
        this.field_73735_i = 0.0f;
        this.field_146296_j.field_77023_b = 0.0f;
    }
    
    public boolean func_146981_a(final Slot slotIn, final int mouseX, final int mouseY) {
        if (slotIn instanceof SlotScaled) {
            return this.func_146978_c(slotIn.field_75223_e, slotIn.field_75221_f, ((SlotScaled)slotIn).getWidth(), ((SlotScaled)slotIn).getHeight(), mouseX, mouseY);
        }
        return super.func_146981_a(slotIn, mouseX, mouseY);
    }
    
    public void func_146977_a(final Slot slotIn) {
        if (slotIn instanceof SlotScaled) {
            this.drawScaledSlot((SlotScaled)slotIn);
        }
        else {
            super.func_146977_a(slotIn);
        }
    }
    
    public void drawScaledSlot(final SlotScaled slotIn) {
        final int w = slotIn.getWidth();
        final int h = slotIn.getHeight();
        final int i = slotIn.field_75223_e;
        final int j = slotIn.field_75221_f;
        ItemStack itemstack = slotIn.func_75211_c();
        boolean flag = false;
        boolean flag2 = slotIn == this.field_147005_v && !this.field_147012_x.func_190926_b() && !this.field_147004_w;
        final ItemStack itemstack2 = this.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
        String s = null;
        if (slotIn == this.field_147005_v && !this.field_147012_x.func_190926_b() && this.field_147004_w && !itemstack.func_190926_b()) {
            itemstack = itemstack.func_77946_l();
            itemstack.func_190920_e(itemstack.func_190916_E() / 2);
        }
        else if (this.field_147007_t && this.field_147008_s.contains(slotIn) && !itemstack2.func_190926_b()) {
            if (this.field_147008_s.size() == 1) {
                return;
            }
            if (Container.func_94527_a((Slot)slotIn, itemstack2, true) && this.field_147002_h.func_94531_b((Slot)slotIn)) {
                itemstack = itemstack2.func_77946_l();
                flag = true;
                Container.func_94525_a(this.field_147008_s, this.field_146987_F, itemstack, slotIn.func_75211_c().func_190926_b() ? 0 : slotIn.func_75211_c().func_190916_E());
                final int k = Math.min(itemstack.func_77976_d(), slotIn.func_178170_b(itemstack));
                if (itemstack.func_190916_E() > k) {
                    s = TextFormatting.YELLOW.toString() + k;
                    itemstack.func_190920_e(k);
                }
            }
            else {
                this.field_147008_s.remove(slotIn);
                this.func_146980_g();
            }
        }
        this.field_73735_i = 100.0f;
        this.field_146296_j.field_77023_b = 100.0f;
        if (itemstack.func_190926_b() && slotIn.func_111238_b()) {
            final TextureAtlasSprite textureatlassprite = slotIn.getBackgroundSprite();
            if (textureatlassprite != null) {
                GlStateManager.func_179140_f();
                this.field_146297_k.func_110434_K().func_110577_a(slotIn.getBackgroundLocation());
                this.func_175175_a(i, j, textureatlassprite, w, h);
                GlStateManager.func_179145_e();
                flag2 = true;
            }
        }
        if (!flag2) {
            GlStateManager.func_179126_j();
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)i, (float)j, 0.0f);
            GlStateManager.func_179139_a(w / 16.0, h / 16.0, w / 16.0);
            if (flag) {
                func_73734_a(0, 0, 16, 16, -2130706433);
            }
            this.field_146296_j.func_184391_a((EntityLivingBase)this.field_146297_k.field_71439_g, itemstack, 0, 0);
            this.field_146296_j.func_180453_a(this.field_146289_q, itemstack, 0, 0, s);
            GlStateManager.func_179121_F();
        }
        this.field_146296_j.field_77023_b = 0.0f;
        this.field_73735_i = 0.0f;
    }
}
