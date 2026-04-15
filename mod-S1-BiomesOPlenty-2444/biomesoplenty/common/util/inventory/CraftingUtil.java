// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util.inventory;

import com.google.gson.GsonBuilder;
import java.util.Set;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.Sets;
import com.google.common.collect.BiMap;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Arrays;
import net.minecraft.item.crafting.CraftingManager;
import biomesoplenty.core.BiomesOPlenty;
import org.apache.commons.io.FileUtils;
import com.google.common.base.Charsets;
import net.minecraft.util.ResourceLocation;
import java.util.ArrayList;
import net.minecraft.item.crafting.ShapedRecipes;
import java.util.List;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreIngredient;
import java.util.Map;
import java.io.File;
import com.google.gson.Gson;

public class CraftingUtil
{
    private static final Gson SERIALIZER;
    public static final File RECIPES_DIR;
    public static boolean doRegistration;
    public static boolean generateJson;
    private static Map<OreIngredient, String> ingredientOreMap;
    
    public static void addShapelessRecipe(final ItemStack output, final Object... inputs) {
        final NonNullList<Ingredient> ingredients = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (final Object input : inputs) {
            final Ingredient ingredient = CraftingHelper.getIngredient(input);
            if (ingredient instanceof OreIngredient) {
                CraftingUtil.ingredientOreMap.put((OreIngredient)ingredient, (String)input);
            }
            ingredients.add((Object)ingredient);
        }
        if (ingredients.isEmpty()) {
            throw new IllegalArgumentException("No ingredients for shapeless recipe");
        }
        if (ingredients.size() > 9) {
            throw new IllegalArgumentException("Too many ingredients for shapeless recipe");
        }
        final ShapelessRecipes recipe = new ShapelessRecipes("", output, (NonNullList)ingredients);
        registerRecipe(unusedLocForOutput(output), (IRecipe)recipe);
    }
    
    public static void addShapedRecipe(final ItemStack output, final Object... inputs) {
        final ArrayList<String> pattern = Lists.newArrayList();
        final Map<String, Ingredient> key = Maps.newHashMap();
        parseRecipe(pattern, key, inputs);
        final int width = pattern.get(0).length();
        final int height = pattern.size();
        final NonNullList<Ingredient> ingredients = (NonNullList<Ingredient>)ShapedRecipes.func_192402_a((String[])pattern.toArray(new String[pattern.size()]), (Map)key, width, height);
        final ShapedRecipes recipe = new ShapedRecipes("", width, height, (NonNullList)ingredients, output);
        registerRecipe(unusedLocForOutput(output), (IRecipe)recipe);
    }
    
    public static void addRecipe(final String name, final IRecipe recipe) {
        final ResourceLocation location = new ResourceLocation("biomesoplenty", name);
        registerRecipe(location, recipe);
    }
    
    private static void registerRecipe(final ResourceLocation location, final IRecipe recipe) {
        if (CraftingUtil.generateJson && (recipe instanceof ShapedRecipes || recipe instanceof ShapelessRecipes)) {
            final String json = createJsonRecipe(recipe);
            final File recipeFile = new File(CraftingUtil.RECIPES_DIR, location.func_110623_a() + ".json");
            try {
                FileUtils.writeStringToFile(recipeFile, json, Charsets.US_ASCII);
            }
            catch (final Exception e) {
                BiomesOPlenty.logger.error("Could not write recipe to file " + recipeFile.getName());
            }
        }
        if (!CraftingUtil.doRegistration) {
            return;
        }
        if (CraftingManager.field_193380_a.func_148741_d((Object)location)) {
            throw new IllegalStateException("Duplicate recipe ignored with ID " + location);
        }
        CraftingManager.field_193380_a.func_177775_a(CraftingManager.field_193380_a.func_148742_b().size(), (Object)location, (Object)recipe);
    }
    
