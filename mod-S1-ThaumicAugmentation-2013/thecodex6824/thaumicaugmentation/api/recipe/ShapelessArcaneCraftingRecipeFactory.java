// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.recipe;

import net.minecraft.item.ItemStack;
import java.util.Iterator;
import thaumcraft.api.crafting.ShapelessArcaneRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import com.google.gson.JsonParseException;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.util.NonNullList;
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

public class ShapelessArcaneCraftingRecipeFactory implements IRecipeFactory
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
        final NonNullList<Ingredient> ings = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (final JsonElement ele : JsonUtils.func_151214_t(json, "ingredients")) {
            ings.add((Object)CraftingHelper.getIngredient(ele, context));
        }
        if (ings.isEmpty()) {
            throw new JsonParseException("No ingredients for shapeless recipe");
        }
        if (ings.size() > 9) {
            throw new JsonParseException("Too many ingredients for shapeless recipe");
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
        return (IRecipe)new ShapelessArcaneRecipe(new ResourceLocation(group), research, vis, aspects, output, ings.toArray((Object[])new Ingredient[0]));
    }
}
