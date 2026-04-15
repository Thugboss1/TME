// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.recipe.component;

import java.util.Iterator;
import io.github.phantamanta44.libnine.util.collection.ISieve;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collection;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import java.util.List;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.tuple.ITriple;
import io.github.phantamanta44.libnine.recipe.input.IRcpIn;

public class TriItemInput implements IRcpIn<ITriple<ItemStack, ItemStack, ItemStack>>
{
    protected final List<IDisplayableMatcher<ItemStack>> inputs;
    
    public TriItemInput(final Collection<IDisplayableMatcher<ItemStack>> inputs) {
        this.inputs = new ArrayList<IDisplayableMatcher<ItemStack>>(inputs);
    }
    
    public List<IDisplayableMatcher<ItemStack>> getInputs() {
        return this.inputs;
    }
    
    public boolean matches(final ITriple<ItemStack, ItemStack, ItemStack> input) {
        return this.recursiveMatch(0, (ISieve<ItemStack>)ISieve.over((List)Arrays.asList((ItemStack)input.getA(), (ItemStack)input.getB(), (ItemStack)input.getC())));
    }
    
    private boolean recursiveMatch(final int index, final ISieve<ItemStack> available) {
        if (index == this.inputs.size()) {
            for (final ItemStack stack : available) {
                if (!stack.func_190926_b()) {
                    return false;
                }
            }
            return true;
        }
        for (int i = 0; i < available.size(); ++i) {
            if (this.inputs.get(index).test(available.get(i)) && this.recursiveMatch(index + 1, (ISieve<ItemStack>)available.excluding(i))) {
                return true;
            }
        }
        return false;
    }
    
    public ITriple<ItemStack, ItemStack, ItemStack> consume(final ITriple<ItemStack, ItemStack, ItemStack> input) {
        final ItemStack[] stacks = { (ItemStack)input.getA(), (ItemStack)input.getB(), (ItemStack)input.getC() };
        for (int i = 0; i < stacks.length; ++i) {
            if (!stacks[i].func_190926_b()) {
                if (stacks[i].func_190916_E() > 1) {
                    stacks[i].func_190918_g(1);
                }
                else {
                    stacks[i] = ItemStack.field_190927_a;
                }
            }
        }
        return (ITriple<ItemStack, ItemStack, ItemStack>)ITriple.of((Object)stacks[0], (Object)stacks[1], (Object)stacks[2]);
    }
}
