// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.recipe.type;

import io.github.phantamanta44.libnine.recipe.input.IRcpIn;
import io.github.phantamanta44.libnine.recipe.output.IRcpOut;
import net.minecraftforge.items.ItemHandlerHelper;
import io.github.phantamanta44.libnine.recipe.output.ItemStackOutput;
import io.github.phantamanta44.libnine.recipe.input.ItemStackInput;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.recipe.IRcp;

public class SmeltingRecipe implements IRcp<ItemStack, ItemStackInput, ItemStackOutput>
{
    private final ItemStackInput input;
    private final ItemStackOutput output;
    
    public SmeltingRecipe(final ItemStack input, final ItemStack output) {
        this.input = new ItemStackInput(ItemHandlerHelper.copyStackWithSize(input, 1));
        this.output = new ItemStackOutput(output.func_77946_l());
    }
    
    @Override
    public ItemStackInput input() {
        return this.input;
    }
    
    @Override
    public ItemStackOutput mapToOutput(final ItemStack input) {
        return this.output;
    }
}
