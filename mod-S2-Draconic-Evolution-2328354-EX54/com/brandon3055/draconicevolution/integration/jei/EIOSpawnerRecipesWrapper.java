// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.IIngredients;
import com.brandon3055.draconicevolution.blocks.tileentity.TileStabilizedSpawner;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.DEFeatures;
import java.util.ArrayList;
import mezz.jei.api.IGuiHelper;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.item.Item;
import mezz.jei.api.gui.ICraftingGridHelper;
import com.brandon3055.draconicevolution.items.ItemCore;
import mezz.jei.api.recipe.wrapper.ICustomCraftingRecipeWrapper;
import mezz.jei.api.recipe.BlankRecipeWrapper;

public class EIOSpawnerRecipesWrapper extends BlankRecipeWrapper implements ICustomCraftingRecipeWrapper
{
    private static final int craftOutputSlot = 0;
    private static final int craftInputSlot1 = 1;
    private final ItemCore core;
    private final ICraftingGridHelper craftingGridHelper;
    private final Item brokenSpawner;
    private List<ItemStack> inputs;
    private ItemStack output;
    
    public EIOSpawnerRecipesWrapper(final IGuiHelper guiHelper, final ItemCore core, final Item brokenSpawner) {
        this.inputs = new ArrayList<ItemStack>();
        this.core = core;
        this.craftingGridHelper = guiHelper.createCraftingGridHelper(1, 0);
        this.brokenSpawner = brokenSpawner;
        this.inputs.add(new ItemStack(brokenSpawner));
        this.inputs.add(new ItemStack((Item)core));
        this.output = new ItemStack((Block)DEFeatures.stabilizedSpawner);
        DEFeatures.stabilizedSpawner.setStackDataTier(this.output, TileStabilizedSpawner.SpawnerTier.getTierFromCore(core));
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)this.inputs);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final Object focus = recipeLayout.getFocus().getValue();
        guiItemStacks.init(0, false, 94, 18);
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                final int index = 1 + x + y * 3;
                guiItemStacks.init(index, true, x * 18, y * 18);
            }
        }
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<ItemStack>> outputs = ingredients.getOutputs((Class)ItemStack.class);
        guiItemStacks.set(ingredients);
    }
    
    public static class Factory implements IRecipeWrapperFactory<EIOSpawnerRecipesWrapper>
    {
        public IRecipeWrapper getRecipeWrapper(final EIOSpawnerRecipesWrapper recipe) {
            return (IRecipeWrapper)recipe;
        }
    }
}
