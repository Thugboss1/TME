// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.crafting;

import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fluids.Fluid;
import com.google.gson.JsonSyntaxException;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.common.crafting.JsonContext;
import kotlin.Metadata;
import net.minecraftforge.common.crafting.IIngredientFactory;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t" }, d2 = { "Lnet/ndrei/teslacorelib/crafting/FluidIngredientFactory;", "Lnet/minecraftforge/common/crafting/IIngredientFactory;", "()V", "parse", "Lnet/minecraft/item/crafting/Ingredient;", "context", "Lnet/minecraftforge/common/crafting/JsonContext;", "json", "Lcom/google/gson/JsonObject;", "tesla-core-lib" })
public final class FluidIngredientFactory implements IIngredientFactory
{
    @NotNull
    public Ingredient parse(@Nullable final JsonContext context, @Nullable final JsonObject json) {
        final String fluidName = JsonUtils.func_151200_h(json, "fluid");
        final Fluid fluid = FluidRegistry.getFluid(fluidName);
        if (fluid != null) {
            return new FluidIngredient(fluid);
        }
        throw (Throwable)new JsonSyntaxException("Fluid '" + fluidName + "' not found.");
    }
}
