// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.content.tank.SynchronizedTankData;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiElement;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.client.gui.element.GuiContainerEditMode;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerDynamicTank;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityDynamicTank;

@SideOnly(Side.CLIENT)
public class GuiDynamicTank extends GuiEmbeddedGaugeTile<TileEntityDynamicTank>
{
    public GuiDynamicTank(final InventoryPlayer inventory, final TileEntityDynamicTank tile) {
        super(tile, new ContainerDynamicTank(inventory, tile));
        this.addGuiElement(new GuiContainerEditMode(this, this.tileEntity, this.getGuiLocation()));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(this.tileEntity.func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 94 + 2, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.volume") + ": " + ((TileEntityDynamicTank)this.tileEntity).clientCapacity / 64000, 53, 26, 52480);
        final FluidStack fluidStored = (((TileEntityDynamicTank)this.tileEntity).structure != null) ? ((SynchronizedTankData)((TileEntityDynamicTank)this.tileEntity).structure).fluidStored : null;
        this.renderScaledText((fluidStored != null) ? (LangUtils.localizeFluidStack(fluidStored) + ":") : LangUtils.localize("gui.noFluid"), 53, 44, 52480, 74);
        if (fluidStored != null) {
            this.field_146289_q.func_78276_b(fluidStored.amount + "mB", 53, 53, 52480);
        }
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (xAxis >= 7 && xAxis <= 39 && yAxis >= 14 && yAxis <= 72) {
            this.displayTooltip((fluidStored != null) ? (LangUtils.localizeFluidStack(fluidStored) + ": " + fluidStored.amount + "mB") : LangUtils.localize("gui.empty"), xAxis, yAxis);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        final int scaledFluidLevel = ((TileEntityDynamicTank)this.tileEntity).getScaledFluidLevel(58L);
        if (scaledFluidLevel > 0) {
            this.displayGauge(7, 14, scaledFluidLevel, ((SynchronizedTankData)((TileEntityDynamicTank)this.tileEntity).structure).fluidStored, 0);
            this.displayGauge(23, 14, scaledFluidLevel, ((SynchronizedTankData)((TileEntityDynamicTank)this.tileEntity).structure).fluidStored, 1);
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiDynamicTank.png");
    }
    
    @Override
    protected ResourceLocation getGaugeResource() {
        return this.getGuiLocation();
    }
}
