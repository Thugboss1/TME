// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.recipes;

import net.minecraft.inventory.IInventory;
import forestry.api.recipes.IDescriptiveRecipe;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.List;
import java.util.Iterator;
import javax.annotation.Nullable;
import forestry.core.utils.ItemStackUtil;
import forestry.worktable.inventory.InventoryCraftingForestry;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.api.recipes.RecipeManagers;
import forestry.core.fluids.Fluids;
import net.minecraft.item.ItemStack;

public abstract class RecipeUtil
{
    public static void addFermenterRecipes(final ItemStack resource, final int fermentationValue, final Fluids output) {
        if (RecipeManagers.fermenterManager == null) {
            return;
        }
        final FluidStack outputStack = output.getFluid(1);
        if (outputStack == null) {
            return;
        }
        RecipeManagers.fermenterManager.addRecipe(resource, fermentationValue, 1.0f, outputStack, new FluidStack(FluidRegistry.WATER, 1));
        if (FluidRegistry.isFluidRegistered(Fluids.JUICE.getFluid())) {
            RecipeManagers.fermenterManager.addRecipe(resource, fermentationValue, 1.5f, outputStack, Fluids.JUICE.getFluid(1));
        }
        if (FluidRegistry.isFluidRegistered(Fluids.FOR_HONEY.getFluid())) {
            RecipeManagers.fermenterManager.addRecipe(resource, fermentationValue, 1.5f, outputStack, Fluids.FOR_HONEY.getFluid(1));
        }
    }
    
    public static void addFermenterRecipes(final String resource, final int fermentationValue, final Fluids output) {
        if (RecipeManagers.fermenterManager == null) {
            return;
        }
        final FluidStack outputStack = output.getFluid(1);
        if (outputStack == null) {
            return;
        }
        RecipeManagers.fermenterManager.addRecipe(resource, fermentationValue, 1.0f, outputStack, new FluidStack(FluidRegistry.WATER, 1));
        if (FluidRegistry.isFluidRegistered(Fluids.JUICE.getFluid())) {
            RecipeManagers.fermenterManager.addRecipe(resource, fermentationValue, 1.5f, outputStack, Fluids.JUICE.getFluid(1));
        }
        if (FluidRegistry.isFluidRegistered(Fluids.FOR_HONEY.getFluid())) {
            RecipeManagers.fermenterManager.addRecipe(resource, fermentationValue, 1.5f, outputStack, Fluids.FOR_HONEY.getFluid(1));
        }
    }
    
    @Nullable
    public static InventoryCraftingForestry getCraftRecipe(final InventoryCrafting originalCrafting, final NonNullList<ItemStack> availableItems, final World world, final IRecipe recipe) {
        if (!recipe.func_77569_a(originalCrafting, world)) {
            return null;
        }
        final ItemStack expectedOutput = recipe.func_77572_b(originalCrafting);
        if (expectedOutput.func_190926_b()) {
            return null;
        }
        final InventoryCraftingForestry crafting = new InventoryCraftingForestry();
        final NonNullList<ItemStack> stockCopy = ItemStackUtil.condenseStacks(availableItems);
        for (int slot = 0; slot < originalCrafting.func_70302_i_(); ++slot) {
            final ItemStack stackInSlot = originalCrafting.func_70301_a(slot);
            if (!stackInSlot.func_190926_b()) {
                final ItemStack equivalent = getCraftingEquivalent(stockCopy, originalCrafting, slot, world, recipe, expectedOutput);
                if (equivalent.func_190926_b()) {
                    return null;
                }
                crafting.func_70299_a(slot, equivalent);
            }
        }
        if (recipe.func_77569_a((InventoryCrafting)crafting, world)) {
            final ItemStack output = recipe.func_77572_b((InventoryCrafting)crafting);
            if (ItemStack.func_77989_b(output, expectedOutput)) {
                return crafting;
            }
        }
        return null;
    }
    
    private static ItemStack getCraftingEquivalent(final NonNullList<ItemStack> stockCopy, final InventoryCrafting crafting, final int slot, final World world, final IRecipe recipe, final ItemStack expectedOutput) {
        final ItemStack originalStack = crafting.func_70301_a(slot);
        for (final ItemStack stockStack : stockCopy) {
            if (!stockStack.func_190926_b()) {
                final ItemStack singleStockStack = ItemStackUtil.createCopyWithCount(stockStack, 1);
                crafting.func_70299_a(slot, singleStockStack);
                if (!recipe.func_77569_a(crafting, world)) {
                    continue;
                }
                final ItemStack output = recipe.func_77572_b(crafting);
                if (ItemStack.func_77989_b(output, expectedOutput)) {
                    crafting.func_70299_a(slot, originalStack);
                    return stockStack.func_77979_a(1);
                }
                continue;
            }
        }
        crafting.func_70299_a(slot, originalStack);
        return ItemStack.field_190927_a;
    }
    
    public static List<IRecipe> findMatchingRecipes(final InventoryCrafting inventory, final World world) {
        return ForgeRegistries.RECIPES.getValuesCollection().stream().filter(recipe -> recipe.func_77569_a(inventory, world)).collect((Collector<? super Object, ?, List<IRecipe>>)Collectors.toList());
    }
    
