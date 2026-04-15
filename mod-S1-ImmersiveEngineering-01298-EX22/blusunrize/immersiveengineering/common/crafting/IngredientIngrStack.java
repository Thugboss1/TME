// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Comparator;
import it.unimi.dsi.fastutil.ints.IntComparators;
import net.minecraft.client.util.RecipeItemHelper;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.IntList;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.crafting.Ingredient;

public class IngredientIngrStack extends Ingredient
{
    private IngredientStack ingredientStack;
    private IntList itemIds;
    private ItemStack[] array;
    
    public IngredientIngrStack(final IngredientStack ingredientStack) {
        super(0);
        this.itemIds = null;
        this.array = null;
        this.ingredientStack = ingredientStack;
    }
    
    @Nonnull
    public ItemStack[] func_193365_a() {
        List<ItemStack> list = null;
        if (this.array == null || this.array.length != (list = this.ingredientStack.getSizedStackList()).size()) {
            if (list == null) {
                list = this.ingredientStack.getSizedStackList();
            }
            final List<ItemStack> list2 = new ArrayList<ItemStack>(list.size());
            for (final ItemStack stack : list) {
                if (stack.func_77960_j() == 32767) {
                    final NonNullList<ItemStack> lst = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    stack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)lst);
                    for (final ItemStack item : lst) {
                        list2.add(item);
                    }
                }
                else {
                    list2.add(stack);
                }
            }
            this.array = list2.toArray(new ItemStack[list2.size()]);
        }
        return this.array;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public IntList func_194139_b() {
        List<ItemStack> list = null;
        if (this.itemIds == null || this.itemIds.size() != (list = this.ingredientStack.getSizedStackList()).size()) {
            if (list == null) {
                list = this.ingredientStack.getSizedStackList();
            }
            this.itemIds = (IntList)new IntArrayList(list.size());
            for (final ItemStack stack : list) {
                if (stack.func_77960_j() == 32767) {
                    final NonNullList<ItemStack> lst = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    stack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)lst);
                    for (final ItemStack item : lst) {
                        this.itemIds.add(RecipeItemHelper.func_194113_b(item));
                    }
                }
                else {
                    this.itemIds.add(RecipeItemHelper.func_194113_b(stack));
                }
            }
            this.itemIds.sort((Comparator)IntComparators.NATURAL_COMPARATOR);
        }
        return this.itemIds;
    }
    
    public boolean apply(@Nullable final ItemStack input) {
        return input != null && this.ingredientStack.matchesItemStack(input);
    }
    
    protected void invalidate() {
        this.itemIds = null;
    }
}
