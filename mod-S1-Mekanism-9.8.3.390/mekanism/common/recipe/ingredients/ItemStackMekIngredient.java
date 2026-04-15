// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.ingredients;

import net.minecraftforge.items.ItemHandlerHelper;
import java.util.Collections;
import javax.annotation.Nonnull;
import java.util.List;
import net.minecraft.item.ItemStack;

public class ItemStackMekIngredient implements IMekanismIngredient<ItemStack>
{
    private final ItemStack stack;
    private final List<ItemStack> matching;
    
    public ItemStackMekIngredient(@Nonnull final ItemStack stack) {
        this.stack = stack;
        this.matching = Collections.singletonList(this.stack);
    }
    
    public ItemStack getStack() {
        return this.stack;
    }
    
    @Nonnull
    @Override
    public List<ItemStack> getMatching() {
        return this.matching;
    }
    
    @Override
    public boolean contains(@Nonnull final ItemStack stack) {
        return ItemHandlerHelper.canItemStacksStack(this.stack, stack);
    }
    
    @Override
    public int hashCode() {
        return this.stack.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof ItemStackMekIngredient && ItemStack.func_77989_b(this.stack, ((ItemStackMekIngredient)obj).stack);
    }
}
