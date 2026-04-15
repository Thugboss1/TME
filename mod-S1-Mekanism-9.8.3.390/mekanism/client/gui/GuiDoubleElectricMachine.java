// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.tab.GuiTransporterConfigTab;
import mekanism.client.gui.element.tab.GuiSideConfigurationTab;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerDoubleElectricMachine;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.prefab.TileEntityDoubleElectricMachine;
import mekanism.common.recipe.machines.DoubleMachineRecipe;

@SideOnly(Side.CLIENT)
public class GuiDoubleElectricMachine<RECIPE extends DoubleMachineRecipe<RECIPE>> extends GuiMekanismTile<TileEntityDoubleElectricMachine<RECIPE>>
{
    public GuiDoubleElectricMachine(final InventoryPlayer inventory, final TileEntityDoubleElectricMachine<RECIPE> tile) {
        super(tile, new ContainerDoubleElectricMachine<Object>(inventory, tile));
        final ResourceLocation resource = ((TileEntityDoubleElectricMachine)this.tileEntity).guiLocation;
        this.addGuiElement(new GuiRedstoneControl(this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement(new GuiSecurityTab(this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement(new GuiSideConfigurationTab(this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement(new GuiTransporterConfigTab(this, 34, (TileEntity)this.tileEntity, resource));
        this.addGuiElement(new GuiPowerBar(this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 15));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String multiplier = MekanismUtils.getEnergyDisplay(((TileEntityDoubleElectricMachine)this.tileEntity).energyPerTick);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + multiplier + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityDoubleElectricMachine)this.tileEntity).getMaxEnergy() - ((TileEntityDoubleElectricMachine)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.INPUT, this, resource, 55, 16));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.POWER, this, resource, 30, 34).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.EXTRA, this, resource, 55, 52));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.OUTPUT_LARGE, this, resource, 111, 30));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityDoubleElectricMachine)GuiDoubleElectricMachine.this.tileEntity).getScaledProgress();
            }
        }, this.getProgressType(), this, resource, 77, 37));
    }
    
    public GuiProgress.ProgressBar getProgressType() {
        return GuiProgress.ProgressBar.BLUE;
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityDoubleElectricMachine)this.tileEntity).func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(((TileEntityDoubleElectricMachine)this.tileEntity).func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return ((TileEntityDoubleElectricMachine)this.tileEntity).guiLocation;
    }
}
