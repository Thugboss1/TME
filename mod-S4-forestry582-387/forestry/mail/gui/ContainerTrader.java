// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import forestry.api.mail.IMailAddress;
import forestry.core.gui.slots.SlotOutput;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotForestry;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.mail.tiles.TileTrader;
import forestry.core.gui.ContainerTile;

public class ContainerTrader extends ContainerTile<TileTrader>
{
    public ContainerTrader(final InventoryPlayer player, final TileTrader tile) {
        super(tile, player, 33, 138);
        this.func_75146_a(new SlotForestry((IInventory)this.tile, 0, 78, 109).blockShift());
        for (int row = 0; row < 2; ++row) {
            for (int col = 0; col < 2; ++col) {
                this.func_75146_a(new SlotForestry((IInventory)this.tile, 1 + col + row * 2, 69 + col * 18, 55 + row * 18).blockShift());
            }
        }
        for (int row = 0; row < 2; ++row) {
            for (int col = 0; col < 2; ++col) {
                this.func_75146_a(new SlotFiltered((T)this.tile, 11 + col + row * 2, 15 + col * 18, 37 + row * 18));
            }
        }
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 2; ++col) {
                this.func_75146_a(new SlotFiltered((T)this.tile, 5 + col + row * 2, 15 + col * 18, 73 + row * 18));
            }
        }
        final int bufCols = 5;
        for (int row2 = 0; row2 < 3; ++row2) {
            for (int col2 = 0; col2 < 5; ++col2) {
                this.func_75146_a(new SlotOutput((IInventory)this.tile, 15 + col2 + row2 * 5, 123 + col2 * 18, 19 + row2 * 18));
            }
        }
        for (int row2 = 0; row2 < 2; ++row2) {
            for (int col2 = 0; col2 < 5; ++col2) {
                this.func_75146_a(new SlotFiltered((T)this.tile, 30 + col2 + row2 * 5, 123 + col2 * 18, 91 + row2 * 18));
            }
        }
    }
    
    public IMailAddress getAddress() {
        return ((TileTrader)this.tile).getAddress();
    }
}
