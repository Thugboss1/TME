// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import net.minecraftforge.fluids.FluidTank;
import java.util.Arrays;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.UnitDisplayUtils;
import java.util.List;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiHeatInfo;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiEnergyInfo;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.generators.common.inventory.container.ContainerHeatGenerator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.TileEntityHeatGenerator;
import mekanism.client.gui.GuiMekanismTile;

@SideOnly(Side.CLIENT)
public class GuiHeatGenerator extends GuiMekanismTile<TileEntityHeatGenerator>
{
    public GuiHeatGenerator(final InventoryPlayer inventory, final TileEntityHeatGenerator tile) {
        super((TileEntityContainerBlock)tile, (Container)new ContainerHeatGenerator(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement((GuiElement)new GuiRedstoneControl((IGuiWrapper)this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement((GuiElement)new GuiSecurityTab((IGuiWrapper)this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement((GuiElement)new GuiEnergyInfo(() -> Arrays.asList(LangUtils.localize("gui.producing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityHeatGenerator)this.tileEntity).producingEnergy) + "/t", LangUtils.localize("gui.maxOutput") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityHeatGenerator)this.tileEntity).getMaxOutput()) + "/t"), (IGuiWrapper)this, resource));
        this.addGuiElement((GuiElement)new GuiFluidGauge(() -> ((TileEntityHeatGenerator)this.tileEntity).lavaTank, GuiGauge.Type.WIDE, (IGuiWrapper)this, resource, 55, 18));
        this.addGuiElement((GuiElement)new GuiPowerBar((IGuiWrapper)this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 15));
        this.addGuiElement((GuiElement)new GuiSlot(GuiSlot.SlotType.NORMAL, (IGuiWrapper)this, resource, 16, 34));
        this.addGuiElement((GuiElement)new GuiSlot(GuiSlot.SlotType.NORMAL, (IGuiWrapper)this, resource, 142, 34).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement((GuiElement)new GuiHeatInfo(() -> {
            final UnitDisplayUtils.TemperatureUnit unit = UnitDisplayUtils.TemperatureUnit.values()[((UnitDisplayUtils.TempType)MekanismConfig.current().general.tempUnit.val()).ordinal()];
            final String transfer = UnitDisplayUtils.getDisplayShort(((TileEntityHeatGenerator)this.tileEntity).lastTransferLoss, false, unit);
            final String environment = UnitDisplayUtils.getDisplayShort(((TileEntityHeatGenerator)this.tileEntity).lastEnvironmentLoss, false, unit);
            return Arrays.asList(LangUtils.localize("gui.transferred") + ": " + transfer + "/t", LangUtils.localize("gui.dissipated") + ": " + environment + "/t");
        }, (IGuiWrapper)this, resource));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityHeatGenerator)this.tileEntity).func_70005_c_(), 45, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiHeatGenerator.png");
    }
}
