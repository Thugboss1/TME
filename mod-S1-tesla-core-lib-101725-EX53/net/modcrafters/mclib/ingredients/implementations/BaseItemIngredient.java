// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import net.modcrafters.mclib.inventory.IMachineInventory;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import net.modcrafters.mclib.ingredients.IFluidIngredient;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.ingredients.IngredientAmountMatch;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import kotlin.Metadata;
import net.modcrafters.mclib.ingredients.IItemIngredient;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0014J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0014¨\u0006\f" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/BaseItemIngredient;", "Lnet/modcrafters/mclib/ingredients/IItemIngredient;", "()V", "isMatch", "", "ingredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "amountMatch", "Lnet/modcrafters/mclib/ingredients/IngredientAmountMatch;", "isMatchFluid", "Lnet/modcrafters/mclib/ingredients/IFluidIngredient;", "isMatchItem", "tesla-core-lib" })
public abstract class BaseItemIngredient implements IItemIngredient
{
    @Override
    public boolean isMatch(@NotNull final IMachineIngredient ingredient, @NotNull final IngredientAmountMatch amountMatch) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
        return (ingredient instanceof IItemIngredient) ? this.isMatchItem((IItemIngredient)ingredient, amountMatch) : (ingredient instanceof IFluidIngredient && this.isMatchFluid((IFluidIngredient)ingredient, amountMatch));
    }
    
    protected boolean isMatchItem(@NotNull final IItemIngredient ingredient, @NotNull final IngredientAmountMatch amountMatch) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
        final Iterable $receiver$iv = this.getItemStacks();
        boolean b;
        if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $receiver$iv) {
                final ItemStack mine = (ItemStack)element$iv;
                final Iterable $receiver$iv2 = ingredient.getItemStacks();
                boolean b2 = false;
                Label_0188: {
                    if ($receiver$iv2 instanceof Collection && ((Collection)$receiver$iv2).isEmpty()) {
                        b2 = false;
                    }
                    else {
                        for (final Object element$iv2 : $receiver$iv2) {
                            final ItemStack other = (ItemStack)element$iv2;
                            if (mine.func_77969_a(other) && amountMatch.compare(mine.func_190916_E(), other.func_190916_E())) {
                                b2 = true;
                                break Label_0188;
                            }
                        }
                        b2 = false;
                    }
                }
                if (b2) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    protected boolean isMatchFluid(@NotNull final IFluidIngredient ingredient, @NotNull final IngredientAmountMatch amountMatch) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
        final List it = this.getItemStacks();
        boolean b = false;
        if (it.size() == 1 && it.get(0).hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            final IFluidHandlerItem cap = (IFluidHandlerItem)it.get(0).getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            if (cap != null) {
                final FluidStack fluid = cap.drain(ingredient.getFluidStack(), false);
                b = switch (BaseItemIngredient$WhenMappings.$EnumSwitchMapping$0[amountMatch.ordinal()]) {
                    case 1 -> {
                        final FluidStack fluidStack = fluid;
                        if (fluidStack != null) {
                            if (fluidStack.amount == ingredient.getFluidStack().amount) {
                                yield true;
                            }
                        }
                        yield false;
                    }
                    case 2 -> {
                        final FluidStack fluidStack2 = fluid;
                        if (fluidStack2 != null) {
                            if (fluidStack2.amount == ingredient.getFluidStack().amount) {
                                yield true;
                            }
                        }
                        yield false;
                    }
                    case 3 -> {
                        final FluidStack fluidStack3 = fluid;
                        yield ((fluidStack3 != null) ? fluidStack3.amount : 0) > 0;
                    }
                    default -> throw new NoWhenBranchMatchedException();
                };
            }
            else {
                b = false;
            }
        }
        else {
            b = false;
        }
        return b;
    }
    
    @Override
    public boolean isMatch(@NotNull final IMachineInventory inventory, final int slot, @NotNull final IngredientAmountMatch amountMatch) {
        Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
        Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
        return DefaultImpls.isMatch(this, inventory, slot, amountMatch);
    }
    
    @Override
    public boolean isSame(@NotNull final IMachineIngredient ingredient) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.isSame(this, ingredient);
    }
    
    @Override
    public boolean isEnough(@NotNull final IMachineIngredient ingredient) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.isEnough(this, ingredient);
    }
    
    @Override
    public boolean isSameIngredient(@NotNull final IMachineIngredient ingredient) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.isSameIngredient(this, ingredient);
    }
}
