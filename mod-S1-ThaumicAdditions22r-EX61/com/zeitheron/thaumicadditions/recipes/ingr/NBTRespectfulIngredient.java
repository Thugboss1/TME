// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.recipes.ingr;

import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

public class NBTRespectfulIngredient extends Ingredient
{
    private final ItemStack[] matchingNBTStacks;
    
    public NBTRespectfulIngredient(final ItemStack... stacks) {
        super(stacks);
        this.matchingNBTStacks = stacks;
    }
    
    public boolean apply(@Nullable final ItemStack stack) {
        if (stack == null || stack.func_190926_b()) {
            return false;
        }
        for (final ItemStack itemstack : this.matchingNBTStacks) {
            if (itemstack.func_77973_b() == stack.func_77973_b()) {
                final int i = itemstack.func_77960_j();
                if (i == 32767 || i == stack.func_77960_j()) {
                    return Objects.equals(itemstack.func_77978_p(), stack.func_77978_p());
                }
            }
        }
        return false;
    }
}
