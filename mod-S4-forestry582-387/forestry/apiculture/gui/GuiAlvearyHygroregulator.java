// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.apiculture.multiblock.TileAlvearyHygroregulator;
import forestry.core.gui.GuiForestryTitled;

public class GuiAlvearyHygroregulator extends GuiForestryTitled<ContainerAlvearyHygroregulator>
{
    private final TileAlvearyHygroregulator tile;
    
    public GuiAlvearyHygroregulator(final InventoryPlayer inventory, final TileAlvearyHygroregulator tile) {
        super("textures/gui/hygroregulator.png", new ContainerAlvearyHygroregulator(inventory, tile), tile);
        this.tile = tile;
        this.widgetManager.add(new TankWidget(this.widgetManager, 104, 17, 0));
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
    }
}
