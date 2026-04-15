// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.bottler;

import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class BottlerRecipeWrapper implements IRecipeWrapper
{
    public final ItemStack inputStack;
    public final FluidStack fluid;
    @Nullable
    public final ItemStack outputStack;
    public final boolean fillRecipe;
    
    public BottlerRecipeWrapper(final ItemStack inputStack, final FluidStack fluid, @Nullable final ItemStack outputStack, final boolean fillRecipe) {
        this.inputStack = inputStack;
        this.fluid = fluid;
        this.outputStack = outputStack;
        this.fillRecipe = fillRecipe;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, (Object)this.inputStack);
        if (this.outputStack != null) {
            ingredients.setOutput(VanillaTypes.ITEM, (Object)this.outputStack);
        }
        if (this.fillRecipe) {
            ingredients.setInput(VanillaTypes.FLUID, (Object)this.fluid);
        }
        else {
            ingredients.setOutput(VanillaTypes.FLUID, (Object)this.fluid);
        }
    }
}
