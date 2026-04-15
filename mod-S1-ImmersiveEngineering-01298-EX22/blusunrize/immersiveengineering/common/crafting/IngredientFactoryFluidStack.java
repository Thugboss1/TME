// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import javax.annotation.Nonnull;
import net.minecraftforge.fluids.Fluid;
import com.google.gson.JsonSyntaxException;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;

public class IngredientFactoryFluidStack implements IIngredientFactory
{
    @Nonnull
    public Ingredient parse(final JsonContext context, final JsonObject json) {
        final String name = JsonUtils.func_151200_h(json, "fluid");
        final int amount = JsonUtils.func_151208_a(json, "amount", 1000);
        final Fluid fluid = FluidRegistry.getFluid(name);
        if (fluid == null) {
            throw new JsonSyntaxException("Fluid with name " + name + " could not be found");
        }
        return new IngredientFluidStack(fluid, amount);
    }
}
