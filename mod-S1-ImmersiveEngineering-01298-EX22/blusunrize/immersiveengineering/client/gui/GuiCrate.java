// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerCrate;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenCrate;
import net.minecraft.entity.player.InventoryPlayer;

public class GuiCrate extends GuiIEContainerBase
{
    public GuiCrate(final InventoryPlayer inventoryPlayer, final TileEntityWoodenCrate tile) {
        super(new ContainerCrate(inventoryPlayer, tile));
        this.field_147000_g = 168;
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((ContainerCrate)this.field_147002_h).tile.func_145748_c_().func_150260_c(), 8, 6, 657930);
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/crate.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
