// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.ingredients;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;

public class IngredientMekIngredientWrapper implements IMekanismIngredient<ItemStack>
{
    private final Ingredient ingredient;
    
    public IngredientMekIngredientWrapper(@Nonnull final Ingredient ingredient) {
        this.ingredient = ingredient;
    }
    
    @Nonnull
    @Override
    public List<ItemStack> getMatching() {
        return Arrays.asList(this.ingredient.func_193365_a());
    }
    
    @Override
    public boolean contains(@Nonnull final ItemStack stack) {
        return this.ingredient.apply(stack);
    }
    
    @Override
    public int hashCode() {
        return this.ingredient.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof IngredientMekIngredientWrapper && this.ingredient.equals(((IngredientMekIngredientWrapper)obj).ingredient);
    }
}
