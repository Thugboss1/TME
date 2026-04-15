// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.container.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class SlotType extends SlotFiltered
{
    public SlotType(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition, final Class<?> clazz) {
        super(inventoryIn, index, xPosition, yPosition, stack -> clazz.isAssignableFrom(stack.func_77973_b().getClass()));
    }
}
