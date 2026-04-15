// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import com.zeitheron.hammercore.client.gui.GuiWidgets;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.hammercore.client.utils.texture.gui.theme.GuiTheme;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.inventory.Container;
import com.zeitheron.thaumicadditions.inventory.container.ContainerCraftingFurnace;
import com.zeitheron.thaumicadditions.tiles.TileCraftingFurnace;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiCraftingFurnace extends GuiContainer
{
    public GuiCraftingFurnace(final EntityPlayer player, final TileCraftingFurnace tile) {
        super((Container)new ContainerCraftingFurnace(player, tile));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        UtilsFX.bindTexture("thaumadditions", "textures/gui/crafting_furnace.png");
        RenderUtil.drawTexturedModalRect((double)this.field_147003_i, (double)this.field_147009_r, 0.0, 0.0, (double)this.field_146999_f, (double)this.field_147000_g);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        UtilsFX.bindTexture("textures/gui/def_widgets.png");
        final ContainerCraftingFurnace furn = (ContainerCraftingFurnace)this.field_147002_h;
        final TileCraftingFurnace t = (TileCraftingFurnace)furn.t;
        int col = GuiTheme.current().slotColor;
        GL11.glColor4f(ColorHelper.getRed(col), ColorHelper.getGreen(col), ColorHelper.getBlue(col), 1.0f);
        RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 91), (double)(this.field_147009_r + 37), 43.0, 0.0, 13.0, 13.0);
        if (t.isBurning()) {
            final double k = t.furnaceBurnTime / (float)t.currentItemBurnTime * 13.0f;
            RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 91), (double)(this.field_147009_r + 36), 14.0, 0.0, 14.0, 14.0);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 90), this.field_147009_r + 37 + 12 - k, 0.0, 12.0 - k, 14.0, k + 1.0);
        }
        final double l = t.cookTime / (float)t.totalCookTime * 24.0f;
        GuiWidgets.drawFurnaceArrow(this.field_147003_i + 112.5f, (float)(this.field_147009_r + 35), l);
        GL11.glColor4f(ColorHelper.getRed(col), ColorHelper.getGreen(col), ColorHelper.getBlue(col), 1.0f);
        UtilsFX.bindTexture("thaumadditions", "textures/gui/widgets.png");
        RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 65), (double)(this.field_147009_r + 37), 0.0, 0.0, 16.0, 16.0);
        if (furn.craftResult != null && !furn.craftResult.func_70301_a(0).func_190926_b()) {
            col = GuiTheme.current().slotCoverLU;
            GL11.glColor4f(ColorHelper.getRed(col), ColorHelper.getGreen(col), ColorHelper.getBlue(col), 1.0f);
            RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 64), (double)(this.field_147009_r + 36), 0.0, 0.0, 16.0, 16.0);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_146276_q_();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
