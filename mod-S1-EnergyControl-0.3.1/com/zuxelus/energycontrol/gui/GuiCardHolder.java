// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import com.zuxelus.energycontrol.containers.ContainerCardHolder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiCardHolder extends GuiContainer
{
    private static final ResourceLocation TEXTURE;
    private final int inventoryRows;
    private EntityPlayer player;
    private String name;
    
    public GuiCardHolder(final EntityPlayer player) {
        super((Container)new ContainerCardHolder(player));
        this.player = player;
        this.name = I18n.func_135052_a("item.card_holder.name", new Object[0]);
        this.inventoryRows = 6;
        this.field_147000_g = 114 + this.inventoryRows * 18;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.name, 8, 6, 4210752);
        this.field_146289_q.func_78276_b(this.player.field_71071_by.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 96 + 2, 4210752);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiCardHolder.TEXTURE);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.inventoryRows * 18 + 17);
        this.func_73729_b(this.field_147003_i, this.field_147009_r + this.inventoryRows * 18 + 17, 0, 126, this.field_146999_f, 96);
    }
    
    static {
        TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
    }
}
