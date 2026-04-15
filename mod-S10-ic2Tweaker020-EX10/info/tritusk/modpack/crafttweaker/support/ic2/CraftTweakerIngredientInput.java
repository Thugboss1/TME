// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import net.minecraft.item.crafting.Ingredient;
import java.util.Arrays;
import java.util.List;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IIngredient;
import ic2.api.recipe.IRecipeInput;

final class CraftTweakerIngredientInput implements IRecipeInput
{
    private final IIngredient ingredient;
    
    CraftTweakerIngredientInput(final IIngredient ingredient) {
        this.ingredient = ingredient;
    }
    
    public boolean matches(final ItemStack item) {
        return this.ingredient.matches(CraftTweakerMC.getIItemStack(item));
    }
    
    public int getAmount() {
        return this.ingredient.getAmount();
    }
    
    public List<ItemStack> getInputs() {
        return Arrays.asList(this.toNatives());
    }
    
    public Ingredient getIngredient() {
        return Ingredient.func_193369_a(this.toNatives());
    }
    
    private ItemStack[] toNatives() {
        return CraftTweakerMC.getItemStacks(this.ingredient.getItems());
    }
}