    private static void parseRecipe(final List<String> pattern, final Map<String, Ingredient> key, final Object... inputs) {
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
                final Object next = itr.next();
                final Ingredient ingredient = CraftingHelper.getIngredient(next);
                if (ingredient instanceof OreIngredient) {
                    CraftingUtil.ingredientOreMap.put((OreIngredient)ingredient, (String)next);
                }
                key.put(((Character)obj).toString(), ingredient);
            }
        }
        key.put(" ", Ingredient.field_193370_a);
    }
    
    private static ResourceLocation unusedLocForOutput(final ItemStack output) {
        ResourceLocation recipeLoc;
        final ResourceLocation baseLoc = recipeLoc = new ResourceLocation("biomesoplenty", output.func_77973_b().getRegistryName().func_110623_a());
        for (int index = 0; CraftingManager.field_193380_a.func_148741_d((Object)recipeLoc); recipeLoc = new ResourceLocation("biomesoplenty", baseLoc.func_110623_a() + "_" + index)) {
            ++index;
        }
        return recipeLoc;
    }
    
    private static String createJsonRecipe(final IRecipe recipe) {
        final JsonObject root = new JsonObject();
        if (!recipe.func_193358_e().isEmpty()) {
            root.add("group", (JsonElement)new JsonPrimitive(recipe.func_193358_e()));
        }
        if (recipe instanceof ShapedRecipes) {
            final ShapedRecipes shapedRecipe = (ShapedRecipes)recipe;
            final BiMap<String, Ingredient> keyMap = createShapedRecipeKey((NonNullList<Ingredient>)recipe.func_192400_c());
            final String[] pattern = createShapedPattern(shapedRecipe, keyMap);
            String type = "minecraft:crafting_shaped";
            final JsonArray patternJsonArray = new JsonArray();
            for (final String row : pattern) {
                patternJsonArray.add(row);
            }
            final JsonObject keyObj = new JsonObject();
            for (final String key : keyMap.keySet()) {
                final Ingredient ingredient = (Ingredient)keyMap.get((Object)key);
                if (ingredient instanceof OreIngredient) {
                    type = "forge:ore_shaped";
                }
                keyObj.add(key, (JsonElement)createJsonIngredient(ingredient));
            }
            root.add("type", (JsonElement)new JsonPrimitive(type));
            root.add("pattern", (JsonElement)patternJsonArray);
            root.add("key", (JsonElement)keyObj);
        }
        else if (recipe instanceof ShapelessRecipes) {
            String type2 = "minecraft:crafting_shapeless";
            final JsonArray ingredientsArray = new JsonArray();
            for (final Ingredient ingredient2 : recipe.func_192400_c()) {
                if (ingredient2.func_193365_a().length > 1 && !(ingredient2 instanceof OreIngredient)) {
                    throw new IllegalArgumentException("Cannot create key for ingredient matching multiple stacks!");
                }
                if (ingredient2.func_193365_a().length == 0) {
                    continue;
                }
                if (ingredient2 instanceof OreIngredient) {
                    type2 = "forge:ore_shapeless";
                }
                ingredientsArray.add((JsonElement)createJsonIngredient(ingredient2));
            }
            root.add("type", (JsonElement)new JsonPrimitive(type2));
            root.add("ingredients", (JsonElement)ingredientsArray);
        }
        root.add("result", (JsonElement)createJsonItemStack(recipe.func_77571_b()));
        return CraftingUtil.SERIALIZER.toJson((JsonElement)root);
    }
    
    private static JsonObject createJsonIngredient(final Ingredient ingredient) {
        JsonObject ret;
        if (ingredient instanceof OreIngredient) {
            ret = new JsonObject();
            ret.add("type", (JsonElement)new JsonPrimitive("forge:ore_dict"));
            ret.add("ore", (JsonElement)new JsonPrimitive((String)CraftingUtil.ingredientOreMap.get(ingredient)));
        }
        else {
            ret = createJsonItemStack(ingredient.func_193365_a()[0]);
        }
        return ret;
    }
    
    private static JsonObject createJsonItemStack(final ItemStack stack) {
        final JsonObject ret = new JsonObject();
        ret.add("item", (JsonElement)new JsonPrimitive(stack.func_77973_b().getRegistryName().toString()));
        if (stack.func_190916_E() != 1) {
            ret.add("count", (JsonElement)new JsonPrimitive((Number)stack.func_190916_E()));
        }
        if (stack.func_77960_j() != 0 || stack.func_77981_g()) {
            ret.add("data", (JsonElement)new JsonPrimitive((Number)stack.func_77960_j()));
        }
        return ret;
    }
    
    private static String[] createShapedPattern(final ShapedRecipes recipe, final BiMap<String, Ingredient> keyMap) {
        final String[] pattern = new String[recipe.field_77577_c];
        for (int i = 0; i < pattern.length; ++i) {
            pattern[i] = "";
        }
        if (keyMap.isEmpty()) {
            return pattern;
        }
        for (int i = 0; i < recipe.func_192400_c().size(); ++i) {
            final Ingredient ingredient = (Ingredient)recipe.func_192400_c().get(i);
            String key = " ";
            if (ingredient.func_193365_a().length > 1 && !(ingredient instanceof OreIngredient)) {
                throw new IllegalArgumentException("Cannot generate json for a recipe matching multiple stacks!");
            }
            if (ingredient.func_193365_a().length != 0) {
                key = (String)keyMap.inverse().get((Object)ingredient);
            }
            final int row = i / recipe.field_77576_b;
            final StringBuilder sb = new StringBuilder();
            final String[] array = pattern;
            final int n = row;
            array[n] = sb.append(array[n]).append(key).toString();
        }
        return pattern;
    }
    
    private static BiMap<String, Ingredient> createShapedRecipeKey(final NonNullList<Ingredient> ingredients) {
        final Set<Ingredient> ingredientsSet = Sets.newHashSet((Iterable)ingredients);
        final BiMap<String, Ingredient> key = (BiMap<String, Ingredient>)HashBiMap.create();
        int fallbackCount = 0;
        for (final Ingredient ingredient : ingredientsSet) {
            if (ingredient.func_193365_a().length > 1 && !(ingredient instanceof OreIngredient)) {
                throw new IllegalArgumentException("Cannot create key for ingredient matching multiple stacks!");
            }
            if (ingredient.func_193365_a().length == 0) {
                continue;
            }
            if (fallbackCount == 0) {
                key.put((Object)getFallbackRecipeKey(fallbackCount), (Object)ingredient);
                ++fallbackCount;
            }
            else {
                final String letterKey = ingredient.func_193365_a()[0].func_77973_b().getRegistryName().func_110623_a().substring(0, 1).toUpperCase();
                if (!key.containsKey((Object)letterKey)) {
                    key.put((Object)letterKey, (Object)ingredient);
                }
                else {
                    final String fallbackKey = getFallbackRecipeKey(fallbackCount);
                    if (key.containsKey((Object)fallbackKey)) {
                        throw new RuntimeException("Fallback key " + fallbackKey + " is already present!");
                    }
                    key.put((Object)fallbackKey, (Object)ingredient);
                    ++fallbackCount;
                }
            }
        }
        return key;
    }
    
    private static String getFallbackRecipeKey(final int index) {
        switch (index) {
            case 1: {
                return "*";
            }
            case 2: {
                return "@";
            }
            case 3: {
                return "%";
            }
            case 4: {
                return "+";
            }
            case 5: {
                return "-";
            }
            case 6: {
                return "~";
            }
            case 7: {
                return "=";
            }
            case 8: {
                return "?";
            }
            default: {
                return "#";
            }
        }
    }
    
    static {
        SERIALIZER = new GsonBuilder().setPrettyPrinting().create();
        RECIPES_DIR = new File(BiomesOPlenty.configDirectory, "recipes");
        CraftingUtil.doRegistration = false;
        CraftingUtil.generateJson = false;
        CraftingUtil.ingredientOreMap = Maps.newHashMap();
        try {
            FileUtils.deleteDirectory(CraftingUtil.RECIPES_DIR);
            CraftingUtil.RECIPES_DIR.mkdir();
        }
        catch (final Exception e) {
            BiomesOPlenty.logger.error("Could not delete default biome config directory!");
        }
    }
}
