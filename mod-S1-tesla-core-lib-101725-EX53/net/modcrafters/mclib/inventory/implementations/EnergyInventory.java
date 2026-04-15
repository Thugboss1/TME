// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.inventory.implementations;

import net.modcrafters.mclib.ingredients.implementations.EnergyWrapperIngredient;
import net.modcrafters.mclib.ingredients.IEnergyIngredient;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.modcrafters.mclib.inventory.IEnergyInventory;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011" }, d2 = { "Lnet/modcrafters/mclib/inventory/implementations/EnergyInventory;", "Lnet/modcrafters/mclib/inventory/IEnergyInventory;", "key", "", "energy", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "(Ljava/lang/String;Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;)V", "getKey", "()Ljava/lang/String;", "extract", "", "ingredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "fromSlot", "simulate", "", "getStoredEnergy", "tesla-core-lib" })
public final class EnergyInventory implements IEnergyInventory
{
    @NotNull
    private final String key;
    private final IGenericEnergyStorage energy;
    
    @NotNull
    @Override
    public IGenericEnergyStorage getStoredEnergy() {
        return this.energy;
    }
    
    @Override
    public int extract(@NotNull final IMachineIngredient ingredient, final int fromSlot, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return (int)((ingredient instanceof IEnergyIngredient) ? this.energy.takePower(ingredient.getAmount(), simulate) : 0L);
    }
    
    @NotNull
    @Override
    public String getKey() {
        return this.key;
    }
    
    public EnergyInventory(@NotNull final String key, @NotNull final IGenericEnergyStorage energy) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        Intrinsics.checkParameterIsNotNull((Object)energy, "energy");
        this.key = key;
        this.energy = energy;
    }
    
    @Override
    public int getSlots() {
        return DefaultImpls.getSlots(this);
    }
    
    @NotNull
    @Override
    public EnergyWrapperIngredient getIngredient(final int slot) {
        return DefaultImpls.getIngredient(this, slot);
    }
}
