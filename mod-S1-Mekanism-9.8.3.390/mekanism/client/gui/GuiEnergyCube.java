// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.api.energy.IStrictEnergyStorage;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.gauge.GuiEnergyGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.tab.GuiTransporterConfigTab;
import mekanism.client.gui.element.tab.GuiSideConfigurationTab;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerEnergyCube;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityEnergyCube;

@SideOnly(Side.CLIENT)
public class GuiEnergyCube extends GuiMekanismTile<TileEntityEnergyCube>
{
    public GuiEnergyCube(final InventoryPlayer inventory, final TileEntityEnergyCube tile) {
        super(tile, new ContainerEnergyCube(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSideConfigurationTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiTransporterConfigTab(this, 34, this.tileEntity, resource));
        this.addGuiElement(new GuiEnergyGauge(() -> (TileEntityEnergyCube)this.tileEntity, GuiGauge.Type.WIDE, this, resource, 55, 18));
        this.addGuiElement(new GuiEnergyInfo(() -> Arrays.asList(LangUtils.localize("gui.storing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityEnergyCube)this.tileEntity).getEnergy(), ((TileEntityEnergyCube)this.tileEntity).getMaxEnergy()), LangUtils.localize("gui.maxOutput") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityEnergyCube)this.tileEntity).getMaxOutput()) + "/t"), this, resource));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.INPUT, this, resource, 16, 34).with(GuiSlot.SlotOverlay.MINUS));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.OUTPUT, this, resource, 142, 34).with(GuiSlot.SlotOverlay.PLUS));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityEnergyCube)this.tileEntity).func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(((TileEntityEnergyCube)this.tileEntity).func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiEnergyCube.png");
    }
}
