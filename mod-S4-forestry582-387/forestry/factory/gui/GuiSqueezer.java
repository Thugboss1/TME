// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.circuits.ISocketable;
import forestry.core.gui.widgets.SocketWidget;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileSqueezer;
import forestry.core.gui.GuiForestryTitled;

public class GuiSqueezer extends GuiForestryTitled<ContainerSqueezer>
{
    private final TileSqueezer tile;
    
    public GuiSqueezer(final InventoryPlayer inventory, final TileSqueezer tile) {
        super("textures/gui/squeezersocket.png", new ContainerSqueezer(inventory, tile), tile);
        this.tile = tile;
        this.widgetManager.add(new TankWidget(this.widgetManager, 122, 18, 0));
        this.widgetManager.add(new SocketWidget(this.widgetManager, 75, 20, tile, 0));
    }
    
    @Override
    protected void drawWidgets() {
        final int progress = this.tile.getProgressScaled(43);
        this.func_73729_b(75, 41, 176, 60, progress, 18);
        super.drawWidgets();
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addPowerLedger(this.tile.getEnergyManager());
        this.addHintLedger("squeezer");
    }
}
