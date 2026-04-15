// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.crafting;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.recipe.IStackHelper;
import net.minecraft.item.ItemStack;
import mezz.jei.recipes.BrokenCraftingRecipeException;
import mezz.jei.util.ErrorUtil;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.wrapper.ICraftingRecipeWrapper;
import net.minecraft.item.crafting.IRecipe;

public class ShapelessRecipeWrapper<T extends IRecipe> implements ICraftingRecipeWrapper
{
    private final IJeiHelpers jeiHelpers;
    protected final T recipe;
    
    public ShapelessRecipeWrapper(final IJeiHelpers jeiHelpers, final T recipe) {
        this.jeiHelpers = jeiHelpers;
        this.recipe = recipe;
    }
    
    @Override
    public void getIngredients(final IIngredients ingredients) {
        final ItemStack recipeOutput = this.recipe.func_77571_b();
        final IStackHelper stackHelper = this.jeiHelpers.getStackHelper();
        try {
            final List<List<ItemStack>> inputLists = stackHelper.expandRecipeItemStackInputs((List)this.recipe.func_192400_c());
            ingredients.setInputLists(VanillaTypes.ITEM, inputLists);
            ingredients.setOutput(VanillaTypes.ITEM, recipeOutput);
        }
        catch (final RuntimeException e) {
            final String info = ErrorUtil.getInfoFromBrokenCraftingRecipe(this.recipe, (List)this.recipe.func_192400_c(), recipeOutput);
            throw new BrokenCraftingRecipeException(info, e);
        }
    }
    
    @Nullable
    @Override
    public ResourceLocation getRegistryName() {
        return this.recipe.getRegistryName();
    }
}
