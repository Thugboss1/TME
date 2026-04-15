// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.recipe;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.item.ItemBlock;
import vazkii.arl.interf.IRecipeGrouped;
import java.util.Objects;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraftforge.registries.IForgeRegistryEntry;
import vazkii.arl.util.ProxyRegistry;
import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import net.minecraft.item.crafting.ShapedRecipes;
import java.util.Arrays;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import java.util.List;

public final class RecipeHandler
{
    private static final List<ResourceLocation> usedNames;
    
    public static void addOreDictRecipe(final ItemStack output, final Object... inputs) {
        addShapedRecipe(null, output, inputs);
    }
    
    public static void addShapelessOreDictRecipe(final ItemStack output, final Object... inputs) {
        addShapelessRecipe(null, output, inputs);
    }
    
    public static void addOreDictRecipe(final MultiRecipe multi, final ItemStack output, final Object... inputs) {
        addShapedRecipe(multi, output, inputs);
    }
    
    public static void addShapelessOreDictRecipe(final MultiRecipe multi, final ItemStack output, final Object... inputs) {
        addShapelessRecipe(multi, output, inputs);
    }
    
    public static void addShapelessRecipe(final ItemStack output, final Object... inputs) {
        addShapelessRecipe(null, output, inputs);
    }
    
    public static void addShapedRecipe(final ItemStack output, final Object... inputs) {
        addShapedRecipe(null, output, inputs);
    }
    
    public static void addShapelessRecipe(final MultiRecipe multi, final ItemStack output, final Object... inputs) {
        final String namespace = getNamespace();
        final NonNullList<Ingredient> ingredients = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (final Object input : inputs) {
            ingredients.add((Object)asIngredient(input));
        }
        if (ingredients.isEmpty()) {
            throw new IllegalArgumentException("No ingredients for shapeless recipe");
        }
        if (ingredients.size() > 9) {
            throw new IllegalArgumentException("Too many ingredients for shapeless recipe");
        }
        final ShapelessRecipes recipe = new ShapelessRecipes(outputGroup(namespace, output), output, (NonNullList)ingredients);
        if (multi != null) {
            multi.addRecipe((IRecipe)recipe);
        }
        else {
            addRecipe(unusedLocForOutput(namespace, output), (IRecipe)recipe);
        }
    }
    
    public static void addShapedRecipe(final MultiRecipe multi, final ItemStack output, final Object... inputs) {
        final String namespace = getNamespace();
        final ArrayList<String> pattern = Lists.newArrayList();
        final Map<String, Ingredient> key = Maps.newHashMap();
        final Iterator itr = Arrays.asList(inputs).iterator();
        while (itr.hasNext()) {
            final Object obj = itr.next();
            if (obj instanceof String) {
                final String str = (String)obj;
                if (str.length() > 3) {
                    throw new IllegalArgumentException("Invalid string length for recipe " + str.length());
                }
                if (pattern.size() > 2) {
                    throw new IllegalArgumentException("Recipe has too many crafting rows!");
                }
                pattern.add(str);
            }
            else {
                if (!(obj instanceof Character)) {
                    throw new IllegalArgumentException("Unexpected argument of type " + obj.getClass().toString());
                }
                key.put(((Character)obj).toString(), asIngredient(itr.next()));
            }
        }
        final int width = pattern.get(0).length();
        final int height = pattern.size();
        try {
            key.put(" ", Ingredient.field_193370_a);
            final NonNullList<Ingredient> ingredients = prepareMaterials(pattern.toArray(new String[0]), key, width, height);
            final ShapedRecipes recipe = new ShapedRecipes(outputGroup(namespace, output), width, height, (NonNullList)ingredients, output);
            if (multi != null) {
                multi.addRecipe((IRecipe)recipe);
            }
            else {
                addRecipe(unusedLocForOutput(namespace, output), (IRecipe)recipe);
            }
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
    }
    
    private static NonNullList<Ingredient> prepareMaterials(final String[] ingredientKeys, final Map<String, Ingredient> ingredients, final int width, final int height) {
        final NonNullList<Ingredient> ingredientList = (NonNullList<Ingredient>)NonNullList.func_191197_a(width * height, (Object)Ingredient.field_193370_a);
        for (int i = 0; i < ingredientKeys.length; ++i) {
            for (int j = 0; j < ingredientKeys[i].length(); ++j) {
                final String s = ingredientKeys[i].substring(j, j + 1);
                final Ingredient ingredient = ingredients.get(s);
                ingredientList.set(j + width * i, (Object)ingredient);
            }
        }
        return ingredientList;
    }
    
    public static void addRecipe(final ResourceLocation res, final IRecipe recipe) {
        if (!(recipe instanceof ModRecipe) && recipe.func_77571_b().func_190926_b()) {
            throw new IllegalArgumentException("Illegal recipe output");
        }
        recipe.setRegistryName(res);
        RecipeHandler.usedNames.add(res);
        ProxyRegistry.register((net.minecraftforge.registries.IForgeRegistryEntry<IForgeRegistryEntry>)recipe);
    }
    
    public static Ingredient compound(final Object... objects) {
        final List<Ingredient> ingredients = Arrays.stream(objects).map((Function<? super Object, ?>)RecipeHandler::asIngredient).collect((Collector<? super Object, ?, List<Ingredient>>)Collectors.toList());
        return (Ingredient)new PublicCompoundIngredient(ingredients);
    }
    
    public static Ingredient asIngredient(final Object object) {
        if (object instanceof Ingredient) {
            return (Ingredient)object;
        }
        if (object instanceof Item) {
            return Ingredient.func_193367_a((Item)object);
        }
        if (object instanceof Block) {
            return Ingredient.func_193369_a(new ItemStack[] { ProxyRegistry.newStack((Block)object) });
        }
        if (object instanceof ItemStack) {
            return Ingredient.func_193369_a(new ItemStack[] { (ItemStack)object });
        }
        if (object instanceof String) {
            return (Ingredient)new OreIngredient((String)object);
        }
        throw new IllegalArgumentException("Cannot convert object of type " + object.getClass().toString() + " to an Ingredient!");
    }
    
    private static ResourceLocation unusedLocForOutput(final String namespace, final ItemStack output) {
        ResourceLocation recipeLoc;
        final ResourceLocation baseLoc = recipeLoc = new ResourceLocation(namespace, Objects.requireNonNull(output.func_77973_b().getRegistryName()).func_110623_a());
        for (int index = 0; RecipeHandler.usedNames.contains(recipeLoc); recipeLoc = new ResourceLocation(namespace, baseLoc.func_110623_a() + "_" + index)) {
            ++index;
        }
        return recipeLoc;
    }
    
    private static String outputGroup(final String namespace, final ItemStack output) {
        final Item item = output.func_77973_b();
        if (item instanceof IRecipeGrouped) {
            return namespace + ":" + ((IRecipeGrouped)item).getRecipeGroup();
        }
        if (item instanceof ItemBlock) {
            final Block block = ((ItemBlock)item).func_179223_d();
            if (block instanceof IRecipeGrouped) {
                return namespace + ":" + ((IRecipeGrouped)block).getRecipeGroup();
            }
        }
        return Objects.requireNonNull(output.func_77973_b().getRegistryName()).toString();
    }
    
    private static String getNamespace() {
        return Objects.requireNonNull(Loader.instance().activeModContainer()).getModId();
    }
    
    static {
        usedNames = new ArrayList<ResourceLocation>();
    }
}
