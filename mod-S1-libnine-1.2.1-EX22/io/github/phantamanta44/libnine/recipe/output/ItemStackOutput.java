// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.recipe.output;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;

public class ItemStackOutput implements IRcpOut<ItemStack>
{
    private final ItemStack stack;
    
    public ItemStackOutput(final ItemStack stack) {
        this.stack = stack;
    }
    
    public ItemStack getOutput() {
        return this.stack;
    }
    
    @Override
    public boolean isAcceptable(final ItemStack stack) {
        return stack.func_190926_b() || (ItemHandlerHelper.canItemStacksStack(stack, this.stack) && stack.func_190916_E() + this.stack.func_190916_E() <= stack.func_77976_d());
    }
}
