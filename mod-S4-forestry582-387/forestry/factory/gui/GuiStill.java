// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileStill;
import forestry.core.gui.GuiForestryTitled;

public class GuiStill extends GuiForestryTitled<ContainerStill>
{
    private final TileStill tile;
    
    public GuiStill(final InventoryPlayer inventory, final TileStill tile) {
        super("textures/gui/still.png", new ContainerStill(inventory, tile), tile);
        this.tile = tile;
        this.widgetManager.add(new TankWidget(this.widgetManager, 35, 15, 0));
        this.widgetManager.add(new TankWidget(this.widgetManager, 125, 15, 1));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        this.func_73729_b(this.field_147003_i + 81, this.field_147009_r + 57, 176, 60, 14, 14);
        if (this.tile.getWorkCounter() > 0) {
            final int massRemaining = this.tile.getProgressScaled(16);
            this.func_73729_b(this.field_147003_i + 84, this.field_147009_r + 17 + massRemaining, 176, 74 + massRemaining, 4, 17 - massRemaining);
        }
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("still");
        this.addPowerLedger(this.tile.getEnergyManager());
    }
}
