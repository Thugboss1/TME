// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.factories.ingredients;

import javax.annotation.Nonnull;
import appeng.core.AELog;
import net.minecraft.item.Item;
import appeng.api.recipes.ResolverResult;
import net.minecraft.item.ItemStack;
import appeng.api.recipes.ResolverResultSet;
import appeng.core.Api;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;

public class PartIngredientFactory implements IIngredientFactory
{
    @Nonnull
    public Ingredient parse(final JsonContext context, final JsonObject json) {
        final String partName = json.get("part").getAsString();
        final Object result = Api.INSTANCE.registries().recipes().resolveItem("appliedenergistics2", partName);
        if (result instanceof ResolverResultSet) {
            final ResolverResultSet resolverResultSet = (ResolverResultSet)result;
            return Ingredient.func_193369_a((ItemStack[])resolverResultSet.results.toArray(new ItemStack[resolverResultSet.results.size()]));
        }
        if (result instanceof ResolverResult) {
            final ResolverResult resolverResult = (ResolverResult)result;
            final Item item = Item.func_111206_d("appliedenergistics2:" + resolverResult.itemName);
            final ItemStack itemStack = new ItemStack(item, 1, resolverResult.damageValue, resolverResult.compound);
            return Ingredient.func_193369_a(new ItemStack[] { itemStack });
        }
        AELog.warn("Looking for ingredient with name '" + partName + "' ended up with a null item!", new Object[0]);
        return Ingredient.field_193370_a;
    }
}
