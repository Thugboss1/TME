// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.recipe;

import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import com.google.common.collect.ImmutableList;

public class RecipeElvenTrade
{
    private final ImmutableList<ItemStack> outputs;
    private final ImmutableList<Object> inputs;
    
    public RecipeElvenTrade(final ItemStack[] outputs, final Object... inputs) {
        this.outputs = (ImmutableList<ItemStack>)ImmutableList.copyOf((Object[])outputs);
        final ImmutableList.Builder<Object> inputsToSet = (ImmutableList.Builder<Object>)ImmutableList.builder();
        for (final Object obj : inputs) {
            if (!(obj instanceof String) && !(obj instanceof ItemStack)) {
                throw new IllegalArgumentException("Invalid input");
            }
            inputsToSet.add(obj);
        }
        this.inputs = (ImmutableList<Object>)inputsToSet.build();
    }
    
    public boolean matches(final List<ItemStack> stacks, final boolean remove) {
        final List<Object> inputsMissing = new ArrayList<Object>((Collection<?>)this.inputs);
        final List<ItemStack> stacksToRemove = new ArrayList<ItemStack>();
        for (final ItemStack stack : stacks) {
            if (stack.func_190926_b()) {
                continue;
            }
            if (inputsMissing.isEmpty()) {
                break;
            }
            int stackIndex = -1;
            int oredictIndex = -1;
            for (int j = 0; j < inputsMissing.size(); ++j) {
                final Object input = inputsMissing.get(j);
                if (input instanceof String) {
                    final List<ItemStack> validStacks = (List<ItemStack>)OreDictionary.getOres((String)input);
                    boolean found = false;
                    for (final ItemStack ostack : validStacks) {
                        if (OreDictionary.itemMatches(ostack, stack, false)) {
                            if (!stacksToRemove.contains(stack)) {
                                stacksToRemove.add(stack);
                            }
                            oredictIndex = j;
                            found = true;
                            break;
                        }
                    }
                    if (found) {
                        break;
                    }
                }
                else if (input instanceof ItemStack && this.simpleAreStacksEqual((ItemStack)input, stack)) {
                    if (!stacksToRemove.contains(stack)) {
                        stacksToRemove.add(stack);
                    }
                    stackIndex = j;
                    break;
                }
            }
            if (stackIndex != -1) {
                inputsMissing.remove(stackIndex);
            }
            else {
                if (oredictIndex == -1) {
                    continue;
                }
                inputsMissing.remove(oredictIndex);
            }
        }
        if (remove) {
            for (final ItemStack r : stacksToRemove) {
                stacks.remove(r);
            }
        }
        return inputsMissing.isEmpty();
    }
    
    private boolean simpleAreStacksEqual(final ItemStack stack, final ItemStack stack2) {
        return stack.func_77973_b() == stack2.func_77973_b() && stack.func_77952_i() == stack2.func_77952_i();
    }
    
    public List<Object> getInputs() {
        return (List<Object>)this.inputs;
    }
    
    public List<ItemStack> getOutputs() {
        return (List<ItemStack>)this.outputs;
    }
}
