// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.utils;

import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fluids.IFluidTank;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\u000f" }, d2 = { "Lnet/ndrei/teslacorelib/utils/FluidUtils;", "", "()V", "canDrainInto", "", "tank", "Lnet/minecraftforge/fluids/IFluidTank;", "bucket", "Lnet/minecraft/item/ItemStack;", "canFillFrom", "target", "source", "Lnet/minecraftforge/fluids/capability/IFluidTankProperties;", "drainInto", "fillFluidFrom", "tesla-core-lib" })
public final class FluidUtils
{
    public static final FluidUtils INSTANCE;
    
    public final boolean canFillFrom(@NotNull final IFluidTank target, @NotNull final IFluidTankProperties source) {
        Intrinsics.checkParameterIsNotNull((Object)target, "target");
        Intrinsics.checkParameterIsNotNull((Object)source, "source");
        final FluidStack contents = source.getContents();
        if (contents != null) {
            final FluidStack fluid = contents;
            return fluid.amount > 0 && source.canDrainFluidType(fluid) && 0 < target.fill(fluid, false);
        }
        return false;
    }
    
    public final boolean canFillFrom(@NotNull final IFluidTank tank, @NotNull final ItemStack bucket) {
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        Intrinsics.checkParameterIsNotNull((Object)bucket, "bucket");
        if (bucket.func_190926_b() || !bucket.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            return false;
        }
        final IFluidHandlerItem fluidHandlerItem = (IFluidHandlerItem)bucket.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
        if (fluidHandlerItem != null) {
            final IFluidHandlerItem fluidHandlerItem2;
            final IFluidHandlerItem handler = fluidHandlerItem2 = fluidHandlerItem;
            Intrinsics.checkExpressionValueIsNotNull((Object)fluidHandlerItem2, "handler");
            final IFluidTankProperties[] tankProperties = fluidHandlerItem2.getTankProperties();
            Intrinsics.checkExpressionValueIsNotNull((Object)tankProperties, "handler.tankProperties");
            final Object[] $receiver$iv = tankProperties;
            final int length = $receiver$iv.length;
            int i = 0;
            while (true) {
                while (i < length) {
                    final IFluidTankProperties it;
                    final Object element$iv = it = (IFluidTankProperties)$receiver$iv[i];
                    final FluidUtils instance = FluidUtils.INSTANCE;
                    final IFluidTankProperties source = it;
                    Intrinsics.checkExpressionValueIsNotNull((Object)source, "it");
                    if (instance.canFillFrom(tank, source)) {
                        final boolean b = true;
                        if (b) {
                            return true;
                        }
                        final FluidStack drain = handler.drain(1000, false);
                        if (drain != null) {
                            final FluidStack drained = drain;
                            return drained.amount > 0 && tank.fill(drained, false) > 0;
                        }
                        return false;
                    }
                    else {
                        ++i;
                    }
                }
                final boolean b = false;
                continue;
            }
        }
        return false;
    }
    
