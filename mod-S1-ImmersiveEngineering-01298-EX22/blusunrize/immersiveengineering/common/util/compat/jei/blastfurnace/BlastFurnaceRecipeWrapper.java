// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.blastfurnace;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Arrays;
import blusunrize.immersiveengineering.api.crafting.BlastFurnaceRecipe;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class BlastFurnaceRecipeWrapper implements IRecipeWrapper
{
    private final List<ItemStack> inputs;
    private final ItemStack output;
    private final ItemStack slag;
    
    public BlastFurnaceRecipeWrapper(final BlastFurnaceRecipe recipe) {
        this.inputs = (List<ItemStack>)((recipe.input instanceof List) ? recipe.input : Arrays.asList((ItemStack)recipe.input));
        this.output = recipe.output;
        this.slag = recipe.slag;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)this.inputs);
        ingredients.setOutputs((Class)ItemStack.class, (List)Arrays.asList(this.output, this.slag));
    }
    
    public ItemStack getSmeltingOutput() {
        return this.output;
    }
    
    public ItemStack getSlagOutput() {
        return this.slag;
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
    }
}
