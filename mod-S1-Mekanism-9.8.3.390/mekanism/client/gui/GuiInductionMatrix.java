// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.tab.GuiMatrixTab;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerInductionMatrix;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityInductionCasing;

@SideOnly(Side.CLIENT)
public class GuiInductionMatrix extends GuiMekanismTile<TileEntityInductionCasing>
{
    public GuiInductionMatrix(final InventoryPlayer inventory, final TileEntityInductionCasing tile) {
        super(tile, new ContainerInductionMatrix(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiMatrixTab(this, (TileEntityInductionCasing)this.tileEntity, GuiMatrixTab.MatrixTab.STAT, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> Arrays.asList(LangUtils.localize("gui.storing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getEnergy(), ((TileEntityInductionCasing)this.tileEntity).getMaxEnergy()), LangUtils.localize("gui.input") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getLastInput()) + "/t", LangUtils.localize("gui.output") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getLastOutput()) + "/t"), this, resource));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityInductionCasing)this.tileEntity).func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(((TileEntityInductionCasing)this.tileEntity).func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 94 + 2, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.input") + ":", 53, 26, 52480);
        this.field_146289_q.func_78276_b(MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getLastInput()) + "/t", 53, 35, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.output") + ":", 53, 44, 52480);
        this.field_146289_q.func_78276_b(MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getLastOutput()) + "/t", 53, 53, 52480);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (xAxis >= 7 && xAxis <= 39 && yAxis >= 14 && yAxis <= 72) {
            this.displayTooltip(MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getEnergy(), ((TileEntityInductionCasing)this.tileEntity).getMaxEnergy()), xAxis, yAxis);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        if (((TileEntityInductionCasing)this.tileEntity).getScaledEnergyLevel(58) > 0) {
            this.displayGauge(7, 14, ((TileEntityInductionCasing)this.tileEntity).getScaledEnergyLevel(58), 0);
            this.displayGauge(23, 14, ((TileEntityInductionCasing)this.tileEntity).getScaledEnergyLevel(58), 1);
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiInductionMatrix.png");
    }
    
    public void displayGauge(final int xPos, final int yPos, int scale, final int side) {
        int start = 0;
        int renderRemaining;
        do {
            if (scale > 16) {
                renderRemaining = 16;
                scale -= 16;
            }
            else {
                renderRemaining = scale;
                scale = 0;
            }
            this.field_146297_k.field_71446_o.func_110577_a(TextureMap.field_110575_b);
            this.func_175175_a(this.field_147003_i + xPos, this.field_147009_r + yPos + 58 - renderRemaining - start, MekanismRenderer.energyIcon, 16, renderRemaining);
            start += 16;
        } while (renderRemaining != 0 && scale != 0);
        this.field_146297_k.field_71446_o.func_110577_a(this.getGuiLocation());
        this.func_73729_b(this.field_147003_i + xPos, this.field_147009_r + yPos, 176, (side == 0) ? 0 : 54, 16, 54);
    }
}
