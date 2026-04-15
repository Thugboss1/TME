// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.gui.handbag;

import net.minecraft.inventory.Slot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiHandbag extends GuiContainer
{
    private static final ResourceLocation texture;
    
    public GuiHandbag(final EntityPlayer player, final InventoryHandbag box) {
        super((Container)new ContainerHandbag(player, box));
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiHandbag.texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        for (int i1 = 0; i1 < 7; ++i1) {
            final Slot slot = this.field_147002_h.field_75151_b.get(i1);
            if (slot.func_75216_d() && slot.func_75219_a() == 1) {
                this.func_73729_b(this.field_147003_i + slot.field_75223_e, this.field_147009_r + slot.field_75221_f, 200, 0, 16, 16);
            }
        }
    }
    
    static {
        texture = new ResourceLocation("extrabotany", "textures/gui/handbag.png");
    }
}
