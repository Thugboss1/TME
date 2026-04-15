// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.chemical;

import mekanism.common.tile.prefab.TileEntityContainerBlock;
import java.util.List;
import net.minecraftforge.fluids.FluidTank;
import mekanism.api.gas.GasTank;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.GuiBucketIO;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiRedstoneControl;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerChemicalWasher;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityChemicalWasher;

@SideOnly(Side.CLIENT)
public class GuiChemicalWasher extends GuiChemical<TileEntityChemicalWasher>
{
    public GuiChemicalWasher(final InventoryPlayer inventory, final TileEntityChemicalWasher tile) {
        super(tile, new ContainerChemicalWasher(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiBucketIO(this, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String usage = MekanismUtils.getEnergyDisplay(((TileEntityChemicalWasher)this.tileEntity).clientEnergyUsed);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + usage + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityChemicalWasher)this.tileEntity).getMaxEnergy() - ((TileEntityChemicalWasher)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiFluidGauge(() -> ((TileEntityChemicalWasher)this.tileEntity).fluidTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 5, 4));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityChemicalWasher)this.tileEntity).inputTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 26, 13));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityChemicalWasher)this.tileEntity).outputTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 133, 13));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 4).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 55).with(GuiSlot.SlotOverlay.MINUS));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityChemicalWasher)GuiChemicalWasher.this.tileEntity).getActive() ? 1.0 : 0.0;
            }
        }, GuiProgress.ProgressBar.LARGE_RIGHT, this, resource, 62, 38));
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiChemicalWasher.png");
    }
    
    @Override
    protected void drawForegroundText() {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 45, 4, 4210752);
    }
}
