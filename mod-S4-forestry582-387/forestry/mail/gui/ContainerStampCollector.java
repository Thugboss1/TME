// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.mail.tiles.TileStampCollector;
import forestry.core.gui.ContainerTile;

public class ContainerStampCollector extends ContainerTile<TileStampCollector>
{
    public ContainerStampCollector(final InventoryPlayer player, final TileStampCollector tile) {
        super(tile, player, 8, 111);
        this.func_75146_a(new SlotFiltered((T)tile, 0, 80, 19));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new SlotOutput((IInventory)tile, j + i * 9 + 1, 8 + j * 18, 46 + i * 18));
            }
        }
    }
}
