// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.IFluidTank;
import blusunrize.immersiveengineering.client.ClientUtils;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerRefinery;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRefinery;

public class GuiRefinery extends GuiIEContainerBase
{
    TileEntityRefinery tile;
    
    public GuiRefinery(final InventoryPlayer inventoryPlayer, final TileEntityRefinery tile) {
        super(new ContainerRefinery(inventoryPlayer, tile));
        this.tile = tile;
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        final ArrayList<String> tooltip = new ArrayList<String>();
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[0], this.field_147003_i + 13, this.field_147009_r + 20, 16, 47, 177, 31, 20, 51, mx, my, "immersiveengineering:textures/gui/refinery.png", tooltip);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[1], this.field_147003_i + 61, this.field_147009_r + 20, 16, 47, 177, 31, 20, 51, mx, my, "immersiveengineering:textures/gui/refinery.png", tooltip);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[2], this.field_147003_i + 109, this.field_147009_r + 20, 16, 47, 177, 31, 20, 51, mx, my, "immersiveengineering:textures/gui/refinery.png", tooltip);
        if (mx > this.field_147003_i + 157 && mx < this.field_147003_i + 164 && my > this.field_147009_r + 21 && my < this.field_147009_r + 67) {
            tooltip.add(this.tile.getEnergyStored(null) + "/" + this.tile.getMaxEnergyStored(null) + " IF");
        }
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, this.field_147003_i + this.field_146999_f, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/refinery.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        final int stored = (int)(46.0f * (this.tile.getEnergyStored(null) / (float)this.tile.getMaxEnergyStored(null)));
        ClientUtils.drawGradientRect(this.field_147003_i + 157, this.field_147009_r + 21 + (46 - stored), this.field_147003_i + 164, this.field_147009_r + 67, -4909824, -10482944);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[0], this.field_147003_i + 13, this.field_147009_r + 20, 16, 47, 177, 31, 20, 51, mx, my, "immersiveengineering:textures/gui/refinery.png", null);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[1], this.field_147003_i + 61, this.field_147009_r + 20, 16, 47, 177, 31, 20, 51, mx, my, "immersiveengineering:textures/gui/refinery.png", null);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[2], this.field_147003_i + 109, this.field_147009_r + 20, 16, 47, 177, 31, 20, 51, mx, my, "immersiveengineering:textures/gui/refinery.png", null);
    }
}
