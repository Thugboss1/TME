// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.inventory;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotOut extends Slot
{
    public SlotOut(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
        super(inventoryIn, index, xPosition, yPosition);
    }
    
    public boolean func_75214_a(@Nonnull final ItemStack stack) {
        return false;
    }
}
