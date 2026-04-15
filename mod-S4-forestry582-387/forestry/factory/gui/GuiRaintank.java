// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileRaintank;
import forestry.core.gui.GuiForestryTitled;

public class GuiRaintank extends GuiForestryTitled<ContainerRaintank>
{
    private final TileRaintank tile;
    
    public GuiRaintank(final InventoryPlayer inventory, final TileRaintank tile) {
        super("textures/gui/raintank.png", new ContainerRaintank(inventory, tile), tile);
        this.tile = tile;
        this.widgetManager.add(new TankWidget(this.widgetManager, 53, 17, 0));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        if (this.tile.isFilling()) {
            final int progress = this.tile.getFillProgressScaled(24);
            this.func_73729_b(this.field_147003_i + 80, this.field_147009_r + 39, 176, 74, progress, 16);
        }
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("raintank");
    }
}
