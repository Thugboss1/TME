// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods.base.bulkrecipes;

import stanhebben.zenscript.annotations.ZenMethod;
import com.blamejared.compat.betterwithmods.base.RemoveAll;
import com.blamejared.mtlib.helpers.InputHelper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import crafttweaker.api.item.IItemStack;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import betterwithmods.util.StackIngredient;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IIngredient;
import betterwithmods.common.registry.bulk.manager.CraftingManagerBulk;
import java.util.function.Supplier;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import java.util.List;
import betterwithmods.common.registry.bulk.recipes.BulkRecipe;

public abstract class BulkRecipeBuilder<T extends BulkRecipe>
{
    protected List<Ingredient> inputs;
    protected List<ItemStack> outputs;
    protected int priority;
    private Supplier<CraftingManagerBulk<T>> registry;
    private String name;
    
    public BulkRecipeBuilder(final Supplier<CraftingManagerBulk<T>> registry, final String name) {
        this.registry = registry;
        this.name = name;
    }
    
    public static Ingredient getIngredient(final IIngredient ingredient) {
        final Ingredient i = CraftTweakerMC.getIngredient(ingredient);
        if (ingredient.getAmount() > 1) {
            return (Ingredient)StackIngredient.fromIngredient(ingredient.getAmount(), i);
        }
        return i;
    }
    
    protected void addRecipe(final T recipe) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new BulkRecipeAdd(this.name, (Supplier<betterwithmods.common.registry.bulk.manager.CraftingManagerBulk<BulkRecipe>>)this.registry, recipe));
    }
    
    public abstract void build();
    
    public void _buildRecipe(final IIngredient[] inputs, final IItemStack[] outputs) {
        this.inputs = Arrays.stream(inputs).map((Function<? super IIngredient, ?>)BulkRecipeBuilder::getIngredient).collect((Collector<? super Object, ?, List<Ingredient>>)Collectors.toList());
        this.outputs = (List<ItemStack>)InputHelper.toNonNullList((Object[])CraftTweakerMC.getItemStacks(outputs));
    }
    
    public void removeRecipe(final IItemStack[] output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new BulkRecipeRemove(this.name, (Supplier<betterwithmods.common.registry.bulk.manager.CraftingManagerBulk<BulkRecipe>>)this.registry, output));
    }
    
    @ZenMethod
    public void removeAll() {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveAll(this.name, this.registry.get().getRecipes()));
    }
}
