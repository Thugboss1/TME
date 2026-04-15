// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.util.random;

import net.minecraft.item.ItemStack;
import net.minecraft.util.WeightedRandom;

public class WeightedItemStack extends WeightedRandom.Item
{
    private final ItemStack stack;
    
    public WeightedItemStack(final ItemStack stack) {
        this(stack, 100);
    }
    
    public WeightedItemStack(final ItemStack stack, final int weight) {
        super(weight);
        this.stack = stack;
    }
    
    public ItemStack getStack() {
        if (this.stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return this.stack.func_77946_l();
    }
}
