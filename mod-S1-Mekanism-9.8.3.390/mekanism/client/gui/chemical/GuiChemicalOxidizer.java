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
import mekanism.common.inventory.container.ContainerChemicalOxidizer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityChemicalOxidizer;

@SideOnly(Side.CLIENT)
public class GuiChemicalOxidizer extends GuiChemical<TileEntityChemicalOxidizer>
{
    public GuiChemicalOxidizer(final InventoryPlayer inventory, final TileEntityChemicalOxidizer tile) {
        super(tile, new ContainerChemicalOxidizer(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String multiplier = MekanismUtils.getEnergyDisplay(((TileEntityChemicalOxidizer)this.tileEntity).energyPerTick);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + multiplier + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityChemicalOxidizer)this.tileEntity).getMaxEnergy() - ((TileEntityChemicalOxidizer)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityChemicalOxidizer)this.tileEntity).gasTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 133, 13));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 4).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 25, 35));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 24).with(GuiSlot.SlotOverlay.PLUS));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityChemicalOxidizer)GuiChemicalOxidizer.this.tileEntity).getScaledProgress();
            }
        }, GuiProgress.ProgressBar.LARGE_RIGHT, this, resource, 62, 39));
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiChemicalOxidizer.png");
    }
    
    @Override
    protected void drawForegroundText() {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 45, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
    }
}
