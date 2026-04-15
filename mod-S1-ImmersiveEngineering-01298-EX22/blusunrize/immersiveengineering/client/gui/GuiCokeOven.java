// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import net.minecraftforge.fluids.IFluidTank;
import blusunrize.immersiveengineering.client.ClientUtils;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerCokeOven;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityCokeOven;

public class GuiCokeOven extends GuiIEContainerBase
{
    TileEntityCokeOven tile;
    
    public GuiCokeOven(final InventoryPlayer inventoryPlayer, final TileEntityCokeOven tile) {
        super(new ContainerCokeOven(inventoryPlayer, tile));
        this.tile = tile;
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        final ArrayList<String> tooltip = new ArrayList<String>();
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tank, this.field_147003_i + 129, this.field_147009_r + 20, 16, 47, 176, 31, 20, 51, mx, my, "immersiveengineering:textures/gui/coke_oven.png", tooltip);
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, this.field_147003_i + this.field_146999_f, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/coke_oven.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.tile.processMax > 0 && this.tile.process > 0) {
            final int h = (int)(12.0f * (this.tile.process / (float)this.tile.processMax));
            this.func_73729_b(this.field_147003_i + 59, this.field_147009_r + 37 + 12 - h, 179, 13 - h, 9, h);
        }
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tank, this.field_147003_i + 129, this.field_147009_r + 20, 16, 47, 176, 31, 20, 51, mx, my, "immersiveengineering:textures/gui/coke_oven.png", null);
    }
}
