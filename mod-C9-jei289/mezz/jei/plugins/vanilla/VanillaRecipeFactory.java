// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla;

import mezz.jei.plugins.vanilla.brewing.BrewingRecipeWrapper;
import mezz.jei.plugins.vanilla.furnace.SmeltingRecipe;
import mezz.jei.plugins.vanilla.anvil.AnvilRecipeWrapper;
import java.util.Collections;
import com.google.common.base.Preconditions;
import java.util.Collection;
import mezz.jei.util.ErrorUtil;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IVanillaRecipeFactory;

public class VanillaRecipeFactory implements IVanillaRecipeFactory
{
    @Override
    public IRecipeWrapper createAnvilRecipe(final ItemStack leftInput, final List<ItemStack> rightInputs, final List<ItemStack> outputs) {
        ErrorUtil.checkNotEmpty(leftInput, "leftInput");
        ErrorUtil.checkNotEmpty(rightInputs, "rightInputs");
        ErrorUtil.checkNotEmpty(outputs, "outputs");
        Preconditions.checkArgument(rightInputs.size() == outputs.size(), (Object)"Input and output sizes must match.");
        return new AnvilRecipeWrapper(Collections.singletonList(leftInput), rightInputs, outputs);
    }
    
    @Override
    public IRecipeWrapper createAnvilRecipe(final List<ItemStack> leftInputs, final List<ItemStack> rightInputs, final List<ItemStack> outputs) {
        ErrorUtil.checkNotEmpty(leftInputs, "leftInput");
        ErrorUtil.checkNotEmpty(rightInputs, "rightInputs");
        ErrorUtil.checkNotEmpty(outputs, "outputs");
        Preconditions.checkArgument(leftInputs.size() == rightInputs.size(), (Object)"Both input sizes must match.");
        Preconditions.checkArgument(rightInputs.size() == outputs.size(), (Object)"Input and output sizes must match.");
        return new AnvilRecipeWrapper(leftInputs, rightInputs, outputs);
    }
    
    @Override
    public IRecipeWrapper createSmeltingRecipe(final List<ItemStack> inputs, final ItemStack output) {
        ErrorUtil.checkNotEmpty(inputs, "inputs");
        ErrorUtil.checkNotEmpty(output, "output");
        return new SmeltingRecipe(inputs, output);
    }
    
    @Override
    public IRecipeWrapper createBrewingRecipe(final List<ItemStack> ingredients, final ItemStack potionInput, final ItemStack potionOutput) {
        ErrorUtil.checkNotEmpty(ingredients, "ingredients");
        ErrorUtil.checkNotEmpty(potionInput, "potionInput");
        ErrorUtil.checkNotEmpty(potionOutput, "potionOutput");
        return new BrewingRecipeWrapper(ingredients, potionInput, potionOutput);
    }
}
