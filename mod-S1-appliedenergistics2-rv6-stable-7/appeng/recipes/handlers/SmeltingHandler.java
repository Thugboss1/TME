// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.handlers;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.common.crafting.CraftingHelper;
import appeng.recipes.factories.recipes.PartRecipeFactory;
import net.minecraftforge.common.crafting.JsonContext;
import com.google.gson.JsonObject;
import appeng.recipes.IAERecipeFactory;

public class SmeltingHandler implements IAERecipeFactory
{
    @Override
    public void register(final JsonObject json, final JsonContext ctx) {
        final ItemStack result = PartRecipeFactory.getResult(json, ctx);
        final ItemStack[] input = CraftingHelper.getIngredient(json.get("input"), ctx).func_193365_a();
        float xp = 0.0f;
        if (json.has("xp")) {
            xp = JsonUtils.func_151217_k(json, "xp");
        }
        for (int i = 0; i < input.length; ++i) {
            GameRegistry.addSmelting(input[i], result, xp);
        }
    }
}
