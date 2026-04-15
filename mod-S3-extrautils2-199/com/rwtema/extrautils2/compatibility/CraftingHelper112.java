// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import com.google.common.collect.Lists;
import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.Collections;
import net.minecraftforge.common.crafting.IShapedRecipe;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.gui.backend.WidgetCraftingMatrix;
import com.rwtema.extrautils2.utils.datastructures.ConcatList;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemBlock;
import com.rwtema.extrautils2.api.recipes.ICustomRecipeMatching;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;

public class CraftingHelper112
{
    public static List<IRecipe> getRecipeList() {
        return ForgeRegistries.RECIPES.getValues();
    }
    
    public static Object[] getShapedIngredientRecipes(final Object... recipes) {
        for (int i = 0; i < recipes.length; ++i) {
            Object result;
            final Object in = result = recipes[i];
            if (in instanceof ItemStack) {
                final ItemStack stack = (ItemStack)in;
                final Item item = stack.func_77973_b();
                ICustomRecipeMatching matching = null;
                if (item instanceof ICustomRecipeMatching) {
                    matching = (ICustomRecipeMatching)item;
                }
                else if (item instanceof ItemBlock && ((ItemBlock)item).func_179223_d() instanceof ICustomRecipeMatching) {
                    matching = (ICustomRecipeMatching)((ItemBlock)item).func_179223_d();
                }
                if (matching != null) {
                    final ICustomRecipeMatching finalMatching = matching;
                    result = new Ingredient(new ItemStack[] { stack }) {
                        public boolean apply(@Nullable final ItemStack input) {
                            return finalMatching.itemsMatch(input, stack);
                        }
                    };
                }
            }
            else if (in instanceof ICustomRecipeMatching) {
                ItemStack stack;
                if (in instanceof Item) {
                    stack = new ItemStack((Item)in);
                }
                else {
                    if (!(in instanceof Block)) {
                        throw new IllegalArgumentException();
                    }
                    stack = new ItemStack((Block)in);
                }
                result = new Ingredient(new ItemStack[] { stack }) {
                    public boolean apply(@Nullable final ItemStack input) {
                        return ((ICustomRecipeMatching)in).itemsMatch(input, stack);
                    }
                };
            }
            else if (in instanceof List) {
                final List<ItemStack> stackList = new ArrayList<ItemStack>();
                XUShapedRecipe.handleListInput(stackList, in);
                result = new Ingredient((ItemStack[])stackList.toArray(new ItemStack[stackList.size()])) {};
            }
            else if (in instanceof IItemStackMaker) {
                result = Ingredient.func_193369_a(new ItemStack[] { ((IItemStackMaker)in).newStack() });
            }
            else if (in instanceof IBlockState) {
                final IBlockState state = (IBlockState)in;
                final Block block = state.func_177230_c();
                final Item itemDropped = block.func_180660_a(state, (Random)null, 0);
                if (itemDropped != StackHelper.nullItem()) {
                    result = Ingredient.func_193369_a(new ItemStack[] { new ItemStack(itemDropped, 1, block.func_180651_a(state)) });
                }
            }
            recipes[i] = result;
        }
        return recipes;
    }
    
    public static Object getRecipeObject(final Object in) {
        final ConcatList<ItemStack> list = new ConcatList<ItemStack>();
        XUShapedRecipe.handleListInput(list, in);
        Object out;
        if (list.subLists.size() == 1) {
            if (list.size() == 1) {
                out = list.modifiableList.get(0);
            }
            else {
                out = list.modifiableList;
            }
        }
        else if (list.subLists.size() == 2 && list.modifiableList.isEmpty()) {
            out = list.subLists.get(1);
        }
        else {
            out = list;
        }
        return out;
    }
    
    public static ItemStack getMatchingResult(final WidgetCraftingMatrix widgetCraftingMatrix, final EntityPlayer player) {
        return CraftingManager.func_82787_a(widgetCraftingMatrix.crafter, player.field_70170_p);
    }
    
    @Nonnull
    public static List<Object> getRecipeInputs(final IRecipe curRecipe) {
        final List<Object> input = new ArrayList<Object>();
        if (curRecipe instanceof IShapedRecipe) {
            final IShapedRecipe recipe = (IShapedRecipe)curRecipe;
            final List<Ingredient> inputs = (List<Ingredient>)recipe.func_192400_c();
            final int w = recipe.getRecipeWidth();
            final int h = recipe.getRecipeHeight();
            final Object[] inputs3x3 = new Object[9];
            for (int x = 0; x < w; ++x) {
                for (int y = 0; y < h; ++y) {
                    inputs3x3[x + y * 3] = inputs.get(x + y * w);
                }
            }
            Collections.addAll(input, inputs3x3);
        }
        else {
            input.addAll((Collection<?>)curRecipe.func_192400_c());
        }
        return input;
    }
    
    public static Object unwrapIngredients(final Object o) {
        if (o instanceof Ingredient) {
            final ItemStack[] matchingStacks = ((Ingredient)o).func_193365_a();
            return Lists.newArrayList((Object[])matchingStacks);
        }
        return o;
    }
}
