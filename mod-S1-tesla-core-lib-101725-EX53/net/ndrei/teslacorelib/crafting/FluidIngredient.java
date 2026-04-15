// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.crafting;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fluids.Fluid;
import kotlin.Metadata;
import net.minecraft.item.crafting.Ingredient;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016¢\u0006\u0002\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e" }, d2 = { "Lnet/ndrei/teslacorelib/crafting/FluidIngredient;", "Lnet/minecraft/item/crafting/Ingredient;", "fluid", "Lnet/minecraftforge/fluids/Fluid;", "(Lnet/minecraftforge/fluids/Fluid;)V", "getFluid", "()Lnet/minecraftforge/fluids/Fluid;", "apply", "", "stack", "Lnet/minecraft/item/ItemStack;", "getMatchingStacks", "", "()[Lnet/minecraft/item/ItemStack;", "tesla-core-lib" })
public final class FluidIngredient extends Ingredient
{
    @NotNull
    private final Fluid fluid;
    
    @NotNull
    public ItemStack[] func_193365_a() {
        final ItemStack[] array = { null };
        final int n = 0;
        final ItemStack filledBucket = FluidUtil.getFilledBucket(new FluidStack(this.fluid, 1000));
        Intrinsics.checkExpressionValueIsNotNull((Object)filledBucket, "FluidUtil.getFilledBucke\u2026id, Fluid.BUCKET_VOLUME))");
        array[n] = filledBucket;
        return array;
    }
    
    public boolean apply(@Nullable final ItemStack stack) {
        if (stack == null || stack.func_190926_b() || !stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            return false;
        }
        final IFluidHandlerItem fluidHandlerItem = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
        if (fluidHandlerItem != null) {
            final IFluidHandlerItem handler = fluidHandlerItem;
            final IFluidTankProperties[] tankProperties = handler.getTankProperties();
            Intrinsics.checkExpressionValueIsNotNull((Object)tankProperties, "handler.tankProperties");
            for (final IFluidTankProperties it : tankProperties) {
                final Object element$iv = it;
                boolean b = false;
                Label_0131: {
                    if (it.canDrainFluidType(new FluidStack(this.fluid, 1000))) {
                        final IFluidTankProperties fluidTankProperties = it;
                        Intrinsics.checkExpressionValueIsNotNull((Object)fluidTankProperties, "it");
                        if (fluidTankProperties.getCapacity() >= 1000) {
                            b = true;
                            break Label_0131;
                        }
                    }
                    b = false;
                }
                if (b) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
    
    @NotNull
    public final Fluid getFluid() {
        return this.fluid;
    }
    
    public FluidIngredient(@NotNull final Fluid fluid) {
        Intrinsics.checkParameterIsNotNull((Object)fluid, "fluid");
        super(0);
        this.fluid = fluid;
    }
}
