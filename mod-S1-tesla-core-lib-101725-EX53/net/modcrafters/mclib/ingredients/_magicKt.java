// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients;

import net.modcrafters.mclib.ingredients.implementations.EnergyWrapperIngredient;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;
import org.jetbrains.annotations.Nullable;
import net.modcrafters.mclib.ingredients.implementations.ItemWrapperIngredient;
import net.minecraft.item.ItemStack;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.ingredients.implementations.FluidWrapperIngredient;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fluids.FluidStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0005*\u00020\u0006¨\u0006\u0007" }, d2 = { "asIngredient", "Lnet/modcrafters/mclib/ingredients/implementations/ItemWrapperIngredient;", "Lnet/minecraft/item/ItemStack;", "Lnet/modcrafters/mclib/ingredients/implementations/FluidWrapperIngredient;", "Lnet/minecraftforge/fluids/FluidStack;", "Lnet/modcrafters/mclib/ingredients/implementations/EnergyWrapperIngredient;", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "tesla-core-lib" })
public final class _magicKt
{
    @NotNull
    public static final FluidWrapperIngredient asIngredient(@NotNull final FluidStack $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new FluidWrapperIngredient($receiver);
    }
    
    @Nullable
    public static final ItemWrapperIngredient asIngredient(@NotNull final ItemStack $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return $receiver.func_190926_b() ? null : new ItemWrapperIngredient($receiver);
    }
    
    @NotNull
    public static final EnergyWrapperIngredient asIngredient(@NotNull final IGenericEnergyStorage $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new EnergyWrapperIngredient($receiver);
    }
}
