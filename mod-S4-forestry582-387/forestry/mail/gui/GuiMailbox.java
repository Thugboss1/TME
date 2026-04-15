// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import forestry.api.core.IErrorLogicSource;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.mail.tiles.TileMailbox;
import forestry.core.gui.GuiForestry;

public class GuiMailbox extends GuiForestry<ContainerMailbox>
{
    private final TileMailbox tile;
    
    public GuiMailbox(final InventoryPlayer player, final TileMailbox tile) {
        super("textures/gui/mailbox.png", new ContainerMailbox(player, tile));
        this.tile = tile;
        this.field_146999_f = 230;
        this.field_147000_g = 227;
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("mailbox");
    }
}
