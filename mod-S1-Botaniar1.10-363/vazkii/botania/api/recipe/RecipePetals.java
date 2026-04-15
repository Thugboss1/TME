// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.recipe;

import net.minecraft.nbt.NBTBase;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.items.IItemHandler;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;

public class RecipePetals
{
    private final ItemStack output;
    private final ImmutableList<Object> inputs;
    
    public RecipePetals(final ItemStack output, final Object... inputs) {
        this.output = output;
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
                else if (input instanceof ItemStack && this.compareStacks((ItemStack)input, stack)) {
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
        return inputsMissing.isEmpty();
    }
    
    private boolean compareStacks(final ItemStack recipe, final ItemStack supplied) {
        return recipe.func_77973_b() == supplied.func_77973_b() && recipe.func_77952_i() == supplied.func_77952_i() && ItemNBTHelper.matchTag((NBTBase)recipe.func_77978_p(), (NBTBase)supplied.func_77978_p());
    }
    
    public List<Object> getInputs() {
        return (List<Object>)this.inputs;
    }
    
    public ItemStack getOutput() {
        return this.output;
    }
}
