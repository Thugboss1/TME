// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.gui;

import net.minecraft.entity.player.InventoryPlayer;
import forestry.energy.tiles.TileEnginePeat;

public class GuiEnginePeat extends GuiEngine<ContainerEnginePeat, TileEnginePeat>
{
    public GuiEnginePeat(final InventoryPlayer inventory, final TileEnginePeat tile) {
        super("textures/gui/peatengine.png", new ContainerEnginePeat(inventory, tile), tile);
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        if (((TileEnginePeat)this.tile).isBurning()) {
            final int progress = ((TileEnginePeat)this.tile).getBurnTimeRemainingScaled(12);
            this.func_73729_b(this.field_147003_i + 45, this.field_147009_r + 27 + 12 - progress, 176, 12 - progress, 14, progress + 2);
        }
    }
}
