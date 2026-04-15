// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import net.minecraft.crash.CrashReportCategory;
import net.minecraft.crash.CrashReport;
import net.minecraft.util.ReportedException;
import net.minecraft.client.Minecraft;
import mezz.jei.ingredients.IngredientRegistry;
import net.minecraft.util.NonNullList;
import java.util.Collection;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import javax.annotation.Nullable;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.Internal;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import mezz.jei.startup.ForgeModIdHelper;
import net.minecraftforge.registries.IForgeRegistryEntry;
import java.util.List;
import java.util.Iterator;
import java.util.Set;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.ingredients.Ingredients;
import mezz.jei.api.recipe.IRecipeWrapper;

public final class ErrorUtil
{
    private ErrorUtil() {
    }
    
    public static <T> String getInfoFromRecipe(final T recipe, final IRecipeWrapper recipeWrapper) {
        final StringBuilder recipeInfoBuilder = new StringBuilder();
        final String recipeName = getNameForRecipe(recipe);
        recipeInfoBuilder.append(recipeName);
        final Ingredients ingredients = new Ingredients();
        try {
            recipeWrapper.getIngredients(ingredients);
        }
        catch (final RuntimeException | LinkageError ignored) {
            recipeInfoBuilder.append("\nFailed to get ingredients from recipe wrapper");
            return recipeInfoBuilder.toString();
        }
        recipeInfoBuilder.append("\nOutputs:");
        final Set<IIngredientType> outputTypes = (Set<IIngredientType>)ingredients.getOutputIngredients().keySet();
        for (final IIngredientType<?> outputType : outputTypes) {
            final List<String> ingredientOutputInfo = getIngredientOutputInfo(outputType, ingredients);
            recipeInfoBuilder.append('\n').append(outputType.getIngredientClass().getName()).append(": ").append(ingredientOutputInfo);
        }
        recipeInfoBuilder.append("\nInputs:");
        final Set<IIngredientType> inputTypes = (Set<IIngredientType>)ingredients.getInputIngredients().keySet();
        for (final IIngredientType<?> inputType : inputTypes) {
            final List<String> ingredientInputInfo = getIngredientInputInfo(inputType, ingredients);
            recipeInfoBuilder.append('\n').append(inputType.getIngredientClass().getName()).append(": ").append(ingredientInputInfo);
        }
        return recipeInfoBuilder.toString();
    }
    
    private static <T> List<String> getIngredientOutputInfo(final IIngredientType<T> ingredientType, final IIngredients ingredients) {
        final List<List<T>> outputs = ingredients.getOutputs(ingredientType);
        return getIngredientInfo(ingredientType, outputs);
    }
    
    private static <T> List<String> getIngredientInputInfo(final IIngredientType<T> ingredientType, final IIngredients ingredients) {
        final List<List<T>> inputs = ingredients.getInputs(ingredientType);
        return getIngredientInfo(ingredientType, inputs);
    }
    
    public static String getNameForRecipe(final Object recipe) {
        if (recipe instanceof IForgeRegistryEntry) {
            final IForgeRegistryEntry registryEntry = (IForgeRegistryEntry)recipe;
            final ResourceLocation registryName = registryEntry.getRegistryName();
            if (registryName != null) {
                final String modId = registryName.func_110624_b();
                final String modName = ForgeModIdHelper.getInstance().getModNameForModId(modId);
                return modName + " " + registryName;
            }
        }
        try {
            return recipe.toString();
        }
        catch (final RuntimeException e) {
            Log.get().error("Failed recipe.toString", (Throwable)e);
            return recipe.getClass().toString();
        }
    }
    
    public static <T> String getInfoFromBrokenCraftingRecipe(final T recipe, final List inputs, final ItemStack output) {
        final StringBuilder recipeInfoBuilder = new StringBuilder();
        final String recipeName = getNameForRecipe(recipe);
        recipeInfoBuilder.append(recipeName);
        recipeInfoBuilder.append("\nOutputs:");
        final List<List<ItemStack>> outputs = Collections.singletonList(Collections.singletonList(output));
        final List<String> ingredientOutputInfo = getIngredientInfo(VanillaTypes.ITEM, outputs);
        recipeInfoBuilder.append('\n').append(ItemStack.class.getName()).append(": ").append(ingredientOutputInfo);
        recipeInfoBuilder.append("\nInputs:");
        final List<List<ItemStack>> inputLists = Internal.getStackHelper().expandRecipeItemStackInputs(inputs, false);
        final List<String> ingredientInputInfo = getIngredientInfo(VanillaTypes.ITEM, inputLists);
        recipeInfoBuilder.append('\n').append(ItemStack.class.getName()).append(": ").append(ingredientInputInfo);
        return recipeInfoBuilder.toString();
    }
    
    public static <T> String getIngredientInfo(final T ingredient) {
        final IIngredientHelper<T> ingredientHelper = Internal.getIngredientRegistry().getIngredientHelper(ingredient);
        return ingredientHelper.getErrorInfo(ingredient);
    }
    
