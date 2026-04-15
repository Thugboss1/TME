// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import net.minecraftforge.fluids.FluidTank;
import java.util.List;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiHeatInfo;
import java.util.Collections;
import mekanism.common.util.LangUtils;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.UnitDisplayUtils;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerThermalEvaporationController;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityThermalEvaporationController;

@SideOnly(Side.CLIENT)
public class GuiThermalEvaporationController extends GuiMekanismTile<TileEntityThermalEvaporationController>
{
    public GuiThermalEvaporationController(final InventoryPlayer inventory, final TileEntityThermalEvaporationController tile) {
        super(tile, new ContainerThermalEvaporationController(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiFluidGauge(() -> ((TileEntityThermalEvaporationController)this.tileEntity).inputTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 6, 13));
        this.addGuiElement(new GuiFluidGauge(() -> ((TileEntityThermalEvaporationController)this.tileEntity).outputTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 152, 13));
        this.addGuiElement(new GuiHeatInfo(() -> {
            final UnitDisplayUtils.TemperatureUnit unit = UnitDisplayUtils.TemperatureUnit.values()[MekanismConfig.current().general.tempUnit.val().ordinal()];
            final String environment = UnitDisplayUtils.getDisplayShort(((TileEntityThermalEvaporationController)this.tileEntity).totalLoss * unit.intervalSize, false, unit);
            return Collections.singletonList(LangUtils.localize("gui.dissipated") + ": " + environment + "/t");
        }, this, resource));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 4, 4210752);
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(this.tileEntity.func_70005_c_()) / 2, 4, 4210752);
        this.field_146289_q.func_78276_b(this.getStruct(), 50, 21, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.height") + ": " + ((TileEntityThermalEvaporationController)this.tileEntity).height, 50, 30, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.temp") + ": " + this.getTemp(), 50, 39, 52480);
        this.renderScaledText(LangUtils.localize("gui.production") + ": " + Math.round(((TileEntityThermalEvaporationController)this.tileEntity).lastGain * 100.0) / 100.0 + " mB/t", 50, 48, 52480, 76);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (xAxis >= 7 && xAxis <= 23 && yAxis >= 14 && yAxis <= 72) {
            final FluidStack fluid = ((TileEntityThermalEvaporationController)this.tileEntity).inputTank.getFluid();
            this.displayTooltip((fluid != null) ? (LangUtils.localizeFluidStack(fluid) + ": " + ((TileEntityThermalEvaporationController)this.tileEntity).inputTank.getFluidAmount()) : LangUtils.localize("gui.empty"), xAxis, yAxis);
        }
        else if (xAxis >= 153 && xAxis <= 169 && yAxis >= 14 && yAxis <= 72) {
            final FluidStack fluid = ((TileEntityThermalEvaporationController)this.tileEntity).outputTank.getFluid();
            this.displayTooltip((fluid != null) ? (LangUtils.localizeFluidStack(fluid) + ": " + ((TileEntityThermalEvaporationController)this.tileEntity).outputTank.getFluidAmount()) : LangUtils.localize("gui.empty"), xAxis, yAxis);
        }
        else if (xAxis >= 49 && xAxis <= 127 && yAxis >= 64 && yAxis <= 72) {
            this.displayTooltip(this.getTemp(), xAxis, yAxis);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    private String getStruct() {
        if (((TileEntityThermalEvaporationController)this.tileEntity).structured) {
            return LangUtils.localize("gui.formed");
        }
        if (((TileEntityThermalEvaporationController)this.tileEntity).controllerConflict) {
            return LangUtils.localize("gui.conflict");
        }
        return LangUtils.localize("gui.incomplete");
    }
    
    private String getTemp() {
        return MekanismUtils.getTemperatureDisplay(((TileEntityThermalEvaporationController)this.tileEntity).getTemperature(), UnitDisplayUtils.TemperatureUnit.AMBIENT);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.func_73729_b(this.field_147003_i + 49, this.field_147009_r + 64, 176, 59, ((TileEntityThermalEvaporationController)this.tileEntity).getScaledTempLevel(78), 8);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiThermalEvaporationController.png");
    }
}
