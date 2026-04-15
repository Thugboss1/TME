// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base.target;

import mekanism.common.base.SplitInfo;
import net.minecraft.util.EnumFacing;
import mekanism.common.base.EnergyAcceptorWrapper;

public class EnergyAcceptorTarget extends Target<EnergyAcceptorWrapper, Double, Double>
{
    @Override
    protected void acceptAmount(final EnumFacing side, final SplitInfo<Double> splitInfo, final Double amount) {
        splitInfo.send(((EnergyAcceptorWrapper)this.handlers.get(side)).acceptEnergy(side, amount, false));
    }
    
    @Override
    protected Double simulate(final EnergyAcceptorWrapper wrapper, final EnumFacing side, final Double energyToSend) {
        return wrapper.acceptEnergy(side, energyToSend, true);
    }
}
