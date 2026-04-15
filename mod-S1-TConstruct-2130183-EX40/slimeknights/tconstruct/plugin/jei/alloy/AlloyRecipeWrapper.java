// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.alloy;

import mezz.jei.api.ingredients.IIngredients;
import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.smeltery.AlloyRecipe;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class AlloyRecipeWrapper implements IRecipeWrapper
{
    protected final List<FluidStack> inputs;
    protected final List<FluidStack> outputs;
    
    public AlloyRecipeWrapper(final AlloyRecipe recipe) {
        this.inputs = recipe.getFluids();
        this.outputs = (List<FluidStack>)ImmutableList.of((Object)recipe.getResult());
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)FluidStack.class, (List)this.inputs);
        ingredients.setOutputs((Class)FluidStack.class, (List)this.outputs);
    }
}
