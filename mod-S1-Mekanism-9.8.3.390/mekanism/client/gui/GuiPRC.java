// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import net.minecraftforge.fluids.FluidTank;
import mekanism.api.gas.GasTank;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.common.base.IUpgradeTile;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.tab.GuiTransporterConfigTab;
import mekanism.client.gui.element.tab.GuiSideConfigurationTab;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerPRC;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityPRC;

@SideOnly(Side.CLIENT)
public class GuiPRC extends GuiMekanismTile<TileEntityPRC>
{
    public GuiPRC(final InventoryPlayer inventory, final TileEntityPRC tile) {
        super(tile, new ContainerPRC(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSideConfigurationTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiTransporterConfigTab(this, 34, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final double extra = (((TileEntityPRC)this.tileEntity).getRecipe() != null) ? ((TileEntityPRC)this.tileEntity).getRecipe().extraEnergy : 0.0;
            final String multiplier = MekanismUtils.getEnergyDisplay(MekanismUtils.getEnergyPerTick((IUpgradeTile)this.tileEntity, ((TileEntityPRC)this.tileEntity).BASE_ENERGY_PER_TICK + extra));
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + multiplier + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityPRC)this.tileEntity).getMaxEnergy() - ((TileEntityPRC)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiFluidGauge(() -> ((TileEntityPRC)this.tileEntity).inputFluidTank, GuiGauge.Type.STANDARD_YELLOW, (IGuiWrapper)this, resource, 5, 10));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityPRC)this.tileEntity).inputGasTank, GuiGauge.Type.STANDARD_RED, (IGuiWrapper)this, resource, 28, 10));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityPRC)this.tileEntity).outputGasTank, GuiGauge.Type.SMALL_BLUE, (IGuiWrapper)this, resource, 140, 40));
        this.addGuiElement(new GuiPowerBar(this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 15));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.INPUT, this, resource, 53, 34));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.POWER, this, resource, 140, 18).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.OUTPUT, this, resource, 115, 34));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityPRC)GuiPRC.this.tileEntity).getScaledProgress();
            }
        }, this.getProgressType(), this, resource, 75, 37));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityPRC)this.tileEntity).func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(((TileEntityPRC)this.tileEntity).func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiBlank.png");
    }
    
    public GuiProgress.ProgressBar getProgressType() {
        return GuiProgress.ProgressBar.MEDIUM;
    }
}
