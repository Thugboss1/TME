// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraftforge.fml.common.Loader;
import cofh.core.util.crafting.ShapelessColorRemoveRecipeFactory;
import cofh.core.util.crafting.ShapelessColorRecipeFactory;
import cofh.core.util.crafting.ShapelessUpgradeKitRecipeFactory;
import cofh.core.util.crafting.ShapelessSecureRecipeFactory;
import cofh.core.util.crafting.ShapelessFluidRecipeFactory;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.ShapelessRecipes;
import cofh.core.util.crafting.ShapedUpgradeRecipeFactory;
import cofh.core.util.crafting.ShapedFluidRecipeFactory;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.GameData;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.item.ItemStack;

public class RecipeHelper
{
    public static void addShapedRecipe(final ItemStack output, final Object... input) {
        final ResourceLocation location = getNameForRecipe(output);
        final CraftingHelper.ShapedPrimer primer = CraftingHelper.parseShaped(input);
        final ShapedRecipes recipe = new ShapedRecipes(output.func_77973_b().getRegistryName().toString(), primer.width, primer.height, primer.input, output);
        recipe.setRegistryName(location);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static void addShapedFluidRecipe(final ItemStack output, final Object... input) {
        final ResourceLocation location = getNameForRecipe(output);
        final CraftingHelper.ShapedPrimer primer = CraftingHelper.parseShaped(input);
        final ShapedFluidRecipeFactory.ShapedFluidRecipe recipe = new ShapedFluidRecipeFactory.ShapedFluidRecipe(location, output, primer);
        recipe.setRegistryName(location);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static void addShapedUpgradeRecipe(final ItemStack output, final Object... input) {
        final ResourceLocation location = getNameForRecipe(output);
        final CraftingHelper.ShapedPrimer primer = CraftingHelper.parseShaped(input);
        final ShapedUpgradeRecipeFactory.ShapedUpgradeRecipe recipe = new ShapedUpgradeRecipeFactory.ShapedUpgradeRecipe(location, output, primer);
        recipe.setRegistryName(location);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static void addShapelessRecipe(final ItemStack output, final Object... input) {
        final ResourceLocation location = getNameForRecipe(output);
        final ShapelessRecipes recipe = new ShapelessRecipes(location.func_110624_b(), output, (NonNullList)buildInput(input));
        recipe.setRegistryName(location);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static void addShapelessFluidRecipe(final ItemStack output, final Object... input) {
        final ResourceLocation location = getNameForRecipe(output);
        final ShapelessFluidRecipeFactory.ShapelessFluidRecipe recipe = new ShapelessFluidRecipeFactory.ShapelessFluidRecipe(location, output, input);
        recipe.setRegistryName(location);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static void addShapelessSecureRecipe(final ItemStack output, final Object... input) {
        final ResourceLocation location = getNameForRecipe(output);
        final ShapelessSecureRecipeFactory.ShapelessSecureRecipe recipe = new ShapelessSecureRecipeFactory.ShapelessSecureRecipe(location, output, input);
        recipe.setRegistryName(location);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static void addShapelessUpgradeKitRecipe(final ItemStack output, final Object... input) {
        final ResourceLocation location = getNameForRecipe(output);
        final ShapelessUpgradeKitRecipeFactory.ShapelessUpgradeKitRecipe recipe = new ShapelessUpgradeKitRecipeFactory.ShapelessUpgradeKitRecipe(location, output, input);
        recipe.setRegistryName(location);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static void addColorRecipe(final ItemStack output, final Object... input) {
        final ResourceLocation location = getNameForRecipe(output);
        final ShapelessColorRecipeFactory.ShapelessColorRecipe recipe = new ShapelessColorRecipeFactory.ShapelessColorRecipe(location, output, input);
        recipe.setRegistryName(location);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static void addColorRemoveRecipe(final ItemStack output, final Object... input) {
        final ResourceLocation location = getNameForRecipe(output);
        final ShapelessColorRemoveRecipeFactory.ShapelessColorRemoveRecipe recipe = new ShapelessColorRemoveRecipeFactory.ShapelessColorRemoveRecipe(location, output, input);
        recipe.setRegistryName(location);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static void addGearRecipe(final ItemStack gear, final String ingot) {
        addShapedRecipe(gear, " X ", "X X", " X ", 'X', ingot);
    }
    
    public static void addGearRecipe(final ItemStack gear, final String ingot, final String center) {
        addShapedRecipe(gear, " X ", "XIX", " X ", 'X', ingot, 'I', center);
    }
    
    public static void addGearRecipe(final ItemStack gear, final String ingot, final ItemStack center) {
        addShapedRecipe(gear, " X ", "XIX", " X ", 'X', ingot, 'I', center);
    }
    
    public static void addGearRecipe(final ItemStack gear, final ItemStack ingot, final String center) {
        addShapedRecipe(gear, " X ", "XIX", " X ", 'X', ingot, 'I', center);
    }
    
    public static void addGearRecipe(final ItemStack gear, final ItemStack ingot, final ItemStack center) {
        addShapedRecipe(ItemHelper.cloneStack(gear), " X ", "XIX", " X ", 'X', ItemHelper.cloneStack(ingot, 1), 'I', ItemHelper.cloneStack(center, 1));
    }
    
    public static void addStorageRecipe(final ItemStack one, final String nine) {
        addShapedRecipe(one, "XXX", "XXX", "XXX", 'X', nine);
    }
    
    public static void addStorageRecipe(final ItemStack one, final ItemStack nine) {
        addShapedRecipe(one, "XXX", "XXX", "XXX", 'X', ItemHelper.cloneStack(nine, 1));
    }
    
    public static void addSmallStorageRecipe(final ItemStack one, final String four) {
        addShapedRecipe(one, "XX", "XX", 'X', four);
    }
    
    public static void addSmallStorageRecipe(final ItemStack one, final ItemStack four) {
        addShapedRecipe(ItemHelper.cloneStack(one), "XX", "XX", 'X', ItemHelper.cloneStack(four, 1));
    }
    
    public static void addReverseStorageRecipe(final ItemStack nine, final String one) {
        addShapelessRecipe(ItemHelper.cloneStack(nine, 9), one);
    }
    
    public static void addReverseStorageRecipe(final ItemStack nine, final ItemStack one) {
        addShapelessRecipe(ItemHelper.cloneStack(nine, 9), ItemHelper.cloneStack(one, 1));
    }
    
    public static void addSmallReverseStorageRecipe(final ItemStack four, final String one) {
        addShapelessRecipe(ItemHelper.cloneStack(four, 4), one);
    }
    
    public static void addSmallReverseStorageRecipe(final ItemStack four, final ItemStack one) {
        addShapelessRecipe(ItemHelper.cloneStack(four, 4), ItemHelper.cloneStack(one, 1));
    }
    
    public static void addTwoWayStorageRecipe(final ItemStack one, final ItemStack nine) {
        addStorageRecipe(one, nine);
        addReverseStorageRecipe(nine, one);
    }
    
    public static void addTwoWayStorageRecipe(final ItemStack one, final String one_ore, final ItemStack nine, final String nine_ore) {
        addStorageRecipe(one, nine_ore);
        addReverseStorageRecipe(nine, one_ore);
    }
    
    public static void addSmallTwoWayStorageRecipe(final ItemStack one, final ItemStack four) {
        addSmallStorageRecipe(one, four);
        addSmallReverseStorageRecipe(four, one);
    }
    
    public static void addSmallTwoWayStorageRecipe(final ItemStack one, final String one_ore, final ItemStack four, final String four_ore) {
        addSmallStorageRecipe(one, four_ore);
        addSmallReverseStorageRecipe(four, one_ore);
    }
    
    public static ResourceLocation getNameForRecipe(final ItemStack output) {
        final ModContainer activeContainer = Loader.instance().activeModContainer();
        ResourceLocation recipeLoc;
        final ResourceLocation baseLoc = recipeLoc = new ResourceLocation(activeContainer.getModId(), output.func_77973_b().getRegistryName().func_110623_a());
        for (int index = 0; CraftingManager.field_193380_a.func_148741_d((Object)recipeLoc); recipeLoc = new ResourceLocation(activeContainer.getModId(), baseLoc.func_110623_a() + "_" + index)) {
            ++index;
        }
        return recipeLoc;
    }
    
    public static NonNullList<Ingredient> buildInput(final Object[] input) {
        final NonNullList<Ingredient> list = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (final Object obj : input) {
            if (obj instanceof Ingredient) {
                list.add((Object)obj);
            }
            else {
                Ingredient ingredient = CraftingHelper.getIngredient(obj);
                if (ingredient == null) {
                    ingredient = Ingredient.field_193370_a;
                }
                list.add((Object)ingredient);
            }
        }
        return list;
    }
    
    public static void addSmelting(final Block input, final ItemStack output, final float xp) {
        GameRegistry.addSmelting(input, output, xp);
    }
    
    public static void addSmelting(final Item input, final ItemStack output, final float xp) {
        GameRegistry.addSmelting(input, output, xp);
    }
    
    public static void addSmelting(final ItemStack input, final ItemStack output, final float xp) {
        GameRegistry.addSmelting(input, output, xp);
    }
    
    public static void addSmelting(final ItemStack input, final ItemStack output) {
        addSmelting(input, output, 0.0f);
    }
    
    public static void addSmelting(final Item input, final ItemStack output) {
        addSmelting(input, output, 0.0f);
    }
    
    public static void addSmelting(final Block input, final ItemStack output) {
        addSmelting(input, output, 0.0f);
    }
}
