// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiHeatInfo;
import java.util.Collections;
import mekanism.common.util.LangUtils;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.UnitDisplayUtils;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.GuiSlot;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerFuelwoodHeater;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityFuelwoodHeater;

@SideOnly(Side.CLIENT)
public class GuiFuelwoodHeater extends GuiMekanismTile<TileEntityFuelwoodHeater>
{
    public GuiFuelwoodHeater(final InventoryPlayer inventory, final TileEntityFuelwoodHeater tile) {
        super(tile, new ContainerFuelwoodHeater(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 14, 28));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiHeatInfo(() -> {
            final UnitDisplayUtils.TemperatureUnit unit = UnitDisplayUtils.TemperatureUnit.values()[MekanismConfig.current().general.tempUnit.val().ordinal()];
            final String environment = UnitDisplayUtils.getDisplayShort(((TileEntityFuelwoodHeater)this.tileEntity).lastEnvironmentLoss * unit.intervalSize, false, unit);
            return Collections.singletonList(LangUtils.localize("gui.dissipated") + ": " + environment + "/t");
        }, this, resource));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(this.tileEntity.func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 94 + 2, 4210752);
        this.renderScaledText(LangUtils.localize("gui.temp") + ": " + MekanismUtils.getTemperatureDisplay(((TileEntityFuelwoodHeater)this.tileEntity).temperature, UnitDisplayUtils.TemperatureUnit.AMBIENT), 50, 25, 52480, 76);
        this.renderScaledText(LangUtils.localize("gui.fuel") + ": " + ((TileEntityFuelwoodHeater)this.tileEntity).burnTime, 50, 41, 52480, 76);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        if (((TileEntityFuelwoodHeater)this.tileEntity).burnTime > 0) {
            final int displayInt = ((TileEntityFuelwoodHeater)this.tileEntity).burnTime * 13 / ((TileEntityFuelwoodHeater)this.tileEntity).maxBurnTime;
            this.func_73729_b(this.field_147003_i + 143, this.field_147009_r + 30 + 12 - displayInt, 176, 12 - displayInt, 14, displayInt + 1);
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiFuelwoodHeater.png");
    }
}
