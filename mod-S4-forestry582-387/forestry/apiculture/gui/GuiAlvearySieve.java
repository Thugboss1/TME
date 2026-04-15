// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.apiculture.multiblock.TileAlvearySieve;
import forestry.core.gui.GuiForestryTitled;

public class GuiAlvearySieve extends GuiForestryTitled<ContainerAlvearySieve>
{
    private final TileAlvearySieve tile;
    
    public GuiAlvearySieve(final InventoryPlayer inventory, final TileAlvearySieve tile) {
        super("textures/gui/sieve.png", new ContainerAlvearySieve(inventory, tile), tile);
        this.tile = tile;
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
    }
}
