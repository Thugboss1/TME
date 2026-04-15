// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.handlers;

import appeng.api.features.IGrinderRecipeBuilder;
import appeng.api.features.IGrinderRegistry;
import net.minecraft.item.ItemStack;
import appeng.api.AEApi;
import net.minecraftforge.common.crafting.CraftingHelper;
import appeng.recipes.factories.recipes.PartRecipeFactory;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.common.crafting.JsonContext;
import com.google.gson.JsonObject;
import appeng.recipes.IAERecipeFactory;

public class GrinderHandler implements IAERecipeFactory
{
    @Override
    public void register(final JsonObject json, final JsonContext ctx) {
        final JsonObject result = JsonUtils.func_152754_s(json, "result");
        final ItemStack primary = PartRecipeFactory.getResult(result, ctx, "primary");
        final ItemStack[] input = CraftingHelper.getIngredient(json.get("input"), ctx).func_193365_a();
        int turns = 5;
        if (json.has("turns")) {
            turns = JsonUtils.func_151203_m(json, "turns");
        }
        final IGrinderRegistry reg = AEApi.instance().registries().grinder();
        for (int i = 0; i < input.length; ++i) {
            final IGrinderRecipeBuilder builder = reg.builder();
            builder.withOutput(primary);
            builder.withInput(input[i]);
            builder.withTurns(turns);
            reg.addRecipe(builder.build());
        }
    }
}
