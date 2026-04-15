// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraft.item.ItemStack;
import java.util.Set;
import com.google.gson.JsonArray;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.Sets;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.CraftingHelper;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonElement;
import java.util.Map;
import com.google.common.collect.Maps;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class RecipeFactoryShapedIngredient implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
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
        final ItemStack result = CraftingHelper.getItemStack(JsonUtils.func_152754_s(json, "result"), context);
        final RecipeShapedIngredient recipe = this.constructRecipe(group.isEmpty() ? null : new ResourceLocation(group), result, primer);
        if (JsonUtils.func_151209_a(json, "quarter_turn", false)) {
            recipe.allowQuarterTurn();
        }
        if (JsonUtils.func_151209_a(json, "eighth_turn", false)) {
            recipe.allowEighthTurn();
        }
        if (JsonUtils.func_151204_g(json, "copy_nbt_multiply_decimals")) {
            recipe.setNBTCopyMultiplyDecimals(JsonUtils.func_151212_i(json, "copy_nbt_multiply_decimals"));
        }
        if (JsonUtils.func_151204_g(json, "copy_nbt")) {
            if (JsonUtils.func_151202_d(json, "copy_nbt")) {
                final JsonArray jArray = JsonUtils.func_151214_t(json, "copy_nbt");
                final int[] array = new int[jArray.size()];
                for (int i = 0; i < array.length; ++i) {
                    array[i] = jArray.get(i).getAsInt();
                }
                recipe.setNBTCopyTargetRecipe(array);
            }
            else {
                recipe.setNBTCopyTargetRecipe(JsonUtils.func_151203_m(json, "copy_nbt"));
            }
            if (JsonUtils.func_151204_g(json, "copy_nbt_predicate")) {
                recipe.setNBTCopyPredicate(JsonUtils.func_151200_h(json, "copy_nbt_predicate"));
            }
        }
        return (IRecipe)recipe;
    }
    
    protected RecipeShapedIngredient constructRecipe(final ResourceLocation group, final ItemStack result, final CraftingHelper.ShapedPrimer primer) {
        return new RecipeShapedIngredient(group, result, primer);
    }
}
