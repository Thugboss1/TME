// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import net.minecraft.client.resources.I18n;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import net.minecraft.inventory.Container;
import com.zeitheron.thaumicadditions.inventory.container.ContainerChester;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.entity.EntityChester;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiChester extends GuiContainer
{
    public final ResourceLocation back;
    public final ResourceLocation slots;
    
    public GuiChester(final EntityChester chester, final EntityPlayer player) {
        super((Container)new ContainerChester(chester, player));
        this.back = new ResourceLocation("thaumadditions", "textures/gui/gui_chester_base.png");
        this.slots = new ResourceLocation("thaumadditions", "textures/gui/gui_chester_slots.png");
        this.field_146999_f = 176;
        this.field_147000_g = 192;
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        final EntityChester chester = ((ContainerChester)this.field_147002_h).chester;
        this.field_146297_k.func_110434_K().func_110577_a(this.back);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 130), (double)(this.field_147009_r + 6), 176.0, 16.0, (double)(39.0f * chester.func_110143_aJ() / chester.func_110138_aP()), 6.0);
        this.field_146297_k.func_110434_K().func_110577_a(this.slots);
        this.func_73729_b(this.field_147003_i + 7, this.field_147009_r + 16, 7, 16, 161, 2 * chester.inventory.func_70302_i_());
    }
    
    protected void func_146979_b(int mouseX, int mouseY) {
        this.field_146289_q.func_78276_b(ItemsTAR.CHESTER.func_190903_i().func_82833_r(), 8, 6, 1052688);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", new Object[0]), 8, 96, 1052688);
        final EntityChester trunk = ((ContainerChester)this.field_147002_h).chester;
        mouseX -= this.field_147003_i;
        mouseY -= this.field_147009_r;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
}
