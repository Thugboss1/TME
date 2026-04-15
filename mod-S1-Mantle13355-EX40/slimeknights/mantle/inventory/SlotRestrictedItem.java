// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.inventory;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.inventory.Slot;

public class SlotRestrictedItem extends Slot
{
    private final Item allowedItem;
    
    public SlotRestrictedItem(final Item item, final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
        super(inventoryIn, index, xPosition, yPosition);
        this.allowedItem = item;
    }
    
    public boolean func_75214_a(@Nonnull final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() == this.allowedItem;
    }
}
