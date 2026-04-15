// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.gui;

import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFilteredInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.storage.inventory.ItemInventoryBackpack;
import forestry.core.gui.ContainerItemInventory;

public class ContainerBackpack extends ContainerItemInventory<ItemInventoryBackpack>
{
    public ContainerBackpack(final EntityPlayer player, final Size size, final ItemStack parent) {
        super(new ItemInventoryBackpack(player, size.getSize(), parent), player.field_71071_by, 8, 11 + size.startY + size.rows * 18);
        for (int j = 0; j < size.rows; ++j) {
            for (int k = 0; k < size.columns; ++k) {
                final int slot = k + j * size.columns;
                this.func_75146_a(new SlotFilteredInventory((T)this.inventory, slot, size.startX + k * 18, size.startY + j * 18));
            }
        }
    }
    
    public enum Size
    {
        DEFAULT(3, 5, 44, 19), 
        T2(5, 9, 8, 8);
        
        final int rows;
        final int columns;
        final int startX;
        final int startY;
        
        private Size(final int rows, final int columns, final int startX, final int startY) {
            this.rows = rows;
            this.columns = columns;
            this.startX = startX;
            this.startY = startY;
        }
        
        public int getSize() {
            return this.rows * this.columns;
        }
    }
}
