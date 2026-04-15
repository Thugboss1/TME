// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.inventory;

import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.item.ItemPotion;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class SlotPotion extends SlotItemHandler
{
    private final int index;
    
    public SlotPotion(final IItemHandler inventoryIn, final int index, final int xPosition, final int yPosition) {
        super(inventoryIn, index, xPosition, yPosition);
        this.index = index;
    }
    
    public boolean func_75214_a(@Nonnull final ItemStack stack) {
        return stack.func_77973_b() instanceof ItemPotion && super.func_75214_a(stack);
    }
    
    @Nonnull
    public ItemStack func_75209_a(final int amount) {
        return super.func_75209_a(1);
    }
    
    public int func_178170_b(@Nonnull final ItemStack stack) {
        final ItemStack maxAdd = stack.func_77946_l();
        final int maxInput = 4;
        maxAdd.func_190920_e(maxInput);
        final IItemHandler handler = this.getItemHandler();
        final ItemStack currentStack = handler.getStackInSlot(this.index);
        if (handler instanceof IItemHandlerModifiable) {
            final IItemHandlerModifiable handlerModifiable = (IItemHandlerModifiable)handler;
            handlerModifiable.setStackInSlot(this.index, ItemStack.field_190927_a);
            final ItemStack remainder = handlerModifiable.insertItem(this.index, maxAdd, true);
            handlerModifiable.setStackInSlot(this.index, currentStack);
            return maxInput - remainder.func_190916_E();
        }
        final ItemStack remainder2 = handler.insertItem(this.index, maxAdd, true);
        final int current = currentStack.func_190916_E();
        final int added = maxInput - remainder2.func_190916_E();
        return current + added;
    }
}
