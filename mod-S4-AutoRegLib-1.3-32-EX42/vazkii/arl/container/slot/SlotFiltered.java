// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.container.slot;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import net.minecraft.inventory.Slot;

public class SlotFiltered extends Slot
{
    private final Predicate<ItemStack> pred;
    
    public SlotFiltered(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition, final Predicate<ItemStack> pred) {
        super(inventoryIn, index, xPosition, yPosition);
        this.pred = pred;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.pred.test(stack);
    }
}
