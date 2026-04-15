// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.container;

import thelm.packagedauto.slot.SlotRemoveOnly;
import thelm.packagedauto.slot.SlotBase;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import thelm.packagedauto.slot.SlotSingleStack;
import net.minecraft.entity.player.InventoryPlayer;
import thelm.packagedauto.tile.TilePackager;

public class ContainerPackager extends ContainerTileBase<TilePackager>
{
    public ContainerPackager(final InventoryPlayer player, final TilePackager tile) {
        super(player, tile);
        this.func_75146_a((Slot)new SlotSingleStack((IInventory)this.inventory, 10, 134, 17));
        this.func_75146_a((Slot)new SlotBase((IInventory)this.inventory, 11, 8, 53));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a((Slot)new SlotBase((IInventory)this.inventory, j + i * 3, 44 + j * 18, 17 + i * 18));
            }
        }
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.inventory, 9, 134, 53));
        this.setupPlayerInventory();
    }
}
