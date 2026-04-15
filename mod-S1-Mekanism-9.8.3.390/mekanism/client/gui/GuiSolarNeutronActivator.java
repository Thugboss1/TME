// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.api.gas.GasTank;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiRedstoneControl;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerSolarNeutronActivator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntitySolarNeutronActivator;

@SideOnly(Side.CLIENT)
public class GuiSolarNeutronActivator extends GuiMekanismTile<TileEntitySolarNeutronActivator>
{
    public GuiSolarNeutronActivator(final InventoryPlayer inventory, final TileEntitySolarNeutronActivator tile) {
        super(tile, new ContainerSolarNeutronActivator(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 4, 55).with(GuiSlot.SlotOverlay.MINUS));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 55).with(GuiSlot.SlotOverlay.PLUS));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntitySolarNeutronActivator)this.tileEntity).inputTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 25, 13));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntitySolarNeutronActivator)this.tileEntity).outputTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 133, 13));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntitySolarNeutronActivator)GuiSolarNeutronActivator.this.tileEntity).getProgress();
            }
        }, GuiProgress.ProgressBar.LARGE_RIGHT, this, resource, 62, 38));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 26, 4, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 4, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiBlank.png");
    }
}
