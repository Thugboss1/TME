// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.gui;

import org.lwjgl.opengl.GL11;
import net.minecraft.inventory.Container;
import com.verdantartifice.thaumicwonders.common.containers.ContainerPrimordialAccelerator;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePrimordialAccelerator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiPrimordialAccelerator extends GuiContainer
{
    private static final ResourceLocation TEXTURE;
    
    public GuiPrimordialAccelerator(final InventoryPlayer inventoryPlayer, final TilePrimordialAccelerator acceleratorTile) {
        super((Container)new ContainerPrimordialAccelerator(inventoryPlayer, acceleratorTile));
        this.field_146999_f = 175;
        this.field_147000_g = 232;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.field_146297_k.field_71446_o.func_110577_a(GuiPrimordialAccelerator.TEXTURE);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        final int xStart = (this.field_146294_l - this.field_146999_f) / 2;
        final int yStart = (this.field_146295_m - this.field_147000_g) / 2;
        GL11.glEnable(3042);
        this.func_73729_b(xStart, yStart, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    static {
        TEXTURE = new ResourceLocation("thaumicwonders", "textures/gui/gui_primordial_accelerator.png");
    }
}
