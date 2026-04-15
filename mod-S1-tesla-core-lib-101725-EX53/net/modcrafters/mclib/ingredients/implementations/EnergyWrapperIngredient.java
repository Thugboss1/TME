// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/EnergyWrapperIngredient;", "Lnet/modcrafters/mclib/ingredients/implementations/BaseEnergyIngredient;", "energy", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "(Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;)V", "amount", "", "getAmount", "()I", "tesla-core-lib" })
public final class EnergyWrapperIngredient extends BaseEnergyIngredient
{
    private final IGenericEnergyStorage energy;
    
    @Override
    public int getAmount() {
        return (int)this.energy.getStored();
    }
    
    public EnergyWrapperIngredient(@NotNull final IGenericEnergyStorage energy) {
        Intrinsics.checkParameterIsNotNull((Object)energy, "energy");
        this.energy = energy;
    }
}
