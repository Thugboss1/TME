// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.chemical;

import mekanism.common.tile.prefab.TileEntityContainerBlock;
import java.util.List;
import mekanism.api.gas.GasTank;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiRedstoneControl;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerChemicalDissolutionChamber;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityChemicalDissolutionChamber;

@SideOnly(Side.CLIENT)
public class GuiChemicalDissolutionChamber extends GuiChemical<TileEntityChemicalDissolutionChamber>
{
    public GuiChemicalDissolutionChamber(final InventoryPlayer inventory, final TileEntityChemicalDissolutionChamber tile) {
        super(tile, new ContainerChemicalDissolutionChamber(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String multiplier = MekanismUtils.getEnergyDisplay(((TileEntityChemicalDissolutionChamber)this.tileEntity).energyPerTick);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + multiplier + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityChemicalDissolutionChamber)this.tileEntity).getMaxEnergy() - ((TileEntityChemicalDissolutionChamber)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityChemicalDissolutionChamber)this.tileEntity).injectTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 5, 4));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityChemicalDissolutionChamber)this.tileEntity).outputTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 133, 13));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 4).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 25, 35));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 24).with(GuiSlot.SlotOverlay.PLUS));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 5, 64).with(GuiSlot.SlotOverlay.MINUS));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityChemicalDissolutionChamber)GuiChemicalDissolutionChamber.this.tileEntity).getScaledProgress();
            }
        }, GuiProgress.ProgressBar.LARGE_RIGHT, this, resource, 62, 39));
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiChemicalDissolutionChamber.png");
    }
    
    @Override
    protected void drawForegroundText() {
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.chemicalDissolutionChamber.short"), 35, 4, 4210752);
    }
}
