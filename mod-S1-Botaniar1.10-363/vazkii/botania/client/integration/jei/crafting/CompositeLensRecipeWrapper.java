// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.crafting;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Collection;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import java.util.Iterator;
import vazkii.botania.common.item.lens.ItemLens;
import java.util.ArrayList;
import vazkii.botania.common.item.ModItems;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import com.google.common.collect.ImmutableList;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.wrapper.ICustomCraftingRecipeWrapper;

public class CompositeLensRecipeWrapper implements ICustomCraftingRecipeWrapper
{
    private final List<List<ItemStack>> inputs;
    private static final List<ItemStack> lenses;
    
    public CompositeLensRecipeWrapper() {
        this.inputs = (List<List<ItemStack>>)ImmutableList.of((Object)CompositeLensRecipeWrapper.lenses, (Object)ImmutableList.of((Object)new ItemStack(Items.field_151123_aH)), (Object)CompositeLensRecipeWrapper.lenses);
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.inputs);
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final IIngredients ingredients) {
        recipeLayout.getItemStacks().set(ingredients);
        recipeLayout.setShapeless();
        if (recipeLayout.getFocus() != null) {
            final ItemStack stack = (ItemStack)recipeLayout.getFocus().getValue();
            if (stack.func_77973_b() == ModItems.lens) {
                this.setLenses(recipeLayout, stack.func_77960_j(), stack.func_77960_j());
                return;
            }
        }
        this.setLenses(recipeLayout, 1, 23);
    }
    
    private void setLenses(final IRecipeLayout recipeLayout, final int start, int end) {
        final List<ItemStack> firstInput = new ArrayList<ItemStack>();
        final List<ItemStack> secondInput = new ArrayList<ItemStack>();
        final List<ItemStack> outputs = new ArrayList<ItemStack>();
        if (end >= 24) {
            end = 23;
        }
        for (int i = start; i <= end; ++i) {
            final ItemStack firstLens = new ItemStack(ModItems.lens, 1, i);
            for (final ItemStack secondLens : CompositeLensRecipeWrapper.lenses) {
                if (secondLens.func_77960_j() == i) {
                    continue;
                }
                if (!((ItemLens)ModItems.lens).canCombineLenses(firstLens, secondLens)) {
                    continue;
                }
                firstInput.add(firstLens);
                secondInput.add(secondLens);
                outputs.add(((ItemLens)ModItems.lens).setCompositeLens(firstLens.func_77946_l(), secondLens));
            }
        }
        recipeLayout.getItemStacks().set(1, (List)firstInput);
        recipeLayout.getItemStacks().set(3, (List)secondInput);
        recipeLayout.getItemStacks().set(0, (List)outputs);
    }
    
    static {
        final NonNullList<ItemStack> allLenses = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final ItemLens lens = (ItemLens)ModItems.lens;
        lens.func_150895_a(CreativeTabs.field_78027_g, allLenses);
        lenses = (List)ImmutableList.copyOf((Collection)allLenses.stream().filter(stack -> !lens.isControlLens(stack)).filter((Predicate<? super Object>)lens::isCombinable).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()));
    }
}
