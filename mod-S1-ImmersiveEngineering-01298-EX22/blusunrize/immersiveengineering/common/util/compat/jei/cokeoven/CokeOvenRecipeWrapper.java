// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.cokeoven;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import blusunrize.immersiveengineering.common.IEContent;
import java.util.Arrays;
import blusunrize.immersiveengineering.api.crafting.CokeOvenRecipe;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class CokeOvenRecipeWrapper implements IRecipeWrapper
{
    private final List<ItemStack> inputs;
    private final ItemStack output;
    private final FluidStack creosote;
    
    public CokeOvenRecipeWrapper(final CokeOvenRecipe recipe) {
        this.inputs = (List<ItemStack>)((recipe.input instanceof List) ? recipe.input : Arrays.asList((ItemStack)recipe.input));
        this.output = recipe.output;
        this.creosote = new FluidStack(IEContent.fluidCreosote, recipe.creosoteOutput);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)this.inputs);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
        ingredients.setOutput((Class)FluidStack.class, (Object)this.creosote);
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
    }
}
