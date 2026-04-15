// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.gui.widgets.Widget;
import forestry.core.circuits.ISocketable;
import forestry.core.gui.widgets.SocketWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileCentrifuge;
import forestry.core.gui.GuiForestryTitled;

public class GuiCentrifuge extends GuiForestryTitled<ContainerCentrifuge>
{
    private final TileCentrifuge tile;
    
    public GuiCentrifuge(final InventoryPlayer inventory, final TileCentrifuge tile) {
        super("textures/gui/centrifugesocket2.png", new ContainerCentrifuge(inventory, tile), tile);
        this.tile = tile;
        this.widgetManager.add(new SocketWidget(this.widgetManager, 79, 37, tile, 0));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final int progress = this.tile.getProgressScaled(16);
        this.func_73729_b(this.field_147003_i + 43, this.field_147009_r + 36 + 17 - progress, 176, 17 - progress, 4, progress);
        this.func_73729_b(this.field_147003_i + 67, this.field_147009_r + 36 + 17 - progress, 176, 17 - progress, 4, progress);
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("centrifuge");
        this.addPowerLedger(this.tile.getEnergyManager());
    }
}
