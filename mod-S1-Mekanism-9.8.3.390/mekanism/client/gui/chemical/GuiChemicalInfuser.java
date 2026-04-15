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
import mekanism.common.inventory.container.ContainerChemicalInfuser;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityChemicalInfuser;

@SideOnly(Side.CLIENT)
public class GuiChemicalInfuser extends GuiChemical<TileEntityChemicalInfuser>
{
    public GuiChemicalInfuser(final InventoryPlayer inventory, final TileEntityChemicalInfuser tile) {
        super(tile, new ContainerChemicalInfuser(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String usage = MekanismUtils.getEnergyDisplay(((TileEntityChemicalInfuser)this.tileEntity).clientEnergyUsed);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + usage + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityChemicalInfuser)this.tileEntity).getMaxEnergy() - ((TileEntityChemicalInfuser)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityChemicalInfuser)this.tileEntity).leftTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 25, 13));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityChemicalInfuser)this.tileEntity).centerTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 79, 4));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityChemicalInfuser)this.tileEntity).rightTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 133, 13));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 4).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 55).with(GuiSlot.SlotOverlay.MINUS));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 4, 55).with(GuiSlot.SlotOverlay.MINUS));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 79, 64).with(GuiSlot.SlotOverlay.PLUS));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityChemicalInfuser)GuiChemicalInfuser.this.tileEntity).getActive() ? 1.0 : 0.0;
            }
        }, GuiProgress.ProgressBar.SMALL_RIGHT, this, resource, 45, 38));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityChemicalInfuser)GuiChemicalInfuser.this.tileEntity).getActive() ? 1.0 : 0.0;
            }
        }, GuiProgress.ProgressBar.SMALL_LEFT, this, resource, 99, 38));
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiChemicalInfuser.png");
    }
    
    @Override
    protected void drawForegroundText() {
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.chemicalInfuser.short"), 5, 5, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 4, 4210752);
    }
}