    @NotNull
    public final ItemStack fillFluidFrom(@NotNull final IFluidTank tank, @NotNull final ItemStack bucket) {
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        Intrinsics.checkParameterIsNotNull((Object)bucket, "bucket");
        final ItemStack func_77946_l;
        final ItemStack clone = func_77946_l = bucket.func_77946_l();
        Intrinsics.checkExpressionValueIsNotNull((Object)func_77946_l, "clone");
        if (!func_77946_l.func_190926_b() && clone.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            final IFluidHandlerItem fluidHandlerItem = (IFluidHandlerItem)clone.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            if (fluidHandlerItem != null) {
                final IFluidHandlerItem fluidHandlerItem2;
                final IFluidHandlerItem handler = fluidHandlerItem2 = fluidHandlerItem;
                Intrinsics.checkExpressionValueIsNotNull((Object)fluidHandlerItem2, "handler");
                final IFluidTankProperties[] tankProperties = fluidHandlerItem2.getTankProperties();
                Intrinsics.checkExpressionValueIsNotNull((Object)tankProperties, "handler.tankProperties");
                final Object[] $receiver$iv = tankProperties;
                final int length = $receiver$iv.length;
                int i = 0;
                while (true) {
                    while (i < length) {
                        final IFluidTankProperties it;
                        final Object element$iv = it = (IFluidTankProperties)$receiver$iv[i];
                        final FluidUtils instance = FluidUtils.INSTANCE;
                        final IFluidTankProperties source = it;
                        Intrinsics.checkExpressionValueIsNotNull((Object)source, "it");
                        if (instance.canFillFrom(tank, source)) {
                            final Object o = element$iv;
                            final IFluidTankProperties result = (IFluidTankProperties)o;
                            if (result != null && result.getContents() != null) {
                                final int n = 1000;
                                final FluidStack contents = result.getContents();
                                if (contents == null) {
                                    Intrinsics.throwNpe();
                                }
                                final int amount = Math.min(n, contents.amount);
                                final IFluidHandlerItem fluidHandlerItem3 = handler;
                                final FluidStack contents2 = result.getContents();
                                if (contents2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                final FluidStack drain = fluidHandlerItem3.drain(new FluidStack(contents2, amount), false);
                                if (drain == null) {
                                    return bucket;
                                }
                                FluidStack drained = drain;
                                if (drained.amount <= 0) {
                                    return bucket;
                                }
                                final int filled = tank.fill(drained, false);
                                if (filled <= 0) {
                                    return bucket;
                                }
                                if (filled != drained.amount) {
                                    final IFluidHandlerItem fluidHandlerItem4 = handler;
                                    final FluidStack contents3 = result.getContents();
                                    if (contents3 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    final FluidStack drain2 = fluidHandlerItem4.drain(new FluidStack(contents3, filled), false);
                                    if (drain2 == null) {
                                        return bucket;
                                    }
                                    drained = drain2;
                                }
                                if (drained.amount == filled) {
                                    final IFluidHandlerItem fluidHandlerItem5 = handler;
                                    final FluidStack contents4 = result.getContents();
                                    if (contents4 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    tank.fill(fluidHandlerItem5.drain(new FluidStack(contents4, filled), true), true);
                                    final ItemStack container = handler.getContainer();
                                    Intrinsics.checkExpressionValueIsNotNull((Object)container, "handler.container");
                                    return container;
                                }
                                return bucket;
                            }
                            else {
                                final FluidStack drain3 = handler.drain(1000, false);
                                if (drain3 == null) {
                                    return bucket;
                                }
                                final FluidStack drained2 = drain3;
                                if (drained2.amount <= 0) {
                                    return bucket;
                                }
                                final int filled2 = tank.fill(drained2, false);
                                if (filled2 <= 0) {
                                    return bucket;
                                }
                                int amount2;
                                if (filled2 != drained2.amount) {
                                    final FluidStack drain4 = handler.drain(filled2, false);
                                    if (drain4 == null) {
                                        return bucket;
                                    }
                                    amount2 = drain4.amount;
                                }
                                else {
                                    amount2 = filled2;
                                }
                                final int toMove = amount2;
                                if (toMove > 0) {
                                    tank.fill(handler.drain(toMove, true), true);
                                    final ItemStack container2 = handler.getContainer();
                                    Intrinsics.checkExpressionValueIsNotNull((Object)container2, "handler.container");
                                    return container2;
                                }
                                return bucket;
                            }
                        }
                        else {
                            ++i;
                        }
                    }
                    final Object o = null;
                    continue;
                }
            }
            return bucket;
        }
        return bucket;
    }
    
    public final boolean canDrainInto(@NotNull final IFluidTank tank, @NotNull final ItemStack bucket) {
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        Intrinsics.checkParameterIsNotNull((Object)bucket, "bucket");
        if (!bucket.func_190926_b() && bucket.func_190916_E() == 1 && bucket.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            final IFluidHandlerItem fluidHandlerItem = (IFluidHandlerItem)bucket.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            if (fluidHandlerItem == null) {
                return false;
            }
            final IFluidHandlerItem fluidHandlerItem2;
            final IFluidHandlerItem handler = fluidHandlerItem2 = fluidHandlerItem;
            final FluidStack fluid = tank.getFluid();
            if (fluid == null) {
                return false;
            }
            final int filled = fluidHandlerItem2.fill(fluid, false);
            if (filled > 0) {
                final FluidStack drained = tank.drain(filled, false);
                return drained != null && drained.amount == filled;
            }
        }
        return false;
    }
    
    @NotNull
    public final ItemStack drainInto(@NotNull final IFluidTank tank, @NotNull final ItemStack bucket) {
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        Intrinsics.checkParameterIsNotNull((Object)bucket, "bucket");
        if (bucket.func_190926_b() || bucket.func_190916_E() > 1) {
            return bucket;
        }
        if (bucket.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            final IFluidHandlerItem fluidHandlerItem = (IFluidHandlerItem)bucket.func_77946_l().getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            if (fluidHandlerItem == null) {
                return bucket;
            }
            final IFluidHandlerItem handler = fluidHandlerItem;
            final FluidStack fluid2 = tank.getFluid();
            if (fluid2 == null) {
                return bucket;
            }
            final FluidStack fluidStack;
            final FluidStack it = fluidStack = fluid2;
            Intrinsics.checkExpressionValueIsNotNull((Object)fluidStack, "it");
            final FluidStack fluid = new FluidStack(fluidStack.getFluid(), Math.min(it.amount, 1000));
            final int filled = handler.fill(fluid, false);
            if (filled > 0) {
                final FluidStack drained = tank.drain(filled, false);
                final int n = filled;
                final FluidStack fluidStack2 = drained;
                if (n == ((fluidStack2 != null) ? fluidStack2.amount : 0)) {
                    handler.fill(fluid, true);
                    tank.drain(filled, true);
                    final IFluidHandlerItem fluidHandlerItem2 = handler;
                    Intrinsics.checkExpressionValueIsNotNull((Object)fluidHandlerItem2, "handler");
                    final ItemStack container = fluidHandlerItem2.getContainer();
                    Intrinsics.checkExpressionValueIsNotNull((Object)container, "handler.container");
                    return container;
                }
            }
        }
        return bucket;
    }
    
    private FluidUtils() {
    }
    
    static {
        INSTANCE = new FluidUtils();
    }
}
