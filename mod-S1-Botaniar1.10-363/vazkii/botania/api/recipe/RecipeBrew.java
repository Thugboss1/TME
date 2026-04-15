// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.recipe;

import net.minecraft.init.Items;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import vazkii.botania.api.brew.IBrewContainer;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import com.google.common.collect.ImmutableList;
import vazkii.botania.api.brew.Brew;

public class RecipeBrew
{
    private final Brew brew;
    private final ImmutableList<Object> inputs;
    
    public RecipeBrew(final Brew brew, final Object... inputs) {
        this.brew = brew;
        final ImmutableList.Builder<Object> inputsToSet = (ImmutableList.Builder<Object>)ImmutableList.builder();
        for (final Object obj : inputs) {
            if (!(obj instanceof String) && !(obj instanceof ItemStack)) {
                throw new IllegalArgumentException("Invalid input");
            }
            inputsToSet.add(obj);
        }
        this.inputs = (ImmutableList<Object>)inputsToSet.build();
    }
    
    public boolean matches(final IItemHandler inv) {
        final List<Object> inputsMissing = new ArrayList<Object>((Collection<?>)this.inputs);
        for (int i = 0; i < inv.getSlots(); ++i) {
            final ItemStack stack = inv.getStackInSlot(i);
            if (stack.func_190926_b()) {
                break;
            }
            if (!(stack.func_77973_b() instanceof IBrewContainer)) {
                int stackIndex = -1;
                int oredictIndex = -1;
                for (int j = 0; j < inputsMissing.size(); ++j) {
                    final Object input = inputsMissing.get(j);
                    if (input instanceof String) {
                        boolean found = false;
                        for (final ItemStack ostack : OreDictionary.getOres((String)input, false)) {
                            if (OreDictionary.itemMatches(ostack, stack, false)) {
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
                        stackIndex = j;
                        break;
                    }
                }
                if (stackIndex != -1) {
                    inputsMissing.remove(stackIndex);
                }
                else {
                    if (oredictIndex == -1) {
                        return false;
                    }
                    inputsMissing.remove(oredictIndex);
                }
            }
        }
        return inputsMissing.isEmpty();
    }
    
    private boolean simpleAreStacksEqual(final ItemStack stack, final ItemStack stack2) {
        return stack.func_77973_b() == stack2.func_77973_b() && stack.func_77952_i() == stack2.func_77952_i();
    }
    
    public List<Object> getInputs() {
        return new ArrayList<Object>((Collection<?>)this.inputs);
    }
    
    public Brew getBrew() {
        return this.brew;
    }
    
    public int getManaUsage() {
        return this.brew.getManaCost();
    }
    
    public ItemStack getOutput(final ItemStack stack) {
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IBrewContainer)) {
            return new ItemStack(Items.field_151069_bo);
        }
        final IBrewContainer container = (IBrewContainer)stack.func_77973_b();
        return container.getItemForBrew(this.brew, stack);
    }
    
    @Override
    public int hashCode() {
        return 31 * this.brew.hashCode() ^ this.inputs.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof RecipeBrew && this.brew == ((RecipeBrew)o).brew && this.inputs.equals((Object)((RecipeBrew)o).inputs);
    }
}
