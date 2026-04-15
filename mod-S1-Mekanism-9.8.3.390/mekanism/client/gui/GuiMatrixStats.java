// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.api.energy.IStrictEnergyStorage;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.content.matrix.SynchronizedMatrixData;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiRateBar;
import mekanism.client.gui.element.gauge.GuiEnergyGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.tab.GuiMatrixTab;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerNull;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityInductionCasing;

@SideOnly(Side.CLIENT)
public class GuiMatrixStats extends GuiMekanismTile<TileEntityInductionCasing>
{
    public GuiMatrixStats(final InventoryPlayer inventory, final TileEntityInductionCasing tile) {
        super(tile, new ContainerNull(inventory.field_70458_d, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiMatrixTab(this, (TileEntityInductionCasing)this.tileEntity, GuiMatrixTab.MatrixTab.MAIN, resource));
        this.addGuiElement(new GuiEnergyGauge(() -> (TileEntityInductionCasing)this.tileEntity, GuiGauge.Type.STANDARD, this, resource, 6, 13));
        this.addGuiElement(new GuiRateBar(this, new GuiRateBar.IRateInfoHandler() {
            @Override
            public String getTooltip() {
                return LangUtils.localize("gui.receiving") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)GuiMatrixStats.this.tileEntity).getLastInput()) + "/t";
            }
            
            @Override
            public double getLevel() {
                return (((TileEntityInductionCasing)GuiMatrixStats.this.tileEntity).structure == null) ? 0.0 : (((TileEntityInductionCasing)GuiMatrixStats.this.tileEntity).getLastInput() / ((SynchronizedMatrixData)((TileEntityInductionCasing)GuiMatrixStats.this.tileEntity).structure).getTransferCap());
            }
        }, resource, 30, 13));
        this.addGuiElement(new GuiRateBar(this, new GuiRateBar.IRateInfoHandler() {
            @Override
            public String getTooltip() {
                return LangUtils.localize("gui.outputting") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)GuiMatrixStats.this.tileEntity).getLastOutput()) + "/t";
            }
            
            @Override
            public double getLevel() {
                return (((TileEntityInductionCasing)GuiMatrixStats.this.tileEntity).structure == null) ? 0.0 : (((TileEntityInductionCasing)GuiMatrixStats.this.tileEntity).getLastOutput() / ((SynchronizedMatrixData)((TileEntityInductionCasing)GuiMatrixStats.this.tileEntity).structure).getTransferCap());
            }
        }, resource, 38, 13));
        this.addGuiElement(new GuiEnergyInfo(() -> Arrays.asList(LangUtils.localize("gui.storing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getEnergy(), ((TileEntityInductionCasing)this.tileEntity).getMaxEnergy()), LangUtils.localize("gui.input") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getLastInput()) + "/t", LangUtils.localize("gui.output") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getLastOutput()) + "/t"), this, resource));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String stats = LangUtils.localize("gui.matrixStats");
        this.field_146289_q.func_78276_b(stats, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(stats) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.input") + ":", 53, 26, 7960953);
        this.field_146289_q.func_78276_b(MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getLastInput()) + "/" + MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getTransferCap()), 59, 35, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.output") + ":", 53, 46, 7960953);
        this.field_146289_q.func_78276_b(MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getLastOutput()) + "/" + MekanismUtils.getEnergyDisplay(((TileEntityInductionCasing)this.tileEntity).getTransferCap()), 59, 55, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.dimensions") + ":", 8, 82, 7960953);
        if (((TileEntityInductionCasing)this.tileEntity).structure != null) {
            this.field_146289_q.func_78276_b(((SynchronizedMatrixData)((TileEntityInductionCasing)this.tileEntity).structure).volWidth + " x " + ((SynchronizedMatrixData)((TileEntityInductionCasing)this.tileEntity).structure).volHeight + " x " + ((SynchronizedMatrixData)((TileEntityInductionCasing)this.tileEntity).structure).volLength, 14, 91, 4210752);
        }
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.constituents") + ":", 8, 102, 7960953);
        this.field_146289_q.func_78276_b(((TileEntityInductionCasing)this.tileEntity).getCellCount() + " " + LangUtils.localize("gui.cells"), 14, 111, 4210752);
        this.field_146289_q.func_78276_b(((TileEntityInductionCasing)this.tileEntity).getProviderCount() + " " + LangUtils.localize("gui.providers"), 14, 120, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiNull.png");
    }
}
