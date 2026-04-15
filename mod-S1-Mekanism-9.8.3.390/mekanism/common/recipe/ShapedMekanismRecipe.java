// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe;

import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.common.crafting.IRecipeFactory;
import mekanism.common.util.RecipeUtils;
import net.minecraft.inventory.InventoryCrafting;
import java.util.Set;
import com.google.gson.JsonArray;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import net.minecraft.util.NonNullList;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonElement;
import java.util.Map;
import net.minecraft.item.crafting.Ingredient;
import java.util.HashMap;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraft.nbt.NBTTagList;
import mekanism.common.Mekanism;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.crafting.CraftingHelper;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class ShapedMekanismRecipe extends ShapedOreRecipe
{
    public ShapedMekanismRecipe(final ResourceLocation group, final Block result, final Object... recipe) {
        this(group, new ItemStack(result), recipe);
    }
    
    public ShapedMekanismRecipe(final ResourceLocation group, final Item result, final Object... recipe) {
        this(group, new ItemStack(result), recipe);
    }
    
    public ShapedMekanismRecipe(final ResourceLocation group, @Nonnull final ItemStack result, final Object... recipe) {
        this(group, result, CraftingHelper.parseShaped(recipe));
    }
    
    public ShapedMekanismRecipe(final ResourceLocation group, @Nonnull final ItemStack result, final CraftingHelper.ShapedPrimer primer) {
        super(group, result, primer);
    }
    
    public static ShapedMekanismRecipe create(final NBTTagCompound nbtTags) {
        if (!nbtTags.func_74764_b("result") || !nbtTags.func_74764_b("input")) {
            Mekanism.logger.error("[Mekanism] Shaped recipe parse error: missing input or result compound tag.");
            return null;
        }
        final ItemStack result = new ItemStack(nbtTags.func_74775_l("result"));
        final NBTTagList list = nbtTags.func_150295_c("input", 10);
        if (result.func_190926_b() || list.func_74745_c() == 0) {
            Mekanism.logger.error("[Mekanism] Shaped recipe parse error: invalid result stack or input data list.");
            return null;
        }
        final Object[] ret = new Object[list.func_74745_c()];
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compound = list.func_150305_b(i);
            if (compound.func_74764_b("oredict")) {
                ret[i] = compound.func_74779_i("oredict");
            }
            else if (compound.func_74764_b("pattern")) {
                ret[i] = compound.func_74779_i("pattern");
            }
            else if (compound.func_74764_b("character")) {
                final String s = compound.func_74779_i("character");
                if (s.length() > 1) {
                    Mekanism.logger.error("[Mekanism] Shaped recipe parse error: invalid pattern character data.");
                    return null;
                }
                ret[i] = compound.func_74779_i("character").toCharArray()[0];
            }
            else {
                if (!compound.func_74764_b("itemstack")) {
                    Mekanism.logger.error("[Mekanism] Shaped recipe parse error: invalid input tag data key.");
                    return null;
                }
                ret[i] = new ItemStack(compound.func_74775_l("itemstack"));
            }
        }
        return new ShapedMekanismRecipe(null, result, ret);
    }
    
    public static ShapedOreRecipe factory(final JsonContext context, final JsonObject json) {
        final String group = JsonUtils.func_151219_a(json, "group", "");
        final Map<Character, Ingredient> ingMap = new HashMap<Character, Ingredient>();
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
        final Set<Character> keys = new HashSet<Character>(ingMap.keySet());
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
        return new ShapedMekanismRecipe(group.isEmpty() ? null : new ResourceLocation(group), result, primer);
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
        return RecipeUtils.getCraftingResult(inv, this.output.func_77946_l());
    }
    
    public static class RecipeFactory implements IRecipeFactory
    {
        public IRecipe parse(final JsonContext context, final JsonObject json) {
            return (IRecipe)ShapedMekanismRecipe.factory(context, json);
        }
    }
}
