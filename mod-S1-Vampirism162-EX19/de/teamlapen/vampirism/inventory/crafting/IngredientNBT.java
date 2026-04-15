// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory.crafting;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

public class IngredientNBT extends Ingredient
{
    private final ItemStack stack;
    
    public IngredientNBT(final ItemStack stack) {
        super(new ItemStack[] { stack });
        this.stack = stack;
    }
    
    public boolean apply(@Nullable final ItemStack input) {
        return input != null && ItemStack.areItemStacksEqualUsingNBTShareTag(this.stack, input);
    }
}
