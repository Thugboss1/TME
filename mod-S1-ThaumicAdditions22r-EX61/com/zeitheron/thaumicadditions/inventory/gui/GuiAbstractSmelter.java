// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import com.zeitheron.hammercore.client.utils.RenderUtil;
import org.lwjgl.opengl.GL11;
import net.minecraft.inventory.Container;
import com.zeitheron.thaumicadditions.inventory.container.ContainerAbstractSmelter;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.tiles.TileAbstractSmelter;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiAbstractSmelter extends GuiContainer
{
    private TileAbstractSmelter furnaceInventory;
    ResourceLocation tex;
    
    public GuiAbstractSmelter(final InventoryPlayer par1InventoryPlayer, final TileAbstractSmelter par2TileEntityFurnace) {
        super((Container)new ContainerAbstractSmelter(par1InventoryPlayer, par2TileEntityFurnace));
        this.tex = new ResourceLocation("thaumcraft", "textures/gui/gui_smelter.png");
        this.furnaceInventory = par2TileEntityFurnace;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float par1, final int par2, final int par3) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.tex);
        final int k = (this.field_146294_l - this.field_146999_f) / 2;
        final int l = (this.field_146295_m - this.field_147000_g) / 2;
        GL11.glEnable(3042);
        this.func_73729_b(k, l, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.furnaceInventory.getBurnTimeRemainingScaled(20) > 0.0f) {
            final float i1 = this.furnaceInventory.getBurnTimeRemainingScaled(20);
            RenderUtil.drawTexturedModalRect((double)(k + 80), (double)(l + 26 + 20 - i1), 176.0, (double)(20.0f - i1), 16.0, (double)i1);
        }
        float i1 = this.furnaceInventory.getCookProgressScaled(46);
        RenderUtil.drawTexturedModalRect((double)(k + 106), (double)(l + 13 + 46 - i1), 216.0, (double)(46.0f - i1), 9.0, (double)i1);
        i1 = this.furnaceInventory.getVisScaled(48);
        RenderUtil.drawTexturedModalRect((double)(k + 61), (double)(l + 12 + 48 - i1), 200.0, (double)(48.0f - i1), 8.0, (double)i1);
        this.func_73729_b(k + 60, l + 8, 232, 0, 10, 55);
    }
}
