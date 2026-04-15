// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.brewing;

import net.minecraft.util.NonNullList;
import mezz.jei.util.Log;
import mezz.jei.config.Config;
import mezz.jei.Internal;
import net.minecraftforge.common.brewing.AbstractBrewingRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.PotionType;
import java.util.Iterator;
import java.util.Collections;
import java.util.Objects;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.init.PotionTypes;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraftforge.common.brewing.VanillaBrewingRecipe;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import java.util.HashSet;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientRegistry;
import java.util.Set;

public class BrewingRecipeMaker
{
    private final Set<Class> unhandledRecipeClasses;
    private final Set<BrewingRecipeWrapper> disabledRecipes;
    private final IIngredientRegistry ingredientRegistry;
    
    public static List<BrewingRecipeWrapper> getBrewingRecipes(final IIngredientRegistry ingredientRegistry) {
        final BrewingRecipeMaker brewingRecipeMaker = new BrewingRecipeMaker(ingredientRegistry);
        return brewingRecipeMaker.getBrewingRecipes();
    }
    
    private BrewingRecipeMaker(final IIngredientRegistry ingredientRegistry) {
        this.unhandledRecipeClasses = new HashSet<Class>();
        this.disabledRecipes = new HashSet<BrewingRecipeWrapper>();
        this.ingredientRegistry = ingredientRegistry;
    }
    
    private List<BrewingRecipeWrapper> getBrewingRecipes() {
        this.unhandledRecipeClasses.clear();
        final Set<BrewingRecipeWrapper> recipes = new HashSet<BrewingRecipeWrapper>();
        final Collection<IBrewingRecipe> brewingRecipes = BrewingRecipeRegistry.getRecipes();
        brewingRecipes.stream().filter(r -> r instanceof VanillaBrewingRecipe).map(r -> (VanillaBrewingRecipe)r).findFirst().ifPresent(vanillaBrewingRecipe -> this.addVanillaBrewingRecipes(recipes, vanillaBrewingRecipe));
        this.addModdedBrewingRecipes(brewingRecipes, recipes);
        final List<BrewingRecipeWrapper> recipeList = new ArrayList<BrewingRecipeWrapper>(recipes);
        recipeList.sort(Comparator.comparingInt(BrewingRecipeWrapper::getBrewingSteps));
        return recipeList;
    }
    
    private void addVanillaBrewingRecipes(final Collection<BrewingRecipeWrapper> recipes, final VanillaBrewingRecipe vanillaBrewingRecipe) {
        final List<ItemStack> potionIngredients = this.ingredientRegistry.getPotionIngredients();
        final List<ItemStack> knownPotions = new ArrayList<ItemStack>();
        knownPotions.add(BrewingRecipeUtil.WATER_BOTTLE);
        boolean foundNewPotions;
        do {
            final List<ItemStack> newPotions = this.getNewPotions(knownPotions, potionIngredients, recipes, vanillaBrewingRecipe);
            foundNewPotions = !newPotions.isEmpty();
            knownPotions.addAll(newPotions);
        } while (foundNewPotions);
    }
    
    private List<ItemStack> getNewPotions(final List<ItemStack> knownPotions, final List<ItemStack> potionIngredients, final Collection<BrewingRecipeWrapper> recipes, final VanillaBrewingRecipe vanillaBrewingRecipe) {
        final List<ItemStack> newPotions = new ArrayList<ItemStack>();
        for (final ItemStack potionInput : knownPotions) {
            for (final ItemStack potionIngredient : potionIngredients) {
                final ItemStack potionOutput = vanillaBrewingRecipe.getOutput(potionInput.func_77946_l(), potionIngredient);
                if (potionOutput.func_190926_b()) {
                    continue;
                }
                if (potionInput.func_77973_b() == potionOutput.func_77973_b()) {
                    final PotionType potionOutputType = PotionUtils.func_185191_c(potionOutput);
                    if (potionOutputType == PotionTypes.field_185230_b) {
                        continue;
                    }
                    final PotionType potionInputType = PotionUtils.func_185191_c(potionInput);
                    final ResourceLocation inputId = ForgeRegistries.POTION_TYPES.getKey((IForgeRegistryEntry)potionInputType);
                    final ResourceLocation outputId = ForgeRegistries.POTION_TYPES.getKey((IForgeRegistryEntry)potionOutputType);
                    if (Objects.equals(inputId, outputId)) {
                        continue;
                    }
                }
                final BrewingRecipeWrapper recipe = new BrewingRecipeWrapper(Collections.singletonList(potionIngredient), potionInput.func_77946_l(), potionOutput);
                if (recipes.contains(recipe) || this.disabledRecipes.contains(recipe)) {
                    continue;
                }
                if (BrewingRecipeRegistry.hasOutput(potionInput, potionIngredient)) {
                    recipes.add(recipe);
                }
                else {
                    this.disabledRecipes.add(recipe);
                }
                newPotions.add(potionOutput);
            }
        }
        return newPotions;
    }
    
    private void addModdedBrewingRecipes(final Collection<IBrewingRecipe> brewingRecipes, final Collection<BrewingRecipeWrapper> recipes) {
        for (final IBrewingRecipe iBrewingRecipe : brewingRecipes) {
            if (iBrewingRecipe instanceof AbstractBrewingRecipe) {
                final AbstractBrewingRecipe brewingRecipe = (AbstractBrewingRecipe)iBrewingRecipe;
                final NonNullList<ItemStack> ingredientList = Internal.getStackHelper().toItemStackList(brewingRecipe.getIngredient());
                if (ingredientList.isEmpty()) {
                    continue;
                }
                ItemStack input = brewingRecipe.getInput();
                if (ItemStack.func_77989_b(input, BrewingRecipeUtil.POTION)) {
                    input = BrewingRecipeUtil.WATER_BOTTLE;
                }
                final ItemStack output = brewingRecipe.getOutput();
                final BrewingRecipeWrapper recipe = new BrewingRecipeWrapper((List<ItemStack>)ingredientList, input, output);
                recipes.add(recipe);
            }
            else {
                if (iBrewingRecipe instanceof VanillaBrewingRecipe) {
                    continue;
                }
                final Class recipeClass = iBrewingRecipe.getClass();
                if (this.unhandledRecipeClasses.contains(recipeClass)) {
                    continue;
                }
                this.unhandledRecipeClasses.add(recipeClass);
                if (!Config.isDebugModeEnabled()) {
                    continue;
                }
                Log.get().debug("Can't handle brewing recipe class: {}", (Object)recipeClass);
            }
        }
    }
}
