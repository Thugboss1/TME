// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base.target;

import mekanism.common.util.PipeUtils;
import mekanism.common.base.SplitInfo;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class FluidHandlerTarget extends Target<IFluidHandler, Integer, FluidStack>
{
    public FluidHandlerTarget(final FluidStack type) {
        this.extra = (EXTRA)type;
    }
    
    @Override
    protected void acceptAmount(final EnumFacing side, final SplitInfo<Integer> splitInfo, final Integer amount) {
        splitInfo.send(((IFluidHandler)this.handlers.get(side)).fill(PipeUtils.copy((FluidStack)this.extra, amount), true));
    }
    
    @Override
    protected Integer simulate(final IFluidHandler handler, final EnumFacing side, final FluidStack fluidStack) {
        return handler.fill(fluidStack, false);
    }
}
