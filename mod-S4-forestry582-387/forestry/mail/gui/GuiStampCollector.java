// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import forestry.api.core.IErrorLogicSource;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.mail.tiles.TileStampCollector;
import forestry.core.gui.GuiForestry;

public class GuiStampCollector extends GuiForestry<ContainerStampCollector>
{
    private final TileStampCollector tile;
    
    public GuiStampCollector(final InventoryPlayer player, final TileStampCollector tile) {
        super("textures/gui/philatelist.png", new ContainerStampCollector(player, tile));
        this.tile = tile;
        this.field_146999_f = 176;
        this.field_147000_g = 193;
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("philatelist");
    }
}
