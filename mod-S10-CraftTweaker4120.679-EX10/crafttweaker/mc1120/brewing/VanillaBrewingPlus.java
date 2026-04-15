// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brewing;

import crafttweaker.api.item.IngredientAny;
import javax.annotation.Nonnull;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IIngredient;
import net.minecraft.util.Tuple;
import java.util.List;
import net.minecraftforge.common.brewing.VanillaBrewingRecipe;

public final class VanillaBrewingPlus extends VanillaBrewingRecipe
{
    private final List<Tuple<IIngredient, IIngredient>> removedRecipes;
    
    public VanillaBrewingPlus(final List<Tuple<IIngredient, IIngredient>> removedRecipes) {
        this.removedRecipes = removedRecipes;
    }
    
    public ItemStack getOutput(final ItemStack input, final ItemStack ingredient) {
        final IItemStack _input = CraftTweakerMC.getIItemStackForMatching(input);
        final IItemStack _ingredient = CraftTweakerMC.getIItemStackForMatching(ingredient);
        if (this.removedRecipes.stream().anyMatch(t -> ((IIngredient)t.func_76341_a()).matches(_input) && ((IIngredient)t.func_76340_b()).matches(_ingredient))) {
            return ItemStack.field_190927_a;
        }
        return super.getOutput(input, ingredient);
    }
    
    public boolean isIngredient(@Nonnull final ItemStack stack) {
        final IItemStack _ingredient = CraftTweakerMC.getIItemStackForMatching(stack);
        return super.isIngredient(stack) && this.removedRecipes.stream().noneMatch(t -> t.func_76341_a() == IngredientAny.INSTANCE && ((IIngredient)t.func_76340_b()).matches(_ingredient));
    }
    
    public ItemStack getRealOutput(final ItemStack input, final ItemStack ingredient) {
        return super.getOutput(input, ingredient);
    }
    
    public List<Tuple<IIngredient, IIngredient>> getRemovedRecipes() {
        return this.removedRecipes;
    }
}
