// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.recipes.helper;

import java.util.Iterator;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraftforge.oredict.OreDictionary;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.IRecipe;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class ShapelessRecipeBuilder
{
    protected NonNullList<ItemStack[]> inputs;
    protected NonNullList<Integer> stay;
    protected Map<Integer, ItemStack> rets;
    protected ItemStack output;
    
    public ShapelessRecipeBuilder() {
        this.inputs = (NonNullList<ItemStack[]>)NonNullList.func_191196_a();
        this.stay = (NonNullList<Integer>)NonNullList.func_191196_a();
        this.rets = new HashMap<Integer, ItemStack>();
        this.output = ItemStack.field_190927_a;
    }
    
    public static ShapelessRecipeBuilder builder() {
        return new ShapelessRecipeBuilder();
    }
    
    public ShapelessRecipeBuilder output(final ItemStack stack) {
        this.output = stack.func_77946_l();
        return this;
    }
    
    public BuildableIngredient input() {
        return new BuildableIngredient(this);
    }
    
    public IRecipe build() {
        final NonNullList<Ingredient> ings = (NonNullList<Ingredient>)NonNullList.func_191197_a(this.inputs.size(), (Object)Ingredient.field_193370_a);
        final NonNullList<Ingredient> stay = (NonNullList<Ingredient>)NonNullList.func_191197_a(this.inputs.size(), (Object)Ingredient.field_193370_a);
        final Map<Ingredient, ItemStack> returns = new HashMap<Ingredient, ItemStack>();
        for (int i = 0; i < ings.size(); ++i) {
            final Ingredient ing = Ingredient.func_193369_a((ItemStack[])this.inputs.get(i));
            ings.set(i, (Object)ing);
            if (this.stay.contains((Object)i)) {
                stay.set(i, (Object)ing);
                if (this.rets.containsKey(i)) {
                    returns.put(ing, this.rets.get(i));
                }
            }
        }
        return this.bake(ings, stay, returns);
    }
    
    protected IRecipe bake(final NonNullList<Ingredient> ings, final NonNullList<Ingredient> stay, final Map<Ingredient, ItemStack> returns) {
        return (IRecipe)new BakedShapelessRecipe(this, this.output, ings, stay, returns);
    }
    
    public static class BuildableIngredient
    {
        final ShapelessRecipeBuilder builder;
        Collection<ItemStack> inputs;
        ItemStack returns;
        boolean stay;
        
        public BuildableIngredient(final ShapelessRecipeBuilder builder) {
            this.inputs = new ArrayList<ItemStack>();
            this.builder = builder;
        }
        
        public BuildableIngredient addItem(final ItemStack stack) {
            this.inputs.add(stack.func_77946_l());
            return this;
        }
        
        public BuildableIngredient addItems(final Collection<ItemStack> stacks) {
            stacks.stream().filter(i -> i != null).forEach(this::addItem);
            return this;
        }
        
        public BuildableIngredient addOreDict(final String od) {
            return this.addItems((Collection<ItemStack>)OreDictionary.getOres(od));
        }
        
        public BuildableIngredient stay() {
            this.stay = true;
            return this;
        }
        
        public BuildableIngredient withReturn(final ItemStack it) {
            this.returns = it;
            return this;
        }
        
        public ShapelessRecipeBuilder build() {
            if (!this.inputs.isEmpty()) {
                if (this.stay || this.returns != null) {
                    final int i = this.builder.inputs.size();
                    this.builder.stay.add((Object)i);
                    if (this.returns != null) {
                        this.builder.rets.put(i, this.returns);
                    }
                }
                this.builder.inputs.add((Object)this.inputs.toArray(new ItemStack[this.inputs.size()]));
            }
            return this.builder;
        }
    }
    
    protected static class BakedShapelessRecipe extends ShapelessRecipes
    {
        private final ShapelessRecipeBuilder builder;
        private final NonNullList<Ingredient> stay;
        private final Map<Ingredient, ItemStack> returns;
        
        public BakedShapelessRecipe(final ShapelessRecipeBuilder builder, final ItemStack output, final NonNullList<Ingredient> ingredients, final NonNullList<Ingredient> stay, final Map<Ingredient, ItemStack> returns) {
            super("", output, (NonNullList)ingredients);
            this.returns = returns;
            this.builder = builder;
            this.stay = stay;
        }
        
        public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
            final NonNullList<ItemStack> its = (NonNullList<ItemStack>)super.func_179532_b(inv);
            for (int i = 0; i < its.size(); ++i) {
                final ItemStack it = inv.func_70301_a(i);
                for (final Ingredient ing : this.stay) {
                    if (ing.apply(it)) {
                        if (this.returns.containsKey(ing)) {
                            ItemStack ret = this.returns.get(ing);
                            if (ret != null) {
                                ret = ret.func_77946_l();
                                ret.func_190920_e(it.func_190916_E() * ret.func_190916_E());
                                its.set(i, (Object)ret);
                            }
                            break;
                        }
                        its.set(i, (Object)it.func_77946_l());
                        break;
                    }
                }
            }
            return its;
        }
    }
}
