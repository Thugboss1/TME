// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import net.minecraftforge.fluids.FluidTank;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.GuiSlot;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerFluidicPlenisher;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityFluidicPlenisher;

@SideOnly(Side.CLIENT)
public class GuiFluidicPlenisher extends GuiMekanismTile<TileEntityFluidicPlenisher>
{
    public GuiFluidicPlenisher(final InventoryPlayer inventory, final TileEntityFluidicPlenisher tile) {
        super(tile, new ContainerFluidicPlenisher(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 27, 19));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 27, 50));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.POWER, this, resource, 142, 34).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiPowerBar(this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 15));
        this.addGuiElement(new GuiFluidGauge(() -> ((TileEntityFluidicPlenisher)this.tileEntity).fluidTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 6, 13));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String multiplier = MekanismUtils.getEnergyDisplay(((TileEntityFluidicPlenisher)this.tileEntity).energyPerTick);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + multiplier + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityFluidicPlenisher)this.tileEntity).getMaxEnergy() - ((TileEntityFluidicPlenisher)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(this.tileEntity.func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 94 + 2, 4210752);
        this.field_146289_q.func_78276_b(MekanismUtils.getEnergyDisplay(((TileEntityFluidicPlenisher)this.tileEntity).getEnergy(), ((TileEntityFluidicPlenisher)this.tileEntity).getMaxEnergy()), 51, 26, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.finished") + ": " + LangUtils.transYesNo(((TileEntityFluidicPlenisher)this.tileEntity).finishedCalc), 51, 35, 52480);
        final FluidStack fluid = ((TileEntityFluidicPlenisher)this.tileEntity).fluidTank.getFluid();
        this.field_146289_q.func_78276_b((fluid != null) ? (LangUtils.localizeFluidStack(fluid) + ": " + fluid.amount) : LangUtils.localize("gui.noFluid"), 51, 44, 52480);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiElectricPump.png");
    }
}
