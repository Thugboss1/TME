// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting.recipe;

import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.item.ItemStack;

public class RecipeOmniviolet
{
    private final int output;
    private final ItemStack input;
    
    public static void addRecipe(final int output, final ItemStack input) {
        ExtraBotanyAPI.omnivioletRecipes.add(new RecipeOmniviolet(output, input));
    }
    
    public static int getOutput(final ItemStack input) {
        for (final RecipeOmniviolet recipe : ExtraBotanyAPI.omnivioletRecipes) {
            if (recipe.matches(input)) {
                return recipe.getOutput();
            }
        }
        return 0;
    }
    
    public static List<RecipeOmniviolet> getRecipeList() {
        return Collections.unmodifiableList((List<? extends RecipeOmniviolet>)ExtraBotanyAPI.omnivioletRecipes);
    }
    
    public RecipeOmniviolet(final int output, ItemStack input) {
        this.output = output;
        this.input = input.func_77946_l();
        if (input instanceof ItemStack) {
            input = input.func_77946_l();
            return;
        }
        throw new IllegalArgumentException("Input must be an ItemStack");
    }
    
    public ItemStack getInput() {
        return this.input.func_77946_l();
    }
    
    public int getOutput() {
        return this.output;
    }
    
    public boolean matches(final ItemStack stacks) {
        return !stacks.func_190926_b() && this.areStacksTheSame(this.getInput(), stacks);
    }
    
    private boolean areStacksTheSame(final ItemStack stack, final ItemStack target) {
        return areStacksTheSame(stack, target, false);
    }
    
    public static boolean areStacksTheSame(final ItemStack stack1, final ItemStack stack2, final boolean matchSize) {
        if (stack1.func_190926_b() || stack2.func_190926_b()) {
            return false;
        }
        if (stack1.func_77973_b() != stack2.func_77973_b() || stack1.func_77952_i() != stack2.func_77952_i() || (matchSize && stack1.func_190916_E() != stack2.func_190916_E())) {
            return false;
        }
        if (stack1.func_77942_o() && stack2.func_77942_o()) {
            return stack1.func_77978_p().equals((Object)stack2.func_77978_p());
        }
        return stack1.func_77942_o() == stack2.func_77942_o();
    }
}
