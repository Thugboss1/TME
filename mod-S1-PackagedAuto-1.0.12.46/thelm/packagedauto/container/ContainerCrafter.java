// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.container;

import thelm.packagedauto.slot.SlotRemoveOnly;
import thelm.packagedauto.slot.SlotCrafterRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import thelm.packagedauto.slot.SlotBase;
import net.minecraft.entity.player.InventoryPlayer;
import thelm.packagedauto.tile.TileCrafter;

public class ContainerCrafter extends ContainerTileBase<TileCrafter>
{
    public ContainerCrafter(final InventoryPlayer playerInventory, final TileCrafter tile) {
        super(playerInventory, tile);
        this.func_75146_a((Slot)new SlotBase((IInventory)this.inventory, 10, 8, 53));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a((Slot)new SlotCrafterRemoveOnly(tile, i * 3 + j, 44 + j * 18, 17 + i * 18));
            }
        }
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.inventory, 9, 134, 35));
        this.setupPlayerInventory();
    }
}
