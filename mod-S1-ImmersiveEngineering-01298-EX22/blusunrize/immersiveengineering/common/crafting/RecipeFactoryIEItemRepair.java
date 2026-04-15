// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class RecipeFactoryIEItemRepair implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final Ingredient ingred = CraftingHelper.getIngredient(json.get("tool"), context);
        return (IRecipe)new RecipeIEItemRepair(ingred);
    }
}