    public static <T> List<String> getIngredientInfo(final IIngredientType<T> ingredientType, final List<? extends List<T>> ingredients) {
        final IIngredientHelper<T> ingredientHelper = Internal.getIngredientRegistry().getIngredientHelper(ingredientType);
        final List<String> allInfos = new ArrayList<String>(ingredients.size());
        for (final List<T> inputList : ingredients) {
            final List<String> infos = new ArrayList<String>(inputList.size());
            for (final T input : inputList) {
                final String errorInfo = ingredientHelper.getErrorInfo(input);
                infos.add(errorInfo);
            }
            allInfos.add(infos.toString());
        }
        return allInfos;
    }
    
    public static String getItemStackInfo(@Nullable final ItemStack itemStack) {
        if (itemStack == null) {
            return "null";
        }
        final Item item = itemStack.func_77973_b();
        final ResourceLocation registryName = item.getRegistryName();
        String itemName;
        if (registryName != null) {
            itemName = registryName.toString();
        }
        else if (item instanceof ItemBlock) {
            final Block block = ((ItemBlock)item).func_179223_d();
            String blockName;
            if (block == null) {
                blockName = "null";
            }
            else {
                final ResourceLocation blockRegistryName = block.getRegistryName();
                if (blockRegistryName != null) {
                    blockName = blockRegistryName.toString();
                }
                else {
                    blockName = block.getClass().getName();
                }
            }
            itemName = "ItemBlock(" + blockName + ")";
        }
        else {
            itemName = item.getClass().getName();
        }
        final NBTTagCompound nbt = itemStack.func_77978_p();
        if (nbt != null) {
            return itemStack + " " + itemName + " nbt:" + nbt;
        }
        return itemStack + " " + itemName;
    }
    
    public static void checkNotEmpty(@Nullable final String string, final String name) {
        if (string == null) {
            throw new NullPointerException(name + " must not be null.");
        }
        if (string.isEmpty()) {
            throw new IllegalArgumentException(name + " must not be empty.");
        }
    }
    
    public static void checkNotEmpty(@Nullable final ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("ItemStack must not be null.");
        }
        if (itemStack.func_190926_b()) {
            final String info = getItemStackInfo(itemStack);
            throw new IllegalArgumentException("ItemStack value must not be empty. " + info);
        }
    }
    
    public static void checkNotEmpty(@Nullable final ItemStack itemStack, final String name) {
        if (itemStack == null) {
            throw new NullPointerException(name + " must not be null.");
        }
        if (itemStack.func_190926_b()) {
            final String info = getItemStackInfo(itemStack);
            throw new IllegalArgumentException("ItemStack " + name + " must not be empty. " + info);
        }
    }
    
    public static <T> void checkNotEmpty(@Nullable final T[] values, final String name) {
        if (values == null) {
            throw new NullPointerException(name + " must not be null.");
        }
        if (values.length <= 0) {
            throw new IllegalArgumentException(name + " must not be empty.");
        }
        for (final T value : values) {
            if (value == null) {
                throw new NullPointerException(name + " must not contain null values.");
            }
        }
    }
    
    public static void checkNotEmpty(@Nullable final Collection values, final String name) {
        if (values == null) {
            throw new NullPointerException(name + " must not be null.");
        }
        if (values.isEmpty()) {
            throw new IllegalArgumentException(name + " must not be empty.");
        }
        if (!(values instanceof NonNullList)) {
            for (final Object value : values) {
                if (value == null) {
                    throw new NullPointerException(name + " must not contain null values.");
                }
            }
        }
    }
    
    public static <T> T checkNotNull(@Nullable final T object, final String name) {
        if (object == null) {
            throw new NullPointerException(name + " must not be null.");
        }
        return object;
    }
    
    public static <T> void checkIsValidIngredient(@Nullable final T ingredient, final String name) {
        checkNotNull(ingredient, name);
        final IngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredient);
        if (!ingredientHelper.isValidIngredient(ingredient)) {
            final String ingredientInfo = ingredientHelper.getErrorInfo(ingredient);
            throw new IllegalArgumentException("Invalid ingredient found. Parameter Name: " + name + " Ingredient Info: " + ingredientInfo);
        }
    }
    
    public static void assertMainThread() {
        final Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft != null && !minecraft.func_152345_ab()) {
            final Thread currentThread = Thread.currentThread();
            throw new IllegalStateException("A JEI API method is being called by another mod from the wrong thread:\n" + currentThread + "\nIt must be called on the main thread by using Minecraft.addScheduledTask.");
        }
    }
    
    public static <T> ReportedException createRenderIngredientException(final Throwable throwable, final T ingredient) {
        final IIngredientHelper<T> ingredientHelper = Internal.getIngredientRegistry().getIngredientHelper(ingredient);
        final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Rendering ingredient");
        final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Ingredient being rendered");
        crashreportcategory.func_189529_a("Ingredient Mod", () -> ForgeModIdHelper.getInstance().getModNameForIngredient(ingredient, ingredientHelper));
        crashreportcategory.func_189529_a("Ingredient Info", () -> ingredientHelper.getErrorInfo(ingredient));
        throw new ReportedException(crashreport);
    }
}
