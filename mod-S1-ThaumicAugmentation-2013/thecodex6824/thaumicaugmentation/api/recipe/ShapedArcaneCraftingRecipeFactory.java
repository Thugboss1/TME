// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.recipe;

import net.minecraft.item.ItemStack;
import java.util.Set;
import com.google.gson.JsonArray;
import java.util.Iterator;
import thaumcraft.api.crafting.ShapedArcaneRecipe;
import net.minecraft.util.ResourceLocation;
import com.google.gson.JsonParseException;
import com.google.common.collect.Sets;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.CraftingHelper;
import it.unimi.dsi.fastutil.chars.Char2ObjectOpenHashMap;
import com.google.gson.JsonSyntaxException;
import thaumcraft.api.aspects.Aspect;
import com.google.gson.JsonElement;
import java.util.Map;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class ShapedArcaneCraftingRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final String group = JsonUtils.func_151219_a(json, "group", "");
        final String research = JsonUtils.func_151200_h(json, "research");
        final int vis = JsonUtils.func_151203_m(json, "vis");
        final AspectList aspects = new AspectList();
        final JsonObject aspectJson = JsonUtils.func_151218_a(json, "aspects", new JsonObject());
        for (final Map.Entry<String, JsonElement> entry : aspectJson.entrySet()) {
            final Aspect aspect = Aspect.getAspect((String)entry.getKey());
            if (aspect == null) {
                throw new JsonSyntaxException("Invalid aspect: '" + entry.getKey() + "' is not a valid aspect name");
            }
            if (entry.getValue().isJsonNull()) {
                throw new JsonSyntaxException("Missing aspect count for aspect + '" + entry.getKey() + "'");
            }
            aspects.add(aspect, entry.getValue().getAsInt());
        }
        final Char2ObjectOpenHashMap<Ingredient> ing = (Char2ObjectOpenHashMap<Ingredient>)new Char2ObjectOpenHashMap();
        for (final Map.Entry<String, JsonElement> entry2 : JsonUtils.func_152754_s(json, "key").entrySet()) {
            if (entry2.getKey().length() != 1) {
                throw new JsonSyntaxException("Invalid key entry: '" + entry2.getKey() + "' is an invalid symbol (must be 1 character only).");
            }
            if (" ".equals(entry2.getKey())) {
                throw new JsonSyntaxException("Invalid key entry: ' ' is a reserved symbol.");
            }
            ing.put(entry2.getKey().toCharArray()[0], (Object)CraftingHelper.getIngredient((JsonElement)entry2.getValue(), context));
        }
        ing.put(' ', (Object)Ingredient.field_193370_a);
        final JsonArray patternJ = JsonUtils.func_151214_t(json, "pattern");
        if (patternJ.size() == 0) {
            throw new JsonSyntaxException("Invalid pattern: empty pattern not allowed");
        }
        if (patternJ.size() > 3) {
            throw new JsonSyntaxException("Invalid pattern: too many rows, 3 is maximum");
        }
        final String[] pattern = new String[patternJ.size()];
        for (int x = 0; x < pattern.length; ++x) {
            final String line = JsonUtils.func_151206_a(patternJ.get(x), "pattern[" + x + "]");
            if (line.length() > 3) {
                throw new JsonSyntaxException("Invalid pattern: too many columns, 3 is maximum");
            }
            if (x > 0 && pattern[0].length() != line.length()) {
                throw new JsonSyntaxException("Invalid pattern: each row must be the same width");
            }
            pattern[x] = line;
        }
        final NonNullList<Ingredient> input = (NonNullList<Ingredient>)NonNullList.func_191197_a(pattern[0].length() * pattern.length, (Object)Ingredient.field_193370_a);
        final Set<Character> keys = Sets.newHashSet((Iterable)ing.keySet());
        keys.remove(' ');
        int x2 = 0;
        for (final String line2 : pattern) {
            for (final char chr : line2.toCharArray()) {
                final Ingredient i = (Ingredient)ing.get(chr);
                if (i == null) {
                    throw new JsonSyntaxException("Pattern references symbol '" + chr + "' but it's not defined in the key");
                }
                input.set(x2++, (Object)i);
                keys.remove(chr);
            }
        }
        if (!keys.isEmpty()) {
            throw new JsonSyntaxException("Key defines symbols that aren't used in pattern: " + keys);
        }
        ItemStack output = null;
        try {
            output = CraftingHelper.getItemStack(JsonUtils.func_152754_s(json, "result"), context);
        }
        catch (final JsonParseException ex) {
            try {
                output = CraftingHelper.getIngredient((JsonElement)JsonUtils.func_152754_s(json, "result"), context).func_193365_a()[0];
            }
            catch (final JsonParseException oof) {
                throw new JsonParseException("Failed to parse recipe output as itemstack or ingredient");
            }
        }
        final CraftingHelper.ShapedPrimer primer = new CraftingHelper.ShapedPrimer();
        primer.width = pattern[0].length();
        primer.height = pattern.length;
        primer.input = input;
        return (IRecipe)new ShapedArcaneRecipe(new ResourceLocation(group), research, vis, aspects, output, primer);
    }
}
