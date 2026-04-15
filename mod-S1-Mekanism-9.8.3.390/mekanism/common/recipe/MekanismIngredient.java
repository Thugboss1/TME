// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe;

import net.minecraftforge.common.crafting.CraftingHelper;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;
import mekanism.common.util.RecipeUtils;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

public class MekanismIngredient extends Ingredient
{
    private final ItemStack stack;
    
    protected MekanismIngredient(final ItemStack stack) {
        super(new ItemStack[] { stack });
        this.stack = stack;
    }
    
    @Nonnull
    public static Ingredient fromStacks(final ItemStack... stacks) {
        if (stacks.length > 0) {
            for (final ItemStack itemstack : stacks) {
                if (!itemstack.func_190926_b()) {
                    return new MekanismIngredient(itemstack);
                }
            }
        }
        return MekanismIngredient.field_193370_a;
    }
    
    public boolean apply(@Nullable final ItemStack input) {
        return input != null && RecipeUtils.areItemsEqualForCrafting(this.stack, input);
    }
    
    public static class IngredientFactory implements IIngredientFactory
    {
        @Nonnull
        public Ingredient parse(final JsonContext context, final JsonObject json) {
            final ItemStack stack = CraftingHelper.getItemStack(json, context);
            return MekanismIngredient.fromStacks(stack);
        }
    }
}
