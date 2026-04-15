// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotRestrictedInput;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.tile.storage.TileChest;
import appeng.container.AEBaseContainer;

public class ContainerChest extends AEBaseContainer
{
    private final TileChest chest;
    
    public ContainerChest(final InventoryPlayer ip, final TileChest chest) {
        super(ip, chest, null);
        this.chest = chest;
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.STORAGE_CELLS, this.chest.getInternalInventory(), 1, 80, 37, this.getInventoryPlayer()));
        this.bindPlayerInventory(ip, 0, 84);
    }
}
