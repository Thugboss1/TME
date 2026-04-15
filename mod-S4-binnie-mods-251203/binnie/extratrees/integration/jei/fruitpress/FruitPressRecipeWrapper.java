// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.fruitpress;

import mezz.jei.api.ingredients.IIngredients;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class FruitPressRecipeWrapper implements IRecipeWrapper
{
    private final ItemStack input;
    private final FluidStack output;
    
    public FruitPressRecipeWrapper(final ItemStack input, final FluidStack output) {
        this.input = input;
        this.output = output;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)ItemStack.class, (Object)this.input);
        ingredients.setOutput((Class)FluidStack.class, (Object)this.output);
    }
}
