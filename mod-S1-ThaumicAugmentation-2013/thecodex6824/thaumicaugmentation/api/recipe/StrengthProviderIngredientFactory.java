// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.recipe;

import javax.annotation.Nonnull;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.CasterAugmentBuilder;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;

public class StrengthProviderIngredientFactory implements IIngredientFactory
{
    @Nonnull
    public Ingredient parse(final JsonContext context, final JsonObject json) {
        IngredientNBTCapabilities i = new IngredientNBTCapabilities(CasterAugmentBuilder.createStackForStrengthProvider(new ResourceLocation(JsonUtils.func_151200_h(json, "id"))));
        i = ((i != null) ? i : IngredientNBTCapabilities.EMPTY);
        return (Ingredient)i;
    }
}
