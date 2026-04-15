// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.item.ItemBlock;
import com.rwtema.extrautils2.api.recipes.ICustomRecipeMatching;
import javax.annotation.Nonnull;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.datastructures.ConcatList;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import java.util.function.BiFunction;
import com.rwtema.extrautils2.crafting.IItemMatcher;

public class XUShapedRecipe extends ShapedOreCompat implements IItemMatcher, RecipeCompat
{
    public BiFunction<ItemStack, InventoryCrafting, ItemStack> finalOutputTransform;
    
    public XUShapedRecipe(final ResourceLocation location, final Block result, final Object... recipe) {
        this(location, new ItemStack(result), recipe);
    }
    
    public XUShapedRecipe(final ResourceLocation location, final Item result, final Object... recipe) {
        this(location, new ItemStack(result), recipe);
    }
    
    public XUShapedRecipe(final ResourceLocation location, final ItemStack result, final Object... recipe) {
        super(location, result, CraftingHelper112.getShapedIngredientRecipes(recipe));
        this.finalOutputTransform = null;
        this.output = result.func_77946_l();
    }
    
    public static void handleListInput(final List<ItemStack> list, final Object in) {
        if (in instanceof ItemStack) {
            list.add(((ItemStack)in).func_77946_l());
        }
        else if (in instanceof Item) {
            list.add(new ItemStack((Item)in));
        }
        else if (in instanceof Block) {
            list.add(new ItemStack((Block)in, 1, 32767));
        }
        else if (in instanceof String) {
            list.addAll((Collection<? extends ItemStack>)OreDictionary.getOres((String)in));
        }
        else if (in instanceof IItemStackMaker) {
            list.add(((IItemStackMaker)in).newStack());
        }
        else if (in instanceof IBlockState) {
            final IBlockState state = (IBlockState)in;
            final Block block = state.func_177230_c();
            final Item itemDropped = block.func_180660_a(state, (Random)null, 0);
            if (itemDropped != StackHelper.nullItem()) {
                list.add(new ItemStack(itemDropped, 1, block.func_180651_a(state)));
            }
        }
        else {
            if (!(in instanceof Collection)) {
                String ret = "Invalid shaped ore input: ";
                ret += in;
                throw new RuntimeException(ret);
            }
            if (in instanceof List) {
                boolean allStacks = true;
                for (final Object o : (List)in) {
                    if (!(o instanceof ItemStack)) {
                        allStacks = false;
                        break;
                    }
                }
                if (allStacks) {
                    list.addAll((Collection<? extends ItemStack>)in);
                    return;
                }
            }
            for (final Object o2 : (Collection)in) {
                handleListInput(list, o2);
            }
        }
    }
    
    public static List<ItemStack> getRecipeStackList(final Object in) {
        final ConcatList<ItemStack> list = new ConcatList<ItemStack>();
        handleListInput(list, in);
        List<ItemStack> out;
        if (list.subLists.size() == 1) {
            if (list.size() == 1) {
                final ItemStack itemStack = list.modifiableList.get(0);
                out = (List<ItemStack>)(StackHelper.isNonNull(itemStack) ? ImmutableList.of((Object)itemStack) : ImmutableList.of());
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
    
    @Override
    public boolean itemsMatch(final ItemStack slot, @Nonnull final ItemStack target) {
        final Item item = target.func_77973_b();
        if (item instanceof ICustomRecipeMatching) {
            return ((ICustomRecipeMatching)item).itemsMatch(slot, target);
        }
        if (item instanceof ItemBlock) {
            final Block block = ((ItemBlock)item).func_179223_d();
            if (block instanceof ICustomRecipeMatching) {
                return ((ICustomRecipeMatching)block).itemsMatch(slot, target);
            }
        }
        return OreDictionary.itemMatches(target, slot, false);
    }
    
    @Nonnull
    public ItemStack func_77572_b(final InventoryCrafting var1) {
        final ItemStack result = super.func_77572_b(var1);
        if (this.finalOutputTransform != null) {
            return this.finalOutputTransform.apply(result, var1);
        }
        return result;
    }
}
