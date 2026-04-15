// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerAlloySmelter;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityAlloySmelter;

public class GuiAlloySmelter extends GuiIEContainerBase
{
    TileEntityAlloySmelter tile;
    
    public GuiAlloySmelter(final InventoryPlayer inventoryPlayer, final TileEntityAlloySmelter tile) {
        super(new ContainerAlloySmelter(inventoryPlayer, tile));
        this.tile = tile;
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/alloy_smelter.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.tile.lastBurnTime > 0) {
            final int h = (int)(12.0f * (this.tile.burnTime / (float)this.tile.lastBurnTime));
            this.func_73729_b(this.field_147003_i + 56, this.field_147009_r + 37 + 12 - h, 179, 13 - h, 9, h);
        }
        if (this.tile.processMax > 0) {
            final int w = (int)(22.0f * ((this.tile.processMax - this.tile.process) / (float)this.tile.processMax));
            this.func_73729_b(this.field_147003_i + 84, this.field_147009_r + 35, 177, 14, w, 16);
        }
    }
}
