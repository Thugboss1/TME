// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import com.google.gson.JsonParseException;
import net.minecraftforge.common.crafting.CraftingHelper;
import com.google.gson.JsonElement;
import net.minecraft.util.NonNullList;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class RecipeFactoryShapelessIngredient implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final String group = JsonUtils.func_151219_a(json, "group", "");
        final NonNullList<Ingredient> ings = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (final JsonElement ele : JsonUtils.func_151214_t(json, "ingredients")) {
            ings.add((Object)CraftingHelper.getIngredient(ele, context));
        }
        if (ings.isEmpty()) {
            throw new JsonParseException("No ingredients for shapeless recipe");
        }
        final ItemStack result = CraftingHelper.getItemStack(JsonUtils.func_152754_s(json, "result"), context);
        final RecipeShapelessIngredient recipe = new RecipeShapelessIngredient(group.isEmpty() ? null : new ResourceLocation(group), result, ings);
        if (JsonUtils.func_151204_g(json, "damage_tool")) {
            recipe.setToolDamageRecipe(JsonUtils.func_151203_m(json, "damage_tool"));
        }
        if (JsonUtils.func_151204_g(json, "copy_nbt")) {
            recipe.setNBTCopyTargetRecipe(JsonUtils.func_151203_m(json, "copy_nbt"));
        }
        return (IRecipe)recipe;
    }
}
