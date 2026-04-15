// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.handlers;

import appeng.api.features.IInscriberRecipeBuilder;
import appeng.api.features.IInscriberRegistry;
import java.util.List;
import java.util.Collection;
import appeng.api.features.InscriberProcessType;
import appeng.api.AEApi;
import com.google.gson.JsonElement;
import net.minecraft.item.ItemStack;
import java.util.Arrays;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.util.JsonUtils;
import appeng.recipes.factories.recipes.PartRecipeFactory;
import net.minecraftforge.common.crafting.JsonContext;
import com.google.gson.JsonObject;
import appeng.recipes.IAERecipeFactory;

public class InscriberHandler implements IAERecipeFactory
{
    @Override
    public void register(final JsonObject json, final JsonContext ctx) {
        final ItemStack result = PartRecipeFactory.getResult(json, ctx);
        final String mode = JsonUtils.func_151200_h(json, "mode");
        final JsonObject ingredients = JsonUtils.func_152754_s(json, "ingredients");
        final List<ItemStack> middle = Arrays.asList(CraftingHelper.getIngredient(ingredients.get("middle"), ctx).func_193365_a());
        ItemStack[] top = { null };
        if (ingredients.has("top")) {
            top = CraftingHelper.getIngredient((JsonElement)JsonUtils.func_152754_s(ingredients, "top"), ctx).func_193365_a();
        }
        ItemStack[] bottom = { null };
        if (ingredients.has("bottom")) {
            bottom = CraftingHelper.getIngredient((JsonElement)JsonUtils.func_152754_s(ingredients, "bottom"), ctx).func_193365_a();
        }
        final IInscriberRegistry reg = AEApi.instance().registries().inscriber();
        for (int i = 0; i < top.length; ++i) {
            for (int j = 0; j < bottom.length; ++j) {
                final IInscriberRecipeBuilder builder = reg.builder();
                builder.withOutput(result);
                builder.withProcessType("press".equals(mode) ? InscriberProcessType.PRESS : InscriberProcessType.INSCRIBE);
                builder.withInputs(middle);
                if (top[i] != null) {
                    builder.withTopOptional(top[i]);
                }
                if (bottom[j] != null) {
                    builder.withBottomOptional(bottom[j]);
                }
                reg.addRecipe(builder.build());
            }
        }
    }
}
