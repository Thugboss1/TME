// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.container;

import thelm.packagedauto.slot.SlotRemoveOnly;
import thelm.packageddraconic.slot.SlotFusionCrafterRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import thelm.packagedauto.slot.SlotBase;
import thelm.packagedauto.tile.TileBase;
import net.minecraft.entity.player.InventoryPlayer;
import thelm.packageddraconic.tile.TileFusionCrafter;
import thelm.packagedauto.container.ContainerTileBase;

public class ContainerFusionCrafter extends ContainerTileBase<TileFusionCrafter>
{
    public ContainerFusionCrafter(final InventoryPlayer playerInventory, final TileFusionCrafter tile) {
        super(playerInventory, (TileBase)tile);
        this.func_75146_a((Slot)new SlotBase((IInventory)this.inventory, 2, 8, 53));
        this.func_75146_a((Slot)new SlotFusionCrafterRemoveOnly(tile, 0, 53, 35));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.inventory, 1, 107, 35));
        this.setupPlayerInventory();
    }
}
