// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileMoistener;
import forestry.core.gui.GuiForestryTitled;

public class GuiMoistener extends GuiForestryTitled<ContainerMoistener>
{
    private final TileMoistener tile;
    
    public GuiMoistener(final InventoryPlayer inventory, final TileMoistener tile) {
        super("textures/gui/moistener.png", new ContainerMoistener(inventory, tile), tile);
        this.tile = tile;
        this.widgetManager.add(new TankWidget(this.widgetManager, 16, 16, 0));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        if (this.tile.isProducing()) {
            final int i1 = this.tile.getProductionProgressScaled(16);
            this.func_73729_b(this.field_147003_i + 124, this.field_147009_r + 36, 176, 74, 16 - i1, 16);
        }
        if (this.tile.isWorking()) {
            final int i1 = this.tile.getConsumptionProgressScaled(54);
            this.func_73729_b(this.field_147003_i + 93, this.field_147009_r + 18 + i1, 176, 92 + i1, 29, 54 - i1);
        }
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("moistener");
    }
}
