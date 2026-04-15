// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core.recipe;

import javax.annotation.Nonnull;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import WayofTime.bloodmagic.orb.BloodOrb;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;

public class IngredientBloodOrbFactory implements IIngredientFactory
{
    @Nonnull
    public Ingredient parse(final JsonContext context, final JsonObject json) {
        final ResourceLocation orb = new ResourceLocation(JsonUtils.func_151200_h(json, "orb"));
        return new IngredientBloodOrb((BloodOrb)RegistrarBloodMagic.BLOOD_ORBS.getValue(orb));
    }
}
