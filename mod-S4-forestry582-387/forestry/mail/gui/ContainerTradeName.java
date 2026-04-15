// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.mail.IMailAddress;
import forestry.mail.tiles.TileTrader;
import forestry.core.gui.ContainerTile;

public class ContainerTradeName extends ContainerTile<TileTrader>
{
    public ContainerTradeName(final TileTrader tile) {
        super(tile);
    }
    
    public IMailAddress getAddress() {
        return ((TileTrader)this.tile).getAddress();
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        if (((TileTrader)this.tile).isLinked()) {
            for (final Object crafter : this.field_75149_d) {
                if (crafter instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)crafter;
                    ((TileTrader)this.tile).openGui(player, player.func_184614_ca());
                }
            }
        }
    }
}
