// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.inventory;

import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import slimeknights.mantle.tileentity.TileInventory;

public class ContainerSimpleChest extends BaseContainer<TileInventory>
{
    public ContainerSimpleChest(final TileInventory tile, final int rows, final int columns, final InventoryPlayer playerInventory) {
        super(tile);
        int index = 0;
        for (int i = 0; i < rows; ++i) {
            for (int j = 0; j < columns && index <= tile.func_70302_i_(); ++index, ++j) {
                this.func_75146_a(this.createSlot((IInventory)tile, index, 8 + j * 18, 18 + i * 18));
            }
        }
        this.addPlayerInventory(playerInventory, 17, 86);
    }
    
    protected Slot createSlot(final IInventory inventory, final int index, final int x, final int y) {
        return new Slot(inventory, index, x, y);
    }
}
