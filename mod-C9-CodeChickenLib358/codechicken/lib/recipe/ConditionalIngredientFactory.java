// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.recipe;

import javax.annotation.Nonnull;
import com.google.gson.JsonElement;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;

public class ConditionalIngredientFactory implements IIngredientFactory
{
    @Nonnull
    public Ingredient parse(final JsonContext context, final JsonObject json) {
        if (CraftingHelper.processConditions(JsonUtils.func_151214_t(json, "conditions"), context)) {
            return CraftingHelper.getIngredient((JsonElement)JsonUtils.func_152754_s(json, "pass"), context);
        }
        if (json.has("fail")) {
            return CraftingHelper.getIngredient((JsonElement)JsonUtils.func_152754_s(json, "fail"), context);
        }
        return Ingredient.field_193370_a;
    }
}
