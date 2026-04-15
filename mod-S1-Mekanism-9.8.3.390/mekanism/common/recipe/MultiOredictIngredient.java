// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe;

import com.google.gson.JsonElement;
import javax.annotation.Nonnull;
import com.google.gson.JsonArray;
import com.google.gson.JsonSyntaxException;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;
import java.util.List;
import net.minecraftforge.oredict.OreIngredient;
import java.util.ArrayList;
import net.minecraft.item.crafting.Ingredient;
import java.util.Collection;
import net.minecraftforge.common.crafting.CompoundIngredient;

public class MultiOredictIngredient extends CompoundIngredient
{
    MultiOredictIngredient(final String... ores) {
        super((Collection)getOreIngredients(ores));
    }
    
    private static Collection<Ingredient> getOreIngredients(final String... ores) {
        if (ores == null || ores.length < 2) {
            throw new IllegalArgumentException("ores must contain at least 2 values");
        }
        final List<Ingredient> children = new ArrayList<Ingredient>(ores.length);
        for (final String ore : ores) {
            children.add((Ingredient)new OreIngredient(ore));
        }
        return children;
    }
    
    public static class Factory implements IIngredientFactory
    {
        @Nonnull
        public Ingredient parse(final JsonContext context, final JsonObject json) {
            final JsonArray oreJsonArray = JsonUtils.func_151214_t(json, "ores");
            if (oreJsonArray.size() < 2) {
                throw new JsonSyntaxException("ores must contain at least 2 values");
            }
            final ArrayList<String> ores = new ArrayList<String>(oreJsonArray.size());
            oreJsonArray.forEach(el -> ores.add(el.getAsString()));
            return (Ingredient)new MultiOredictIngredient((String[])ores.toArray(new String[0]));
        }
    }
}
