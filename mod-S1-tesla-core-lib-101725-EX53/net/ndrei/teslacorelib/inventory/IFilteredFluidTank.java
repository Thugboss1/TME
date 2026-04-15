// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fluids.FluidStack;
import kotlin.Metadata;
import net.minecraftforge.fluids.IFluidTank;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/IFilteredFluidTank;", "Lnet/minecraftforge/fluids/IFluidTank;", "acceptsFluid", "", "fluid", "Lnet/minecraftforge/fluids/FluidStack;", "canDrain", "canFill", "tesla-core-lib" })
public interface IFilteredFluidTank extends IFluidTank
{
    boolean acceptsFluid(@NotNull final FluidStack p0);
    
    boolean canDrain();
    
    boolean canFill();
}
