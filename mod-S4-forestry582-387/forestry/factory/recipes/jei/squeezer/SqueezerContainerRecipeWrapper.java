// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.squeezer;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import java.util.List;
import java.util.Collections;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.item.ItemStack;
import forestry.factory.recipes.ISqueezerContainerRecipe;

public class SqueezerContainerRecipeWrapper extends AbstractSqueezerRecipeWrapper<ISqueezerContainerRecipe>
{
    private final ItemStack filledContainer;
    
    public SqueezerContainerRecipeWrapper(final ISqueezerContainerRecipe recipe, final ItemStack filledContainer) {
        super(recipe);
        this.filledContainer = filledContainer;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs(VanillaTypes.ITEM, (List)Collections.singletonList(this.filledContainer));
        final ItemStack remnants = this.getRecipe().getRemnants();
        if (!remnants.func_190926_b()) {
            ingredients.setOutput(VanillaTypes.ITEM, (Object)remnants);
        }
        final FluidStack fluidContained = FluidUtil.getFluidContained(this.filledContainer);
        if (fluidContained != null) {
            ingredients.setOutput(VanillaTypes.FLUID, (Object)fluidContained);
        }
    }
    
    @Override
    public float getRemnantsChance() {
        return this.getRecipe().getRemnantsChance();
    }
}
