// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.inventory.implementations;

import net.modcrafters.mclib.ingredients.IFluidIngredient;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.modcrafters.mclib.inventory.IFluidInventory;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\"\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016" }, d2 = { "Lnet/modcrafters/mclib/inventory/implementations/FluidInventory;", "Lnet/modcrafters/mclib/inventory/IFluidInventory;", "key", "", "handler", "Lnet/minecraftforge/fluids/capability/IFluidHandler;", "(Ljava/lang/String;Lnet/minecraftforge/fluids/capability/IFluidHandler;)V", "getKey", "()Ljava/lang/String;", "slots", "", "getSlots", "()I", "extractFluid", "Lnet/minecraftforge/fluids/FluidStack;", "ingredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "fromSlot", "simulate", "", "getSlotContent", "slot", "tesla-core-lib" })
public final class FluidInventory implements IFluidInventory
{
    @NotNull
    private final String key;
    private final IFluidHandler handler;
    
    @Override
    public int getSlots() {
        return this.handler.getTankProperties().length;
    }
    
    @Nullable
    @Override
    public FluidStack getSlotContent(final int slot) {
        final IFluidTankProperties fluidTankProperties = this.handler.getTankProperties()[slot];
        Intrinsics.checkExpressionValueIsNotNull((Object)fluidTankProperties, "this.handler.tankProperties[slot]");
        return fluidTankProperties.getContents();
    }
    
    @Nullable
    @Override
    public FluidStack extractFluid(@NotNull final IMachineIngredient ingredient, final int fromSlot, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return (ingredient instanceof IFluidIngredient) ? this.handler.drain(((IFluidIngredient)ingredient).getFluidStack(), !simulate) : null;
    }
    
    @NotNull
    @Override
    public String getKey() {
        return this.key;
    }
    
    public FluidInventory(@NotNull final String key, @NotNull final IFluidHandler handler) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        Intrinsics.checkParameterIsNotNull((Object)handler, "handler");
        this.key = key;
        this.handler = handler;
    }
    
    @Override
    public int extract(@NotNull final IMachineIngredient ingredient, final int fromSlot, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.extract(this, ingredient, fromSlot, simulate);
    }
    
    @NotNull
    @Override
    public IMachineIngredient getIngredient(final int slot) {
        return DefaultImpls.getIngredient(this, slot);
    }
}
