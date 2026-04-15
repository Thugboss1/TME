// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.inventory;

import javax.annotation.Nonnull;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class InventorySlot
{
    public final IItemSelector itemSelector;
    public final int xDisplay;
    public final int yDisplay;
    public ItemStack stack;
    
    public InventorySlot(final Class<? extends Item> cls, final int xDisplay, final int yDisplay) {
        this(item -> cls.isInstance(item.func_77973_b()), xDisplay, yDisplay);
    }
    
    public InventorySlot(final IItemSelector selector, final int xDisplay, final int yDisplay) {
        this.stack = ItemStack.field_190927_a;
        this.itemSelector = selector;
        this.xDisplay = xDisplay;
        this.yDisplay = yDisplay;
    }
    
    public InventorySlot(final int xDisplay, final int yDisplay) {
        this((IItemSelector)null, xDisplay, yDisplay);
    }
    
    public InventorySlot(final Item item, final int xDisplay, final int yDisplay) {
        this(stack -> item.equals(stack.func_77973_b()), xDisplay, yDisplay);
    }
    
    public interface IInventorySlotInventory extends IInventory
    {
        InventorySlot[] getSlots();
    }
    
    public interface IItemSelector
    {
        boolean isItemAllowed(@Nonnull final ItemStack p0);
    }
}
