// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base.target;

import mekanism.common.base.SplitInfo;
import net.minecraft.util.EnumFacing;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.IGasHandler;

public class GasHandlerTarget extends Target<IGasHandler, Integer, GasStack>
{
    public GasHandlerTarget(final GasStack type) {
        this.extra = (EXTRA)type;
    }
    
    @Override
    protected void acceptAmount(final EnumFacing side, final SplitInfo<Integer> splitInfo, final Integer amount) {
        splitInfo.send(((IGasHandler)this.handlers.get(side)).receiveGas(side, new GasStack(((GasStack)this.extra).getGas(), amount), true));
    }
    
    @Override
    protected Integer simulate(final IGasHandler handler, final EnumFacing side, final GasStack gasStack) {
        return handler.receiveGas(side, gasStack, false);
    }
}
