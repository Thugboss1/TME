// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tooltip;

import scala.Function0;
import scala.collection.Iterable;
import scala.None$;
import scala.Function1;
import net.minecraftforge.fluids.FluidStack;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Predef$;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.bdew.lib.capabilities.Capabilities$;
import scala.Option;
import net.minecraft.item.ItemStack;

public abstract class FluidTooltipProvider$class
{
    public static Option getFluid(final FluidTooltipProvider $this, final ItemStack is) {
        Object o;
        if (is.hasCapability((Capability)Capabilities$.MODULE$.CAP_FLUID_HANDLER_ITEM(), (EnumFacing)null)) {
            final IFluidHandlerItem cap = (IFluidHandlerItem)is.getCapability((Capability)Capabilities$.MODULE$.CAP_FLUID_HANDLER_ITEM(), (EnumFacing)null);
            o = Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])cap.getTankProperties()).map((Function1)new FluidTooltipProvider$$anonfun$getFluid.FluidTooltipProvider$$anonfun$getFluid$1($this), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)FluidStack.class)))).find((Function1)new FluidTooltipProvider$$anonfun$getFluid.FluidTooltipProvider$$anonfun$getFluid$2($this));
        }
        else {
            o = None$.MODULE$;
        }
        return (Option)o;
    }
    
    public static boolean shouldHandleTooltip(final FluidTooltipProvider $this, final ItemStack stack) {
        return $this.getFluid(stack).exists((Function1)new FluidTooltipProvider$$anonfun$shouldHandleTooltip.FluidTooltipProvider$$anonfun$shouldHandleTooltip$1($this));
    }
    
    public static Iterable handleTooltip(final FluidTooltipProvider $this, final ItemStack stack, final boolean advanced, final boolean shift) {
        return (Iterable)$this.getFluid(stack).map((Function1)new FluidTooltipProvider$$anonfun$handleTooltip.FluidTooltipProvider$$anonfun$handleTooltip$1($this, advanced, shift)).getOrElse((Function0)new FluidTooltipProvider$$anonfun$handleTooltip.FluidTooltipProvider$$anonfun$handleTooltip$2($this));
    }
    
    public static void $init$(final FluidTooltipProvider $this) {
    }
}
