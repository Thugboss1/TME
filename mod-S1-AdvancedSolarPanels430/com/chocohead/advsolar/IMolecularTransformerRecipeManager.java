// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar;

import ic2.api.recipe.IRecipeInput;
import net.minecraft.item.ItemStack;
import ic2.api.recipe.IMachineRecipeManager;

public interface IMolecularTransformerRecipeManager extends IMachineRecipeManager<Input, ItemStack, ItemStack>
{
    public static final IMolecularTransformerRecipeManager RECIPES = new MolecularTransformerRecipeManager();
    
    boolean addRecipe(final IRecipeInput p0, final int p1, final ItemStack p2, final boolean p3);
    
    int getTotalEUNeeded(final ItemStack p0);
    
    public static final class Input
    {
        public final IRecipeInput input;
        public final int totalEU;
        
        public Input(final IRecipeInput input, final int totalEU) {
            this.input = input;
            this.totalEU = totalEU;
        }
        
        @Override
        public String toString() {
            return "MTInput<" + this.input + ", " + this.totalEU + '>';
        }
    }
}
