// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.charging.fe;

import com.zeitheron.hammercore.utils.charging.AbstractCharge;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.charging.IChargeHandler;

public class FEChargeHandler implements IChargeHandler<FECharge>
{
    @Override
    public String getId() {
        return "FE";
    }
    
    @Override
    public boolean canCharge(final ItemStack stack, final FECharge charge) {
        final IEnergyStorage cap = stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null) ? ((IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) : null;
        return cap != null && cap.receiveEnergy(charge.FE, true) > 0;
    }
    
    @Override
    public FECharge charge(final ItemStack stack, final FECharge charge, final boolean simulate) {
        final IEnergyStorage cap = stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null) ? ((IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) : null;
        return (cap != null) ? charge.discharge(cap.receiveEnergy(charge.FE, simulate)) : charge;
    }
}
