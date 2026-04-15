// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import java.util.HashSet;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraftforge.oredict.RecipeSorter;
import net.minecraftforge.oredict.ShapedOreRecipe;
import com.rwtema.extrautils2.utils.LogHelper;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.compatibility.XUShapedRecipe;
import com.rwtema.extrautils2.compatibility.XUShapelessRecipe;
import net.minecraft.item.ItemStack;
import java.util.Locale;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import java.util.Set;
import net.minecraft.item.crafting.IRecipe;
import java.util.Collection;

public class CraftingHelper
{
    public static final ThreadLocal<Collection<? super IRecipe>> recipeCallback;
    private static final Set<Class<? extends IRecipe>> registeredRecipes;
    
    public static void addRecipe(final IRecipe recipe) {
        final Collection<? super IRecipe> objects = CraftingHelper.recipeCallback.get();
        if (objects != null) {
            objects.add(recipe);
        }
        registerRecipe(recipe.getClass());
        CompatHelper112.addRecipe(recipe);
    }
    
    public static ResourceLocation createLocation(final String string) {
        return new ResourceLocation("extrautils2", string.toLowerCase(Locale.ENGLISH));
    }
    
    public static void addShapeless(final String location, final ItemStack stack, final Object... recipe) {
        addRecipe((IRecipe)new XUShapelessRecipe(createLocation(location), stack, recipe));
    }
    
    public static void addShaped(final String location, final ItemStack stack, final Object... recipe) {
        addRecipe((IRecipe)new XUShapedRecipe(createLocation(location), stack, recipe));
    }
    
    public static void addShapeless(final String location, final Item stack, final Object... recipe) {
        addRecipe((IRecipe)new XUShapelessRecipe(createLocation(location), stack, recipe));
    }
    
    public static void addShaped(final String location, final Item stack, final Object... recipe) {
        addRecipe((IRecipe)new XUShapedRecipe(createLocation(location), stack, recipe));
    }
    
    public static void addShapeless(final String location, final Block stack, final Object... recipe) {
        addRecipe((IRecipe)new XUShapelessRecipe(createLocation(location), stack, recipe));
    }
    
    public static void addShaped(final String location, final Block stack, final Object... recipe) {
        addRecipe((IRecipe)new XUShapedRecipe(createLocation(location), stack, recipe));
    }
    
    public static void registerRecipe(final Class<? extends IRecipe> recipe) {
        if (CraftingHelper.registeredRecipes.contains(recipe)) {
            return;
        }
        if (!recipe.getName().startsWith("com.rwtema.")) {
            return;
        }
        CraftingHelper.registeredRecipes.add(recipe);
        LogHelper.fine("Registering " + recipe.getSimpleName() + " to RecipeSorter", new Object[0]);
        if (ShapedOreRecipe.class.isAssignableFrom(recipe)) {
            RecipeSorter.register("extrautils2:" + recipe.getSimpleName(), (Class)recipe, RecipeSorter.Category.SHAPED, "after:forge:shapedore");
        }
        else if (ShapelessOreRecipe.class.isAssignableFrom(recipe)) {
            RecipeSorter.register("extrautils2:" + recipe.getSimpleName(), (Class)recipe, RecipeSorter.Category.SHAPELESS, "after:forge:shapelessore before:extrautils2:alwaysLastShapeless");
        }
        else if (ShapedRecipes.class.isAssignableFrom(recipe)) {
            RecipeSorter.register("extrautils2:" + recipe.getSimpleName(), (Class)recipe, RecipeSorter.Category.SHAPED, "after:minecraft:shaped");
        }
        else if (ShapelessRecipes.class.isAssignableFrom(recipe)) {
            RecipeSorter.register("extrautils2:" + recipe.getSimpleName(), (Class)recipe, RecipeSorter.Category.SHAPELESS, "after:minecraft:shapeless before:extrautils2:alwaysLastShapeless");
        }
        else {
            RecipeSorter.register("extrautils2:" + recipe.getSimpleName(), (Class)recipe, RecipeSorter.Category.SHAPELESS, "after:forge:shapelessore");
        }
    }
    
    public static void registerRecipe(final Class<? extends IRecipe> recipe, final RecipeSorter.Category cat, final String s) {
        if (CraftingHelper.registeredRecipes.contains(recipe)) {
            return;
        }
        CraftingHelper.registeredRecipes.add(recipe);
        RecipeSorter.register("extrautils2:" + recipe.getSimpleName(), (Class)recipe, cat, s);
    }
    
    public static void addIngotBlockPackingRecipes(final String base, final ItemStack ingot, final ItemStack block) {
        addShaped(base + "_ingot_to_block", StackHelper.safeCopy(block), "sss", "sss", "sss", 's', StackHelper.safeCopy(ingot));
        addShapeless(base + "_block_to_ingot", ItemHandlerHelper.copyStackWithSize(ingot, 9), block.func_77946_l());
    }
    
    static {
        recipeCallback = new ThreadLocal<Collection<? super IRecipe>>();
        (registeredRecipes = new HashSet<Class<? extends IRecipe>>()).add(AlwaysLast.XUShapedRecipeAlwaysLast.class);
        RecipeSorter.register("extrautils2:alwaysLastShaped", (Class)AlwaysLast.XUShapedRecipeAlwaysLast.class, RecipeSorter.Category.SHAPELESS, "after:minecraft:shaped after:minecraft:shapeless after:forge:shapedore after:forge:shapelessore after:minecraft:repair after:minecraft:pattern_add after:minecraft:mapextending after:minecraft:armordyes after:minecraft:fireworks after:minecraft:bookcloning");
        CraftingHelper.registeredRecipes.add((Class<? extends IRecipe>)AlwaysLast.XUShapelessRecipeAlwaysLast.class);
        RecipeSorter.register("extrautils2:alwaysLastShapeless", (Class)AlwaysLast.XUShapedRecipeAlwaysLast.class, RecipeSorter.Category.SHAPELESS, "after:minecraft:shaped after:minecraft:shapeless after:forge:shapedore after:forge:shapelessore after:minecraft:repair after:minecraft:pattern_add after:minecraft:mapextending after:minecraft:armordyes after:minecraft:fireworks after:minecraft:bookcloning");
    }
}
