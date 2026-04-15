// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.factories.recipes;

import com.google.gson.JsonParseException;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import java.util.Set;
import com.google.gson.JsonArray;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.Sets;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonElement;
import java.util.Map;
import com.google.common.collect.Maps;
import net.minecraftforge.oredict.ShapedOreRecipe;
import appeng.core.AELog;
import net.minecraft.item.Item;
import appeng.api.recipes.ResolverResult;
import appeng.api.AEApi;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.item.ItemStack;
import com.google.gson.JsonSyntaxException;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class PartRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final String type = JsonUtils.func_151200_h(json, "type");
        if (type.contains("shaped")) {
            return (IRecipe)shapedFactory(context, json);
        }
        if (type.contains("shapeless")) {
            return (IRecipe)shapelessFactory(context, json);
        }
        throw new JsonSyntaxException("Applied Energistics 2 was given a custom recipe that it does not know how to handle!\nType should either be 'appliedenergistics2:shapeless' or 'appliedenergistics2:shaped', got '" + type + "'!");
    }
    
    public static ItemStack getResult(final JsonObject json, final JsonContext context) {
        return getResult(json, context, "result");
    }
    
    public static ItemStack getResult(final JsonObject json, final JsonContext context, final String name) {
        final JsonObject resultObject = JsonUtils.func_152754_s(json, name);
        if (resultObject.has("part")) {
            return getPart(resultObject);
        }
        if (resultObject.has("item")) {
            return CraftingHelper.getItemStack(resultObject, context);
        }
        throw new JsonSyntaxException("Result has no 'part' or 'item' property.");
    }
    
    private static ItemStack getPart(final JsonObject resultObject) {
        final String ingredient = JsonUtils.func_151200_h(resultObject, "part");
        final Object result = AEApi.instance().registries().recipes().resolveItem("appliedenergistics2", ingredient);
        if (!(result instanceof ResolverResult)) {
            throw new JsonSyntaxException("Couldn't find the resulting item in AE. This means AE was provided a recipe that it shouldn't be handling.\nWas looking for : '" + ingredient + "'.");
        }
        final ResolverResult resolverResult = (ResolverResult)result;
        final Item item = Item.func_111206_d("appliedenergistics2:" + resolverResult.itemName);
        if (item == null) {
            AELog.warn("item was null for " + resolverResult.itemName + " ( " + ingredient + " )!", new Object[0]);
            throw new JsonSyntaxException("Got a null item for " + resolverResult.itemName + " ( " + ingredient + " ). This should never happen!");
        }
        return new ItemStack(item, JsonUtils.func_151208_a(resultObject, "count", 1), resolverResult.damageValue, resolverResult.compound);
    }
    
    private static ShapedOreRecipe shapedFactory(final JsonContext context, final JsonObject json) {
        final String group = JsonUtils.func_151219_a(json, "group", "");
        final Map<Character, Ingredient> ingMap = Maps.newHashMap();
        for (final Map.Entry<String, JsonElement> entry : JsonUtils.func_152754_s(json, "key").entrySet()) {
            if (entry.getKey().length() != 1) {
                throw new JsonSyntaxException("Invalid key entry: '" + entry.getKey() + "' is an invalid symbol (must be 1 character only).");
            }
            if (" ".equals(entry.getKey())) {
                throw new JsonSyntaxException("Invalid key entry: ' ' is a reserved symbol.");
            }
            ingMap.put(entry.getKey().toCharArray()[0], CraftingHelper.getIngredient((JsonElement)entry.getValue(), context));
        }
        ingMap.put(' ', Ingredient.field_193370_a);
        final JsonArray patternJ = JsonUtils.func_151214_t(json, "pattern");
        if (patternJ.size() == 0) {
            throw new JsonSyntaxException("Invalid pattern: empty pattern not allowed");
        }
        final String[] pattern = new String[patternJ.size()];
        for (int x = 0; x < pattern.length; ++x) {
            final String line = JsonUtils.func_151206_a(patternJ.get(x), "pattern[" + x + "]");
            if (x > 0 && pattern[0].length() != line.length()) {
                throw new JsonSyntaxException("Invalid pattern: each row must  be the same width");
            }
            pattern[x] = line;
        }
        final CraftingHelper.ShapedPrimer primer = new CraftingHelper.ShapedPrimer();
        primer.width = pattern[0].length();
        primer.height = pattern.length;
        primer.mirrored = JsonUtils.func_151209_a(json, "mirrored", true);
        primer.input = NonNullList.func_191197_a(primer.width * primer.height, (Object)Ingredient.field_193370_a);
        final Set<Character> keys = Sets.newHashSet((Iterable)ingMap.keySet());
        keys.remove(' ');
        int x2 = 0;
        for (final String line2 : pattern) {
            for (final char chr : line2.toCharArray()) {
                final Ingredient ing = ingMap.get(chr);
                if (ing == null) {
                    throw new JsonSyntaxException("Pattern references symbol '" + chr + "' but it's not defined in the key");
                }
                primer.input.set(x2++, (Object)ing);
                keys.remove(chr);
            }
        }
        if (!keys.isEmpty()) {
            throw new JsonSyntaxException("Key defines symbols that aren't used in pattern: " + keys);
        }
        return new ShapedOreRecipe(group.isEmpty() ? null : new ResourceLocation(group), getResult(json, context), primer);
    }
    
    private static ShapelessOreRecipe shapelessFactory(final JsonContext context, final JsonObject json) {
        final String group = JsonUtils.func_151219_a(json, "group", "");
        final NonNullList<Ingredient> ings = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (final JsonElement ele : JsonUtils.func_151214_t(json, "ingredients")) {
            ings.add((Object)CraftingHelper.getIngredient(ele, context));
        }
        if (ings.isEmpty()) {
            throw new JsonParseException("No ingredients for shapeless recipe");
        }
        return new ShapelessOreRecipe(group.isEmpty() ? null : new ResourceLocation(group), (NonNullList)ings, getResult(json, context));
    }
}
