// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.apiculture.multiblock.TileAlvearySwarmer;
import forestry.core.gui.GuiForestryTitled;

public class GuiAlvearySwarmer extends GuiForestryTitled<ContainerAlvearySwarmer>
{
    private final TileAlvearySwarmer tile;
    
    public GuiAlvearySwarmer(final InventoryPlayer inventory, final TileAlvearySwarmer tile) {
        super("textures/gui/swarmer.png", new ContainerAlvearySwarmer(inventory, tile), tile);
        this.tile = tile;
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
    }
}
