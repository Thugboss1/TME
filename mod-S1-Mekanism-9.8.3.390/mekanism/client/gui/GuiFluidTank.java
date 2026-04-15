// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import net.minecraftforge.fluids.FluidTank;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.client.gui.element.GuiContainerEditMode;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerFluidTank;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityFluidTank;

@SideOnly(Side.CLIENT)
public class GuiFluidTank extends GuiMekanismTile<TileEntityFluidTank>
{
    public GuiFluidTank(final InventoryPlayer inventory, final TileEntityFluidTank tile) {
        super(tile, new ContainerFluidTank(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiContainerEditMode(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiFluidGauge(() -> ((TileEntityFluidTank)this.tileEntity).fluidTank, GuiGauge.Type.WIDE, (IGuiWrapper)this, resource, 48, 18));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 145, 18).with(GuiSlot.SlotOverlay.INPUT));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 145, 50).with(GuiSlot.SlotOverlay.OUTPUT));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityFluidTank)this.tileEntity).func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(((TileEntityFluidTank)this.tileEntity).func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiBlank.png");
    }
}
