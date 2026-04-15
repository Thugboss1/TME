// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.recipe.input;

import io.github.phantamanta44.libnine.util.helper.ItemUtils;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import net.minecraft.item.ItemStack;

public class ItemStackInput implements IRcpIn<ItemStack>
{
    private final IDisplayableMatcher<ItemStack> matcher;
    private final int amount;
    
    public ItemStackInput(final ItemStack stack) {
        this.matcher = ItemUtils.matchesWithWildcard(stack);
        this.amount = stack.func_190916_E();
    }
    
    public ItemStackInput(final IDisplayableMatcher<ItemStack> matcher, final int amount) {
        this.matcher = matcher;
        this.amount = amount;
    }
    
    public IDisplayableMatcher<ItemStack> getMatcher() {
        return this.matcher;
    }
    
    @Override
    public boolean matches(final ItemStack input) {
        return this.matcher.test(input) && input.func_190916_E() >= this.amount;
    }
    
    @Override
    public ItemStack consume(final ItemStack input) {
        if (input.func_190916_E() == this.amount) {
            return ItemStack.field_190927_a;
        }
        input.func_190918_g(this.amount);
        return input;
    }
}
