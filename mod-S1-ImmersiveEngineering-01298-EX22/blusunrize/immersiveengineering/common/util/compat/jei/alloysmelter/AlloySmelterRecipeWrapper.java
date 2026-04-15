// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.alloysmelter;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Arrays;
import blusunrize.immersiveengineering.api.crafting.AlloyRecipe;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class AlloySmelterRecipeWrapper implements IRecipeWrapper
{
    private final List<List<ItemStack>> inputs;
    private final ItemStack output;
    
    public AlloySmelterRecipeWrapper(final AlloyRecipe recipe) {
        this.inputs = (List<List<ItemStack>>)Arrays.asList(recipe.input0.getSizedStackList(), recipe.input1.getSizedStackList());
        this.output = recipe.output;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists((Class)ItemStack.class, (List)this.inputs);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
    }
}
