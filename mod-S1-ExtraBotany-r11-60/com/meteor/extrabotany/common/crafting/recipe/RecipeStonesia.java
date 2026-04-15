// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting.recipe;

import net.minecraftforge.oredict.OreDictionary;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.item.ItemStack;

public class RecipeStonesia
{
    private final int output;
    private final Object input;
    
    public static void addRecipe(final int output, final ItemStack input) {
        ExtraBotanyAPI.stonesiaRecipes.add(new RecipeStonesia(output, input));
    }
    
    public static int getOutput(final ItemStack input) {
        for (final RecipeStonesia recipe : ExtraBotanyAPI.stonesiaRecipes) {
            if (recipe.matches(input)) {
                return recipe.getOutput();
            }
        }
        return 0;
    }
    
    public static List<RecipeStonesia> getRecipeList() {
        return Collections.unmodifiableList((List<? extends RecipeStonesia>)ExtraBotanyAPI.stonesiaRecipes);
    }
    
    public RecipeStonesia(final int output, Object input) {
        this.output = output;
        this.input = input;
        if (input instanceof ItemStack) {
            input = input;
        }
        else {
            if (!(input instanceof String)) {
                throw new IllegalArgumentException("Input must be an ItemStack");
            }
            input = input;
        }
    }
    
    public Object getInput() {
        return this.input;
    }
    
    public int getOutput() {
        return this.output;
    }
    
    public boolean matches(final ItemStack stacks) {
        return !stacks.func_190926_b() && this.areStacksTheSame(this.getInput(), stacks);
    }
    
    private boolean areStacksTheSame(final Object stack, final ItemStack target) {
        return areStacksTheSame(stack, target, false);
    }
    
    public static boolean areStacksTheSame(final Object stack1, final ItemStack stack2, final boolean matchSize) {
        if (stack1 instanceof ItemStack) {
            if (((ItemStack)stack1).func_190926_b() || stack2.func_190926_b()) {
                return false;
            }
            if (((ItemStack)stack1).func_77973_b() == stack2.func_77973_b() && ((ItemStack)stack1).func_77952_i() == stack2.func_77952_i() && (!matchSize || ((ItemStack)stack1).func_190916_E() == stack2.func_190916_E())) {
                if (((ItemStack)stack1).func_77942_o() && stack2.func_77942_o()) {
                    return ((ItemStack)stack1).func_77978_p().equals((Object)stack2.func_77978_p());
                }
                return ((ItemStack)stack1).func_77942_o() == stack2.func_77942_o();
            }
        }
        else if (stack1 instanceof String) {
            for (final ItemStack stack3 : OreDictionary.getOres((String)stack1)) {
                if (stack3.func_77973_b() == stack2.func_77973_b() && stack3.func_77952_i() == stack2.func_77952_i() && (!matchSize || stack3.func_190916_E() == stack2.func_190916_E())) {
                    if (stack3.func_77942_o() && stack2.func_77942_o()) {
                        return stack3.func_77978_p().equals((Object)stack2.func_77978_p());
                    }
                    return stack3.func_77942_o() == stack2.func_77942_o();
                }
            }
        }
        return false;
    }
}