    public static void addRecipe(final String recipeName, final Block block, final Object... obj) {
        addRecipe(recipeName, new ItemStack(block), obj);
    }
    
    public static void addRecipe(final String recipeName, final Item item, final Object... obj) {
        addRecipe(recipeName, new ItemStack(item), obj);
    }
    
    public static void addRecipe(final String recipeName, final ItemStack itemstack, final Object... obj) {
        final ShapedRecipeCustom recipe = new ShapedRecipeCustom(itemstack, obj);
        recipe.setRegistryName("forestry", recipeName);
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)recipe);
    }
    
    public static void addShapelessRecipe(final String recipeName, final Item item, final Object... obj) {
        addShapelessRecipe(recipeName, new ItemStack(item), obj);
    }
    
    public static void addShapelessRecipe(final String recipeName, final ItemStack itemstack, final Object... obj) {
        final ShapelessOreRecipe recipe = new ShapelessOreRecipe((ResourceLocation)null, itemstack, obj);
        recipe.setRegistryName("forestry", recipeName);
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)recipe);
    }
    
    public static void addSmelting(final ItemStack res, final Item prod, final float xp) {
        addSmelting(res, new ItemStack(prod), xp);
    }
    
    public static void addSmelting(final ItemStack res, final ItemStack prod, final float xp) {
        GameRegistry.addSmelting(res, prod, xp);
    }
    
    @Nullable
    public static String[][] matches(final IDescriptiveRecipe recipe, final IInventory inventoryCrafting) {
        final NonNullList<NonNullList<ItemStack>> recipeIngredients = recipe.getRawIngredients();
        final NonNullList<String> oreDicts = recipe.getOreDicts();
        final int width = recipe.getWidth();
        final int height = recipe.getHeight();
        return matches(recipeIngredients, oreDicts, width, height, inventoryCrafting);
    }
    
    @Nullable
    public static String[][] matches(final NonNullList<NonNullList<ItemStack>> recipeIngredients, final NonNullList<String> oreDicts, final int width, final int height, final IInventory inventoryCrafting) {
        final ItemStack[][] resources = getResources(inventoryCrafting);
        return matches(recipeIngredients, oreDicts, width, height, resources);
    }
    
    public static ItemStack[][] getResources(final IInventory inventoryCrafting) {
        final ItemStack[][] resources = new ItemStack[3][3];
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                final int k = i + j * 3;
                resources[i][j] = inventoryCrafting.func_70301_a(k);
            }
        }
        return resources;
    }
    
    @Nullable
    public static String[][] matches(final NonNullList<NonNullList<ItemStack>> recipeIngredients, final NonNullList<String> oreDicts, final int width, final int height, final ItemStack[][] resources) {
        for (int i = 0; i <= 3 - width; ++i) {
            for (int j = 0; j <= 3 - height; ++j) {
                String[][] resourceDicts = checkMatch(recipeIngredients, oreDicts, width, height, resources, i, j, true);
                if (resourceDicts != null) {
                    return resourceDicts;
                }
                resourceDicts = checkMatch(recipeIngredients, oreDicts, width, height, resources, i, j, false);
                if (resourceDicts != null) {
                    return resourceDicts;
                }
            }
        }
        return null;
    }
    
    @Nullable
    private static String[][] checkMatch(final NonNullList<NonNullList<ItemStack>> recipeIngredients, final NonNullList<String> oreDicts, final int width, final int height, final ItemStack[][] resources, final int xInGrid, final int yInGrid, final boolean mirror) {
        final String[][] resourceDicts = new String[3][3];
        for (int k = 0; k < 3; ++k) {
            for (int l = 0; l < 3; ++l) {
                final ItemStack resource = resources[k][l];
                final int widthIt = k - xInGrid;
                final int heightIt = l - yInGrid;
                NonNullList<ItemStack> recipeIngredient = null;
                String oreDict = "";
                if (widthIt >= 0 && heightIt >= 0 && widthIt < width && heightIt < height) {
                    int position;
                    if (mirror) {
                        position = width - widthIt - 1 + heightIt * width;
                    }
                    else {
                        position = widthIt + heightIt * width;
                    }
                    recipeIngredient = (NonNullList<ItemStack>)recipeIngredients.get(position);
                    oreDict = (String)oreDicts.get(position);
                }
                if (!checkIngredientMatch(recipeIngredient, resource)) {
                    return null;
                }
                resourceDicts[k][l] = oreDict;
            }
        }
        return resourceDicts;
    }
    
    private static boolean checkIngredientMatch(@Nullable final NonNullList<ItemStack> recipeIngredient, final ItemStack resource) {
        if (recipeIngredient == null || recipeIngredient.isEmpty()) {
            return resource.func_190926_b();
        }
        for (final ItemStack item : recipeIngredient) {
            if (ItemStackUtil.isCraftingEquivalent(item, resource)) {
                return true;
            }
        }
        return false;
    }
}
